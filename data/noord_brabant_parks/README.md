# Noord-Brabant Parks — test data pack

10 parks & nature reserves in Noord-Brabant (Netherlands), same structure as
the museums pack: a category with items (title, city, description, image).

## Contents

- `images/` — 10 generated placeholder images (1000×700 .jpg), each labelled
  with a REAL park name, city and description. Green-themed so they're easy to
  tell apart from the museum set.
- `data.json` — `category` object + `items` array. Each item: `id`, `title`,
  `city`, `description`, `image`.
- `download_real_photos.py` — run on your OWN machine to swap the placeholders
  for REAL, freely-licensed Wikimedia Commons photos (+ `licences.json`).
- This README.

## Why placeholders?

The build environment only has network access to software registries, not
image hosts, so real photos couldn't be fetched here. Park NAMES, cities and
descriptions are real; the script fetches real images when you run it locally.

## data.json shape

```json
{
  "category": { "id": "parks", "title": "Parks", "city_region": "Noord-Brabant, Netherlands", "image": "images/01_....jpg" },
  "items": [
    { "id": 1, "title": "Nationaal Park De Biesbosch", "city": "Werkendam",
      "description": "...", "image": "images/01_Nationaal_Park_De_Biesbosch.jpg" }
  ]
}
```

## Combining with the museums pack

To build the "city → several categories → items" app, merge both packs into a
top-level array of categories:

```json
{
  "city": "Noord-Brabant",
  "categories": [
    { "id": "museums", "title": "Museums", "image": "...", "items": [ ... ] },
    { "id": "parks",   "title": "Parks",   "image": "...", "items": [ ... ] }
  ]
}
```

Keep each pack's `images/` in its own subfolder (e.g. `museums/images/`,
`parks/images/`) and prefix the image paths accordingly so filenames don't
collide.

## Getting real photos

```bash
pip install requests
python download_real_photos.py
```

For even more real per-category place data, Overpass Turbo
(overpass-turbo.eu) lets you query things like "all parks in Tilburg" and
export JSON.
