# Settings and data

## A folder on every server

`context.dataDir()` gives a plugin its own folder, `<plugins>/data/<plugin id>`. It is the same folder on all three servers, is created when needed, and survives updates and removing the plugin.

## Settings for all three servers

Use `settings.properties` in that folder:

```properties
message = Welcome!
minimum_pp = 100
```

bancho.jar and lazer.jar read it for you, fresh on every call, so a change works without a restart:

```java
int minimum = Integer.parseInt(registry.context().settings().getProperty("minimum_pp", "0"));
```

On the website, read the same file yourself with `java.util.Properties`. The example does this in one shared class, `WelcomeMessage`, which all three parts use.

## Settings only for the website

`context.settings()` on koneko-web reads the plugin's block in `.config/config.yml`, and `.config/plugins/<plugin id>.yml` on top of it:

```yaml
plugins:
  settings:
    my-plugin:
      greeting: "Hello"
      discord:
        channel: "123"
```

```java
String channel = context.settings().string("discord.channel", "");
```

## Secrets

Read them with `context.env("MY_KEY", "")` on bancho.jar and lazer.jar. The names come from the server's environment or `.env` file. Never put a secret into the jar: anybody who has the jar can read it.

## Storing data

- **Small files:** in `dataDir()`. Only one server should write to a file. Write to a second file and move it over the first, so nobody reads half of it.
- **Database:** through the servers' internals, see `service(...)` in [bancho.jar](bancho.md#internals) and [lazer.jar](lazer.md#internals). Create your own tables, with your plugin's name in front, and leave the servers' tables alone.
- **Cached answers on the website:** `context.cache()`. It is shared by all visitors, so never put anything about one player into it.
