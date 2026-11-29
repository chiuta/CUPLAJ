# CUPLAJ — Kit pentru teatru: listă de verificare Wi‑Fi și baterie

[English](KIT.md) · [Română](KIT.ro.md) · [Français](KIT.fr.md) · [Italiano](KIT.it.md) · [Español](KIT.es.md) · [Português](KIT.pt.md) · [Deutsch](KIT.de.md) · [Magyar](KIT.hu.md)

_Version: 1.10.0 · 2026-11-29_

O listă de verificare imprimabilă pentru folosirea CUPLAJ într-un spectacol. Repetă doar ce documentează aplicația și ghidul ei. CUPLAJ **nu a fost încă testat pe dispozitive fizice** (vezi README), deci repetă cu propriile telefoane înainte de public.

## Cu săptămâni înainte

- [ ] Repetă cu telefoane reale. Recenzia recomandă un prim test cu 10–20 de telefoane pe un hotspot, apoi pe un router, notând latența, apelurile căzute și bateria (`docs/REVIEW.md`).
- [ ] Stabilește rolurile: un telefon **Control** (numărul 100), **actori** (201 în sus, au nevoie de PIN) și **spectatori** (numere de șase cifre).
- [ ] Construiește scenariul (lista de indicii) și exportă-l ca JSON, drept copie de siguranță.
- [ ] Alege setul mic de indicii pe care chiar le vei folosi.

## Wi‑Fi și legături

- [ ] Folosește o singură rețea Wi‑Fi pentru toate telefoanele sau hotspotul telefonului de control.
- [ ] Pe un router, dezactivează *izolarea clienților*, altfel telefoanele nu se văd între ele.
- [ ] Legătura Bluetooth: rază mică și circa 7 telefoane per hub. Pentru mai multe, folosește Wi‑Fi sau hotspot.
- [ ] Setează un PIN (și, dacă vrei, un cod de cameră) pe hub. Țin la distanță străinii cinstiți; nu sunt criptografie.
- [ ] iPhone ca telefon de control: pornește *Hotspot personal*; Bluetooth, Wi‑Fi Direct și poarta tăcută SMS/apeluri nu există pe iOS.

## Telefoane și baterie

- [ ] Încarcă fiecare telefon. Controlul arată nivelurile bateriilor și avertizează sub 20 %; ține telefonul de control la încărcător.
- [ ] Android: instalează APK-ul, acordă permisiunile pentru microfon și notificări și, în meniul **Aa**, alege *Ține aplicația activă* (optimizarea bateriei).
- [ ] Android poate avertiza pentru aplicații instalate din afara Google Play (Play Protect): *Mai multe detalii*, apoi *Instalează oricum*.
- [ ] iPhone/iPad: permite Rețeaua locală, Microfonul și Notificările; ține aplicația deschisă cu ecranul aprins (*Blocare automată: Niciodată*); pe iOS 16+ activează Modul dezvoltator.

## Înainte să se deschidă ușile

- [ ] Pe telefonul de control alege **Control**, apoi *Pornește hubul*; notează PIN-ul.
- [ ] Conectează fiecare telefon (*Găsește și conectează automat* sau un link de invitație) și verifică dacă apare pe control cu număr și nivel de baterie.
- [ ] Trimite un apel de probă și un indiciu de probă către fiecare grup (de exemplu *balcon*, *pivniță*).
- [ ] Încearcă o dată indiciul PANIC și indiciul de siguranță pentru luminile din sală, ca echipa să știe ce fac.

## După spectacol

- [ ] *Instrumente de spectacol → Raport* salvează un fișier Markdown cu totaluri, apeluri, mesaje, intrări în zone și baterie pe telefon, plus cronologia.
- [ ] Pentru spectacolul următor, folosește *Resetează memoria hubului* din meniul **Aa**, dacă numerele și cuplajele trebuie să pornească de la zero.

Documentat în [ghidul de utilizare](GUIDE.ro.md); limitele dovezilor sunt spuse în README.
