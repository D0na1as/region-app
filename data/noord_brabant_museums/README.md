# Noord-Brabant Museums — test data pack

10 museum entries from the province of Noord-Brabant (Netherlands), ready to
drop into a learning app (categories → items with title, description, image).

## What's inside

- `images/` — 10 generated placeholder images (1000×700 .jpg), each labelled
  with a REAL museum name, city, and short description. Use them as stand-ins
  while you build your UI.
- `data.json` — structured data for the app: a `category` object plus an
  `items` array. Each item has: `id`, `title`, `city`, `description`, `image`.
- `download_real_photos.py` — run this on your OWN computer to replace the
  placeholders with REAL, freely-licensed photos from Wikimedia Commons.
  (The environment that built this pack couldn't reach wikimedia.org, so the
  images here are generated.)

## Why placeholders?

The sandbox that created this zip only has network access to software
registries, not image hosts — so real photos couldn't be fetched here. The
museum NAMES, cities, and descriptions are all real, and the included script
pulls the real images when you run it locally.

## data.json shape

```json
{
  "category": { "id": "museums", "title": "Museums", "city_region": "...", "image": "images/01_....jpg" },
  "items": [
    { "id": 1, "title": "Het Noordbrabants Museum", "city": "'s-Hertogenbosch",
      "description": "...", "image": "images/01_Het_Noordbrabants_Museum.jpg" }
  ]
}
```

## Quick start (web example)

```js
fetch('data.json')
  .then(r => r.json())
  .then(({ items }) => {
    const app = document.getElementById('app');
    app.innerHTML = items.map(m => `
      <article class="card">
        <img src="${m.image}" alt="${m.title}">
        <h3>${m.title}</h3>
        <p class="city">${m.city}</p>
        <p>${m.description}</p>
      </article>`).join('');
  });
```

## Getting the real photos

```bash
pip install requests
python download_real_photos.py
```

This saves `real_01.jpg … real_10.jpg` into `images/` and writes
`licences.json` with author + licence for each (Wikimedia images usually
require crediting the author — check that file before publishing anything).

## Expanding this into a multi-category app

To match the "city → several categories → items" idea you described, copy the
`data.json` structure for other categories (Parks, Cafés, Museums...) and wrap
them in a top-level array. OpenStreetMap's Overpass Turbo (overpass-turbo.eu)
is a great free source for real places per category and city.
