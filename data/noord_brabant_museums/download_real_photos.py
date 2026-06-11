#!/usr/bin/env python3
"""
Download REAL, freely-licensed museum photos from Wikimedia Commons.

Run this on your OWN machine (the sandbox that generated the placeholders
could not reach wikimedia.org). It will replace the placeholder images in
./images/ with real photos and record attribution/licences in licences.json.

Usage:
    pip install requests
    python download_real_photos.py
"""
import requests, json, os, time

S = requests.Session()
S.headers.update({"User-Agent": "LearningApp/1.0 (educational; contact: you@example.com)"})
API = "https://commons.wikimedia.org/w/api.php"

# Commons categories to pull museum photos from
CATEGORIES = [
    "Category:Museums in North Brabant",
    "Category:Noordbrabants Museum",
    "Category:Van Abbemuseum",
    "Category:De Pont",
    "Category:Philips Museum",
    "Category:TextielMuseum",
    "Category:Het Markiezenhof",
    "Category:Museums in Breda",
]

def list_files(cat, limit=20):
    p = {"action":"query","format":"json","list":"categorymembers",
         "cmtitle":cat,"cmtype":"file","cmlimit":str(limit)}
    r = S.get(API, params=p, timeout=30).json()
    return [m["title"] for m in r.get("query",{}).get("categorymembers",[])]

def file_info(title):
    p = {"action":"query","format":"json","titles":title,"prop":"imageinfo",
         "iiprop":"url|extmetadata","iiurlwidth":"1000"}
    r = S.get(API, params=p, timeout=30).json()
    pages = r.get("query",{}).get("pages",{})
    for _,page in pages.items():
        ii = page.get("imageinfo",[{}])[0]
        meta = ii.get("extmetadata",{})
        return {
            "title": title,
            "url": ii.get("thumburl") or ii.get("url"),
            "artist": meta.get("Artist",{}).get("value",""),
            "licence": meta.get("LicenseShortName",{}).get("value",""),
            "credit": meta.get("Credit",{}).get("value",""),
        }
    return None

def main():
    os.makedirs("images", exist_ok=True)
    seen, picked = set(), []
    for cat in CATEGORIES:
        for t in list_files(cat):
            if not t.lower().endswith((".jpg",".jpeg",".png")): continue
            if t in seen: continue
            seen.add(t)
            picked.append(t)
            if len(picked) >= 10: break
        if len(picked) >= 10: break

    licences = []
    for i, t in enumerate(picked, 1):
        info = file_info(t)
        if not info or not info["url"]:
            continue
        ext = os.path.splitext(info["url"])[1].split("?")[0] or ".jpg"
        fn = f"images/real_{i:02d}{ext}"
        img = S.get(info["url"], timeout=60).content
        open(fn,"wb").write(img)
        info["local_file"] = fn
        licences.append(info)
        print("downloaded", fn, "<-", t)
        time.sleep(0.5)

    json.dump(licences, open("licences.json","w"), indent=2, ensure_ascii=False)
    print(f"\nDone. {len(licences)} real photos saved. Attribution in licences.json")
    print("Wikimedia Commons images are reusable but most require crediting the author + licence.")

if __name__ == "__main__":
    main()
