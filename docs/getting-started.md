# Getting started

You need JDK 25. Gradle comes with the example.

## 1. Build the example

```
cd example
./gradlew jar test
```

On Windows: `.\gradlew.bat jar test`. The plugin is `build/libs/welcome-1.0.0.jar`.

## 2. Install it

1. Copy the jar into the folder named by `PLUGINS_DIR`. All three servers must use the same folder, see [Installing plugins](installing.md).
2. Create `data/welcome/settings.properties` inside that folder:

   ```properties
   message = Welcome to the server!
   ```
3. Restart the servers.

You now see a banner on every page of the website, a notification after logging in with osu!(stable), and the text at `GET /api/v2/welcome` on lazer.jar. Changing the message needs no restart.

## 3. Make it yours

Copy `example/` and `api/` next to each other, then change:

| What | Where |
| --- | --- |
| the plugin id | `rootProject.name` in `settings.gradle.kts`: small letters, digits and dashes |
| the version | `version` in `build.gradle.kts` |
| your name | `Plugin-Provider` in `build.gradle.kts` |
| the packages | `src/`; use a package of your own, never `com.osuserverlist.bjar`, `.lazer` or `.koneko` |

If you rename the id, also change it where the page asks for its data: `this.pluginData("welcome", "message")`.

## 4. The smallest plugin

One class is enough. This one adds a chat command to osu!(stable):

```java
package com.example.dice;

import java.util.concurrent.ThreadLocalRandom;

import org.pf4j.Extension;

import com.osuserverlist.bjar.plugin.api.BanchoExtension;
import com.osuserverlist.bjar.plugin.api.BanchoPluginRegistry;

@Extension
public class DicePlugin implements BanchoExtension {

    @Override
    public void register(BanchoPluginRegistry registry) {
        registry.command("!dice", "Rolls a dice", 0, (player, args, reply) ->
                reply.accept(player.name() + " rolls a " + ThreadLocalRandom.current().nextInt(1, 7)));
    }
}
```

The servers that find nothing for themselves in the jar simply ignore it.

## It does not start?

The Marketplace page of the staff panel shows what each server does with every plugin. The reason for a failure is in that server's log.

| State | Meaning |
| --- | --- |
| running | this server started its part |
| off | switched off in the staff panel |
| restart needed | the server has not been restarted since the last change |
| not reporting | the server has never started with this plugins folder; check its `PLUGINS_DIR` |
| failed | `register` threw an error, or the plugin needs a newer server |

A server the plugin has no part for is not listed.

Usual causes: the class has no `@Extension`, has no public constructor without parameters, or the `annotationProcessor` line is missing from the build, so the jar has no `META-INF/extensions.idx`.
