# OpenBancho plugins

A plugin is **one jar that works on all three OpenBancho servers**: the website (`koneko-web`), osu!(stable) (`bancho.jar`) and osu!(lazer) (`lazer.jar`). Drop it into one folder, restart, and each server starts the part that was written for it.

```mermaid
flowchart LR
    Jar["my-plugin-1.0.0.jar"] --> Folder["shared plugins folder"]
    Folder --> K["koneko-web<br/>pages, slots, staff panel"]
    Folder --> B["bancho.jar<br/>stable logins, scores, commands"]
    Folder --> L["lazer.jar<br/>lazer logins, scores, endpoints"]
```

## Where to start

| You want to | Read |
| --- | --- |
| write your first plugin | [Getting started](docs/getting-started.md) |
| understand how one jar serves three servers | [One jar, three servers](docs/one-jar.md) |
| add to the website | [koneko-web](docs/koneko.md) |
| react to stable players, scores and chat | [bancho.jar](docs/bancho.md) |
| react to lazer players and scores | [lazer.jar](docs/lazer.md) |
| read settings and store data | [Settings and data](docs/settings-and-data.md) |
| install, update or remove a plugin | [Installing plugins](docs/installing.md) |
| make a theme | [Themes](docs/themes.md) |
| know what a plugin may do, and what can go wrong | [Security](docs/security.md) |
| sell or keep a plugin closed | [Licensing and access](docs/licensing.md) |
| set up the anticheat | [Anticheat](docs/anticheat.md) |

## What is in here

- `docs/` – the guides
- `example/` – a complete plugin with a part for every server, its own Gradle build and a test
- `api/` – the interfaces of the three servers, which a plugin is compiled against

The jars in `api/` come from `gradlew pluginApiJar` in each server's repository. Replace them when a server's plugin interface changes.
