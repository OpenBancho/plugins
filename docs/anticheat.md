# Anticheat

The anticheat is an optional, closed plugin with the id `anticheat`. Servers receive access privately. Without it, all three servers run normally and none of the parts below exist.

## What it does

| Server | Part |
| --- | --- |
| lazer.jar | lets in only the client with the anticheat (in strict mode), refuses impossible scores, receives flags, score signatures and commands from the anticheat server, records devices |
| bancho.jar | acts on hq!osu flags from the stable client, lets staff vouch for a player |
| koneko-web | the anticheat card on a player's staff page |

## Set it up

1. Enter the access key on the Marketplace page and install the plugin.
2. Set the values below.
3. Restart all three servers.

**lazer.jar**, in its `.env` or environment:

| Name | Meaning |
| --- | --- |
| `CLIENT_MODE` | `strict` lets in only the client with the anticheat; `nonstrict` lets in every client |
| `AC_SIGNING_PUBLIC_KEY` | public key of the anticheat server; needed for strict mode |
| `AC_API_KEYS` | keys the anticheat server uses here, `name:key`, at least 24 characters each |
| `AC_URL`, `AC_SERVER_KEY` | address of the anticheat server and this server's key there; needed for vouching |
| `AC_SIGNATURE_TIMEOUT_SECONDS` | how long to wait for a score's signature; 120 if empty |
| `AC_UNSIGNED_ACTION` | what happens to a score without one: `flag` or `hide` |
| `AC_WEBHOOK_FLAGS` | Discord webhook for flags |

**bancho.jar**, in `.config/anticheat.toml`:

```toml
url = "https://anticheat.example"
serverKey = "..."
```

With `CLIENT_MODE=nonstrict` there are no login checks, flags or score signatures. The score checks, the stable client's flags and vouching still work.

## Updating from a version with the anticheat built in

Older versions of bancho.jar and lazer.jar contained the anticheat. After updating it is gone until the plugin is installed. Settings and tables stay as they are.

**A server with `CLIENT_MODE=strict` refuses every lazer login until the plugin is running.** Install the plugin and restart before you let players back in, or set `nonstrict` for the meantime.
