# One jar, three servers

## How a server finds its part

Each server has one interface that a plugin implements:

| Server | Interface | Package |
| --- | --- | --- |
| koneko-web | `KonekoExtension` | `com.osuserverlist.koneko.plugin.api` |
| bancho.jar | `BanchoExtension` | `com.osuserverlist.bjar.plugin.api` |
| lazer.jar | `LazerExtension` | `com.osuserverlist.lazer.plugin.api` |

Mark each class with `@org.pf4j.Extension`. While starting, a server goes through the marked classes, takes those that implement its own interface and skips those written for the others.

```
my-plugin-1.0.0.jar
├── META-INF/MANIFEST.MF          who the plugin is
├── META-INF/extensions.idx       written by the build: the marked classes
├── com/example/MyKoneko.class    only the website starts this
├── com/example/MyBancho.class    only bancho.jar starts this
├── com/example/MyLazer.class     only lazer.jar starts this
├── com/example/Shared.class      used by all of them
└── vue/my-banner.vue             pages and components for the website
```

**One rule:** a shared class must not mention the interfaces of a server. `Shared` runs on all three servers, and the other two do not have those classes.

## The manifest

| Entry | Meaning |
| --- | --- |
| `Plugin-Id` | the name of the plugin for the machine; never change it after the first release |
| `Plugin-Version` | for example `1.2.0` |
| `Plugin-Provider` | who made it |
| `OpenBancho-Api` | the plugin interface it was written for, now `1`; a server that is too old refuses the plugin |

koneko-web also accepts a `Plugin-Class`, for plugins with a class derived from `org.pf4j.Plugin`. It is not needed.

## Three programs, not one

The parts run in three separate programs. A static variable set in the bancho.jar part is not visible to the website. To pass something on:

- **Files:** `dataDir()` is the same folder on every server. Good for settings and small amounts of data.
- **HTTP:** the website part calls an endpoint that the bancho.jar part added, with `context.api()`. This is how the anticheat's staff page works.

## When something goes wrong

- If `register` throws, nothing of that part is used and the server starts without it. The other servers are not affected.
- An error in a listener, job or command is logged; the server carries on.
- An endpoint, page or command that the server already has always wins over a plugin's.
- Routes can only be added in `register`. After that the server is running.

## Libraries

The servers already bring PF4J, Javalin 7, Jackson and SLF4J. Use `compileOnly` for them: a second copy in your jar would not fit together with the server's. Any other library has to be packed into your jar.
