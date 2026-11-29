# CUPLAJ — Színházi készlet: Wi‑Fi és akkumulátor ellenőrzőlista

[English](KIT.md) · [Română](KIT.ro.md) · [Français](KIT.fr.md) · [Italiano](KIT.it.md) · [Español](KIT.es.md) · [Português](KIT.pt.md) · [Deutsch](KIT.de.md) · [Magyar](KIT.hu.md)

_Version: 1.10.0 · 2026-11-29_

Nyomtatható ellenőrzőlista a CUPLAJ előadáson való használatához. Csak azt ismétli, amit az alkalmazás és az útmutatója dokumentál. A CUPLAJ-t **még nem próbálták ki valódi eszközökön** (lásd a README-t), ezért közönség előtt előbb próbáljon a saját telefonjaival.

## Hetekkel előtte

- [ ] Próbáljon valódi telefonokkal. Az értékelés első tesztként 10–20 telefont javasol egy hotspoton, majd egy routeren, a késleltetés, a megszakadt hívások és az akkumulátor feljegyzésével (`docs/REVIEW.md`).
- [ ] Döntse el a szerepeket: egy **Vezérlő** telefon (100-as szám), **színészek** (201-től, kell nekik a PIN) és **nézők** (hatjegyű számok).
- [ ] Építse fel a forgatókönyvet (jelzéslista), és exportálja JSON-ként biztonsági másolatnak.
- [ ] Válassza ki a kis jelzéskészletet, amelyet tényleg használni fog.

## Wi‑Fi és kapcsolatok

- [ ] Használjon egyetlen Wi‑Fi hálózatot minden telefonhoz, vagy a vezérlő telefon hotspotját.
- [ ] Routeren kapcsolja ki a *kliensizolációt*, különben a telefonok nem látják egymást.
- [ ] Bluetooth-kapcsolat: kis hatótáv és hubonként körülbelül 7 telefon. Többhöz használjon Wi‑Fit vagy hotspotot.
- [ ] Állítson be PIN-kódot (és, ha akar, szobakódot) a hubon. A becsületes idegeneket kizárják; nem kriptográfia.
- [ ] iPhone vezérlőként: kapcsolja be a *Személyes hotspotot*; Bluetooth, Wi‑Fi Direct és a csendes SMS/hívás átjáró iOS-en nem létezik.

## Telefonok és akkumulátor

- [ ] Töltsön fel minden telefont. A vezérlő mutatja az akkumulátorszinteket, és 20 % alatt figyelmeztet; a vezérlő telefont tartsa töltőn.
- [ ] Android: telepítse az APK-t, adja meg a mikrofon- és értesítési engedélyeket, és az **Aa** menüben válassza az *Alkalmazás életben tartása* (akkumulátor-optimalizálás) lehetőséget.
- [ ] Az Android figyelmeztethet a Google Playen kívül telepített alkalmazásokra (Play Protect): *További részletek*, majd *Telepítés mindenképp*.
- [ ] iPhone/iPad: engedélyezze a Helyi hálózatot, a Mikrofont és az Értesítéseket; tartsa nyitva az alkalmazást bekapcsolt képernyővel (*Automatikus zárolás: Soha*); iOS 16-tól kapcsolja be a Fejlesztői módot.

## A kapunyitás előtt

- [ ] A vezérlő telefonon válassza a **Vezérlő**, majd a *Hub indítása* lehetőséget; jegyezze fel a PIN-kódot.
- [ ] Csatlakoztasson minden telefont (*Automatikus keresés és csatlakozás* vagy meghívó hivatkozás), és ellenőrizze, hogy megjelenik a vezérlőn számmal és akkumulátorszinttel.
- [ ] Küldjön egy próbahívást és egy próbajelzést minden csoportnak (például *erkély*, *pince*).
- [ ] Próbálja ki egyszer a PANIC jelzést és a nézőtéri világítás biztonsági jelzését, hogy a stáb tudja, mit tesznek.

## Az előadás után

- [ ] A *Show-eszközök → Jelentés* egy Markdown fájlt ment az összesítésekkel, telefononkénti hívásokkal, üzenetekkel, zónabelépésekkel, akkumulátorral és az idővonallal.
- [ ] A következő előadáshoz használja az **Aa** menü *A hub memóriájának visszaállítása* pontját, ha a számoknak és a párosításoknak tiszta lappal kell indulniuk.

Dokumentálva a [használati útmutatóban](GUIDE.hu.md); a bizonyítékok korlátait a README mondja ki.
