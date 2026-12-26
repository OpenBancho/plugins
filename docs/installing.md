# Installing plugins

## One folder for all three servers

Set `PLUGINS_DIR` to the same folder for bancho.jar, lazer.jar and koneko-web. Without it each server looks in `plugins` in its own working folder, and a plugin installed from the staff panel reaches only the website.

- **Docker (`bjar-docker`):** already set up; the folder is `.data/frontend/plugins`.
- **Local start (`start-local.ps1`):** already set up; the folder is `.local-data\plugins`.
- **By hand:** put the full path into the `.env` of every server. All three must be able to read the folder and write to its `status` and `data` folders; koneko-web also needs to write to the folder itself.

## From the staff panel

Open **Staff panel → Marketplace**. Only developers see it, and they need two-factor login. Click a card for all pictures, details and buttons; **Installed** lists what this server has.

1. **Install** checks the signature, downloads the plugin and checks it again.
2. **Restart all three servers.** The page shows "restart needed" until each has done so. With Docker: `docker compose restart server lazer frontend`.
3. **Turn off** keeps the plugin and its settings. **Remove** deletes the jar and keeps the settings.

**Themes** need no restart: **Install** one, then **Apply** it. All installed themes are also under **Staff panel → Themes**, where you switch between them and the default look.

A plugin that was made for one server or a few servers does not show up for everybody. Enter the access key you received with **Enter access key**.

The page needs `MARKETPLACE_URL` in koneko-web's settings. If it is empty, downloads are off; installed plugins can still be managed.

## By hand

Copy `<id>-<version>.jar` into the folder, delete the older version and restart. A file placed there by hand is **not** checked: only use jars from people you trust.

## Files in the folder

| File | Meaning |
| --- | --- |
| `*.jar` | the plugins |
| `state.json` | what the staff panel turned off or removed; only the website writes it |
| `status/<server>.json` | what each server started |
| `data/<plugin id>/` | settings and data of a plugin; back this up |

## The website does not start any more

Set `plugins.enabled: false` in koneko-web's `.config/config.yml`, start it, remove the plugin in the staff panel and set it back to `true`. For bancho.jar and lazer.jar, take the jar out of the folder.
