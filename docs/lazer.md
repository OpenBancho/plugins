# lazer.jar: osu!(lazer)

```java
@Extension
public class MyLazer implements LazerExtension {

    @Override
    public void register(LazerPluginRegistry registry) {
        registry.route("GET", "/api/v2/my-plugin", ctx -> ctx.json(Map.of("ok", true)));
    }
}
```

`onStop()` can be overridden to tidy up when the server stops.

## What a plugin can add

| Method | What it does | If it throws |
| --- | --- | --- |
| `route(method, path, handler)` | an HTTP endpoint | the caller gets an error |
| `job(name, every, task)` | a repeating task; the first run is after one interval | logged, runs again next time |
| `onLogin(listener)` | after a login or a renewed session, in the background | logged |
| `onScoreSaved(listener)` | after a solo score is stored, **before** the player gets the answer: keep it quick | logged |
| `userBadges(provider)` | adds badges to player profiles | the profile is shown without them |
| `scoreCheck(check)` | refuses a score | the score is **accepted** |
| `clientCheck(check)` | refuses a login | the login is **refused** |
| `addressCheck(check)` | refuses the address of a login with a sentence, or `null` | the address is allowed |

**lazer.jar does not check who is calling your endpoint.** Your handler has to do that.

## Badges on profiles

```java
registry.userBadges(userId -> userId == 3
        ? List.of(new UserBadge(Instant.parse("2026-12-20T00:00:00Z"), "Winter Cup winner",
                "/plugins/my-plugin/badge.png", null))
        : List.of());
```

A `UserBadge` has the date, a description, a picture and the page it leads to (or `null`). The picture is a full address or a path on lazer.jar. The provider runs every time a full profile is built, so keep it quick.

## Refusing scores

Return `null` when the score is fine, otherwise the reason. The player sees that reason.

```java
registry.scoreCheck(score ->
        score.beatmapMaxCombo() > 0 && score.maxCombo() > score.beatmapMaxCombo()
                ? "The combo is higher than the beatmap allows"
                : null);
```

`ScoreAttempt` has the hit counts, accuracy from 0 to 1, pp, total score, mods, the beatmap's length and highest combo (0 when unknown) and the time since the play started. Rulesets: 0–3 normal, 4–7 with relax, 8–11 with autopilot.

The server's own checks for broken data run first and always stay.

## Refusing clients

A `ClientCheck` gets the name being logged in (`null` when a session is renewed) and the `ac_ticket` the client sent. Return `null` to let it in, otherwise a short reason, which only appears in the server's log.

With `CLIENT_MODE=strict`, or the same choice in the staff panel under **Settings**, the server refuses **every** login until a plugin offers a client check. That is intended: if the anticheat is missing or broken, nobody gets around it. `context().strictClient()` tells a plugin which mode is set.

## Internals

`context().service(...)` offers `DatabaseManager`, `TokenStore`, `AuthService` and `ServerConfig`. They are not in the interface package and can change with any release. Never open a second database connection while one is open: the connection pool can run dry and the server stops answering.
