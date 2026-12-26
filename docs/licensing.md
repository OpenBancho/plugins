# Licensing and access

## Two kinds of plugins

| | Free | Granted |
| --- | --- | --- |
| `access` in `plugin.json` | `free` | `granted` |
| Who sees it | every server | servers with a grant |
| Source code | published next to the jar, under AGPL-3.0 | stays closed |

The release tool refuses to publish a free plugin without its source code.

## Grants

Each server gets a random access key, which opens a catalogue of its own. In the marketplace repository:

```
./gradlew :tools:run --args="grant <server> <plugin id>..."
./gradlew :tools:run --args="revoke <server>"
```

Then publish a new release. The key is in `~/.openbancho/grants.json`; send it to the owner privately. They enter it on the Marketplace page.

## What a grant cannot do

- **It does not switch anything off.** After a revoke the server gets no updates and cannot download again, but the jar it already has keeps working.
- **It does not hide the code from the owner.** Java jars can be turned back into readable code. Nothing in a jar is secret.
- **A key can be passed on.** Each server has its own, so a leaked key can be traced and revoked on its own.

Anything that must stay secret or must be possible to switch off belongs on a server you run, which the plugin asks. The anticheat works that way.

Selling needs no change to the servers: a sale is a grant. Payment is not built.
