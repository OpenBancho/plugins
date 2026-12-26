# Licensing and access

## Two kinds of plugins

| | Free | Granted |
| --- | --- | --- |
| Who sees it in the marketplace | every server | servers with an access key for it |
| Source code | published next to the jar, under AGPL-3.0 | stays closed |

A free plugin is never published in the marketplace without its source code.

## Access keys

A server that may use a closed plugin gets its own random key from OpenBancho. A developer of that server enters it on the Marketplace page, and the plugin appears there.

## What a key cannot do

- **It does not switch anything off.** Without a valid key a server gets no updates and cannot download again, but the jar it already has keeps working.
- **It does not hide the code from the owner.** Java jars can be turned back into readable code. Nothing in a jar is secret.

Anything that must stay secret, or that you must be able to switch off, belongs on a server you run, which the plugin asks.
