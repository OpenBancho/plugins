# Security

**A plugin can do everything the server can do:** read the database, the settings and every file the server can reach. There is no sandbox. Install only plugins from people you trust, and treat a jar from a stranger like any other unknown program.

## What the marketplace checks

- The catalogue is signed. Each server has OpenBancho's public key built in and refuses a catalogue with any other signature.
- The signed catalogue holds a checksum for each file. A changed jar or theme is refused.
- Downloads only come from the address set in `MARKETPLACE_URL`, over HTTPS.
- Only developers with two-factor login can install, update or remove.

The checks show that a file really comes from OpenBancho and arrived unchanged. They do not cover jars you copy into the folder yourself.

## For authors

- **Endpoints on bancho.jar and lazer.jar are open** unless your handler checks the caller. On the website, use `withLogin()`, `withPrivileges(...)` or `staffAction(...)`.
- Check everything that comes from a request: numbers, lengths, ids.
- Build SQL with parameters, never by joining text.
- Show player text with `{{ }}`, never with `v-html`.
- Keep keys and tokens out of the jar, the log and `state(...)`.
- Decide what happens when your check fails. A `ClientCheck` that throws refuses the login; a `ScoreCheck` that throws accepts the score.

## The signing key

Whoever has it can put code on every server that uses the marketplace. It lives outside every repository, in `~/.openbancho/marketplace-signing.key`. Keep a backup offline. If it is ever stolen, every server needs an update with a new public key.
