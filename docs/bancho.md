# bancho.jar: osu!(stable)

```java
@Extension
public class MyBancho implements BanchoExtension {

    @Override
    public void register(BanchoPluginRegistry registry) {
        registry.onLogin(login -> login.player().notify("Hello!"));
    }
}
```

`onStop()` can be overridden to tidy up when the server stops.

## What a plugin can add

| Method | What it does |
| --- | --- |
| `command(name, description, anyPrivilege, command)` | a chat command such as `!hello`, listed by `!help` |
| `onLogin(listener)` | after a player has logged in |
| `onScore(listener)` | after a score has been stored |
| `job(name, every, task)` | a repeating task; the first run is after one interval |
| `route(method, path, handler)` | an HTTP endpoint on the API host |
| `clientFlags(check)` | decides what happens when the game reports suspicious flags |
| `staffAction(action, anyPrivilege, available)` | tells the staff panel that an action exists and who may use it |
| `unrestrictNotice(notice)` | adds a sentence to the answer after a restriction is lifted |

Login and score listeners run in the background and never slow the game down.

## Players

`BanchoPlayer` has `id()`, `name()`, `privileges()`, `notify(text)` (a notification in the game), `message(text)` (a private message from the bot), `disconnect()` and `restrict()`. `restrict()` lasts for the session: after the next login the account is unrestricted again.

Privileges are bits. Commands and staff actions need **one** of the bits you name; `0` means everybody.

| Privilege | Value |
| --- | --- |
| Unrestricted | 1 |
| Verified | 2 |
| Supporter | 16 |
| Premium | 32 |
| Tourney manager | 1024 |
| Nominator | 2048 |
| Moderator | 4096 |
| Administrator | 8192 |
| Developer | 16384 |

## Scores

`ScoreEvent` has the player, score id, beatmap hash, `pp`, `passed`, the mod bits and the mode: 0–3 for osu!, taiko, catch and mania; 4–6 for the first three with relax; 8 for osu! with autopilot.

```java
registry.onScore(score -> {
    if (score.passed() && score.pp() >= 500) {
        score.player().notify("New top play: " + Math.round(score.pp()) + "pp!");
    }
});
```

## Endpoints

```java
registry.route("GET", "/api/v1/my-plugin/status", ctx -> ctx.json(Map.of("ok", true)));
```

**bancho.jar does not check who is calling.** The endpoint is open to the whole internet unless your handler checks it. For staff pages, prefer a staff action on the website, which does that for you: see [koneko-web](koneko.md#staff-pages).

To find out which player is calling, ask the context:

```java
registry.route("POST", "/api/v1/my-plugin/join", ctx -> {
    BanchoCaller caller = registry.context().caller(ctx);
    if (caller == null) {
        ctx.status(401).json(Map.of("status", "Please log in."));
        return;
    }
    join(caller.id());
});
```

`caller` is `null` without a valid login, and for restricted or unverified accounts. Otherwise it has `id()`, `name()` and `privileges()`. It sends no answer itself.

## Supporter time

```java
Instant end = context.grantSupporter(userId, 31, "payment 1234");
```

Adds days to an account and returns the new end. Time that is left is kept. The reason appears in the staff log. An unknown account or fewer than one day throws an `IllegalArgumentException`. Calling it twice adds the days twice, so a plugin that takes payments has to remember which ones it has already handled.

## Internals

`context().service(Server.class)` gives access to the server's own objects. They are not in the interface package, and they can change with any release, so a plugin that uses them has to be tested with every new server version.
