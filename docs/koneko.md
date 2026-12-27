# koneko-web: the website

```java
@Extension
public class MyKoneko implements KonekoExtension {

    @Override
    public void register(PluginRegistry registry) {
        registry.components("/vue")
                .page(PluginPage.of("/tournaments", "tournaments-view").withTitle("Tournaments"))
                .navItem(PluginNavItem.of("Tournaments", "/tournaments"))
                .action(PluginAction.get("/list", ctx -> ctx.json(List.of("Winter Cup"))));
    }
}
```

`onStart(context)` runs before `register`, `onStop(context)` when the site stops.

## What a plugin can add

| Method | What it does |
| --- | --- |
| `components(folder)`, `component(...)` | Vue components from `.vue` files in the jar |
| `page(...)` | a page of its own |
| `slot(...)` | a component inside an existing page |
| `navItem(...)`, `hideNavItem(id)` | links in the navigation bar and footer |
| `action(...)` | an endpoint, at `/plugins/<plugin id>/...` |
| `staffAction(...)` | the same, only for staff |
| `state(key, ...)` | a value that every page gets |
| `assets(folder)`, `asset(...)` | files, at `/plugin-assets/<plugin id>/...` |
| `stylesheet(url)`, `script(url)`, `head(html)`, `bodyEnd(html)` | additions to every page |
| `filter(...)` | code that runs before or after other requests |
| `job(...)` | a repeating or one-time task |
| `on(event, listener)` | reacts to logins, page views and more |

## Components

A `.vue` file is a template and a script. There is no build step.

```html
<template id="tournaments-view">
    <div class="page">
        <site-nav></site-nav>
        <page-head title="Tournaments" icon="fas fa-trophy"></page-head>

        <section class="card">
            <p v-for="name in names" :key="name">{{ name }}</p>
        </section>

        <site-footer></site-footer>
    </div>
</template>

<script>
    app.component("tournaments-view", {
        template: "#tournaments-view",
        data() {
            return { names: [] };
        },
        async mounted() {
            const response = await fetch("/plugins/tournaments/list");
            this.names = response.ok ? await response.json() : [];
        }
    });
</script>
```

- `site-nav`, `page-head` and `site-footer` give a page the same frame as every other page. `page-head` takes `title`, `icon` (a Font Awesome class), `subtitle` and `tabs`, a list of `{ label, href, active }`.
- Use the site's classes (`card`, `button`, `muted`, `small`) and variables (`--accent`, `--panel`, `--text`), so your page follows every theme. Each section of the site has its own accent colour, so never write a fixed one.
- Administrators can limit your public pages to players who are logged in, or hide them (Settings, Frontend). The menu follows by itself; for a link of your own to such a page use `v-if="!linkHidden('/tournaments')"`.
- `{{ }}` shows text safely. Never use `v-html` for anything a player typed.
- Never write a closing script tag inside the script block; write `\u003c/script>`.

## Slots

```java
registry.slot(PluginSlot.of(Slots.PROFILE_BOTTOM, "my-card").withOrder(10));
```

| Where | Slots |
| --- | --- |
| every page | `page.top`, `page.bottom`, `nav.links`, `nav.actions`, `footer.links`, `footer.bottom` |
| one page, above and below | `home`, `profile`, `leaderboard`, `beatmaps`, `beatmapset`, `login`, `register`, `connect`, `verify`, each with `.top` and `.bottom`; `score.top`, `settings.top` and `settings.bottom` (after the cards of the site) |
| inside the player card, under the name | `profile.badges`; the component gets `userId` and `mode` |
| inside the sign-up form, above its button | `register.form`; inputs with a `name` are sent along to `/auth/register`, where a `PluginFilter.before` can check them |
| page of a clan | `clan.top`, `clan.bottom`; the component gets `clanId` |
| scoreboard of a beatmap | `beatmapset.scores`; the component gets `beatmap` and `scores` |
| staff page of a player | `admin.player`; the component gets `userId`, `player`, `can` and `reload` |
| menu of the staff panel | `admin.menu`, for a link to a staff page of your own |

What the component gets arrives in the property `slotContext`. Names without a constant in `Slots` can be written as text.

## Data for the page

```java
registry.state("greeting", ctx -> "Hello");
```

```js
this.pluginData("my-plugin", "greeting")
```

This runs for every page view, so keep it cheap. Everything in it can be read by the visitor.

## Endpoints

```java
registry.action(PluginAction.post("/join", handler).withLogin());
registry.action(PluginAction.post("/close", handler).withPrivileges(4096));
```

`withLogin()` lets in players who are logged in, `withPrivileges(mask)` those who have **every** bit of the mask. Without either, the endpoint is open to everybody. `context.user(ctx)` is the player behind the request, or `null`.

## Staff pages

`staffAction` lets in only staff who have entered their two-factor code in this session, just like the staff panel itself.

```java
registry.staffAction(PluginAction.get("/reports", handler).withPrivileges(4096));
```

To show something on a player's staff page, put a component in `admin.player`. `can("my-action")` says whether this staff member may do something that your bancho.jar part offered with `staffAction(...)`.

A plugin can also have its own page in the staff panel. Three parts belong together:

```java
registry.page(PluginPage.of("/admin/reports", "admin-reports-view").withTitle("Reports").withLogin())
        .slot(PluginSlot.of(Slots.ADMIN_MENU, "reports-menu"));
```

```html
<template id="admin-reports-view">
    <admin-shell section="reports">
        <section class="card">...</section>
    </admin-shell>
</template>
```

```html
<template id="reports-menu">
    <a class="admin-side-link" href="/admin/reports"
        :class="{ 'is-active': path === '/admin/reports' }">
        <i class="fas fa-flag" aria-hidden="true"></i>
        <span class="admin-side-label">Reports</span>
    </a>
</template>

<script>
    app.component("reports-menu", {
        template: "#reports-menu",
        data: () => ({ path: window.location.pathname })
    });
</script>
```

- The name of the page's component has to start with `admin-`. Only then does the site load `admin-shell`, the frame with the menu, and only for staff.
- The page itself is not a lock. Load everything secret through `staffAction`, which checks the caller.
- The menu shows your link to every staff member. Hide it in your component if only some of them may use the page.

## Asking bancho.jar

```java
JsonNode answer = context.api().getAsUser(ctx, "/api/v1/my-plugin/status", Map.of());
```

The methods ending in `AsUser` call it as the player behind the request. The player's access token never reaches the page; keep it that way.

## Events

`Events.Startup`, `Ready`, `Shutdown`, `Bootstrap`, `Data`, `PageRender`, `Login` and `Logout`. `Events.Data` lets a plugin add fields to the answers behind the home page, profiles, scores, leaderboards and beatmaps:

```java
registry.on(Events.Data.class, event -> {
    if (event.key().equals("profile")) {
        event.body().put("tournament_wins", 3);
    }
});
```
