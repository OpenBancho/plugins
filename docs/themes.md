# Themes

A theme changes the colours of the website, can add its own CSS and lets something fall through the picture. It is a single JSON file and needs no restart.

To use one of your own, put it into koneko-web's `.config/themes/` folder and choose it under **Staff panel → Themes**. The file is named after the theme's `id`, here `my-theme.json`. A picture next to it (`my-theme.webp`, `.png` or `.jpg`) appears on its card. After changing the file, choose another theme and then this one again.

```json
{
  "id": "my-theme",
  "name": "My Theme",
  "version": "1.0.0",
  "author": "You",
  "description": "One sentence about it.",
  "accent_color": "#ff9dc0",
  "tags": ["dark"],
  "css_variables": {
    "--page-bg": "#17121c",
    "--panel": "#261d2d",
    "--text": "#fbf3f7",
    "--accent": "#ff9dc0",
    "--accent-ink": "#2a0f1b"
  },
  "custom_css": ".footer { background: transparent; }",
  "particles": { "type": "sakura", "count": 32, "speed": 0.7, "color": "#ffb7d0" }
}
```

## Colours

| Variable | Used for |
| --- | --- |
| `--page-bg` | the page |
| `--panel`, `--inset`, `--inset-deep` | cards, areas inside them, and deeper ones |
| `--hair`, `--hair-strong` | thin lines |
| `--text`, `--text-soft`, `--muted` | text, from strong to quiet |
| `--accent`, `--accent-soft`, `--accent-dark` | buttons and links |
| `--accent-ink` | text on a button |
| `--accent-tint` | background of the selected entry |
| `--danger` | warnings |

Without a theme each section of the site has its own accent colour. A theme that sets these variables replaces them with one look for the whole site. To colour a single section, use its name in `custom_css`: `[data-section="beatmaps"] .page-head { ... }`. The names are `home`, `leaderboard`, `beatmaps`, `social`, `help` and `staff`.

Text needs a contrast of at least 4.5 : 1 against its background. Marketplace themes are tested for this.

**Light themes** need more care: the navigation bar, the picture on the home page, beatmap cards and dialogs have fixed dark colours. Give those areas dark colours of their own in `custom_css`, by setting the variables again for `.nav`, `.hero-band`, `.beatmapset-panel` and `.admin-dialog`.

## Particles

`type` is `snow`, `sakura`, `neon-matrix`, `spooky-bats` or `clouds`. `count` goes from 1 to 300, `speed` from 0 to 10.

## What is refused

- `@import`, and `url(...)` pointing at another server; pictures have to be inside the theme as `data:`
- CSS over 200 KB
- values in `css_variables` that are not colours, lengths or simple words

Marketplace themes contain no JavaScript.
