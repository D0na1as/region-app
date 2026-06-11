#!/usr/bin/env python3
"""
Download REAL, freely-licensed park photos from Wikimedia Commons.

Run on your OWN machine (the sandbox that built this pack can't reach
wikimedia.org). Replaces placeholders in ./images/ with real photos and
records attribution in licences.json.

Usage:
    pip install requests
    python download_real_photos.py
"""
import requests, json, os, time

S = requests.Session()
S.headers.update({"User-Agent": "LearningApp/1.0 (educational; contact: you@example.com)"})
API = "https://commons.wikimedia.org/w/api.php"

CATEGORIES = [
    "Category:Nationaal Park De Biesbosch",
    "Category:Nationaal Park De Loonse en Drunense Duinen",
    "Category:Nationaal Park De Groote Peel",
    "Category:De Maashorst",
    "Category:Mastbos",
    "Category:Valkenberg (Breda)",
    "Category:Genneper Parken",
    "Category:Het Groene Woud",
    "Category:Wilhelminapark (Tilburg)",
    "Category:Parks in North Brabant",
]

def list_files(cat, limit=15):
    p = {"action":"query","format":"json","list":"categorymembers",
         "cmtitle":cat,"cmtype":"file","cmlimit":str(limit)}
    try:
        r = S.get(API, params=p, timeout=30).json()
    except Exception:
        return []
    return [m["title"] for m in r.get("query",{}).get("categorymembers",[])]

def file_info(title):
    p = {"action":"query","format":"json","titles":title,"prop":"imageinfo",
         "iiprop":"url|extmetadata","iiurlwidth":"1000"}
    r = S.get(API, params=p, timeout=30).json()
    for _,page in r.get("query",{}).get("pages",{}).items():
        ii = page.get("imageinfo",[{}])[0]
        meta = ii.get("extmetadata",{})
        return {"title":title,"url":ii.get("thumburl") or ii.get("url"),
                "artist":meta.get("Artist",{}).get("value",""),
                "licence":meta.get("LicenseShortName",{}).get("value",""),
                "credit":meta.get("Credit",{}).get("value","")}
    return None

def main():
    os.makedirs("images", exist_ok=True)
    seen, picked = set(), []
    for cat in CATEGORIES:
        for t in list_files(cat):
            if not t.lower().endswith((".jpg",".jpeg",".png")): continue
            if t in seen: continue
            seen.add(t); picked.append(t)
        if len(picked) >= 10: break
    picked = picked[:10]

    licences = []
    for i, t in enumerate(picked, 1):
        info = file_info(t)
        if not info or not info["url"]: continue
        ext = os.path.splitext(info["url"])[1].split("?")[0] or ".jpg"
        fn = f"images/real_{i:02d}{ext}"
        open(fn,"wb").write(S.get(info["url"], timeout=60).content)
        info["local_file"] = fn
        licences.append(info)
        print("downloaded", fn, "<-", t)
        time.sleep(0.5)

    json.dump(licences, open("licences.json","w"), indent=2, ensure_ascii=False)
    print(f"\nDone. {len(licences)} real photos saved. Attribution in licences.json")
    print("Most Commons images require crediting the author + licence before reuse.")

if __name__ == "__main__":
    main()
