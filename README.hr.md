# CUPLAJ

[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · **Hrvatski** · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **Telefonija sa zajedničkom linijom za imerzivno kazalište**

_Verzija: 1.10.0 · Zadnje ažuriranje: 2026-11-26_

CUPLAJ pretvara flotu običnih Android telefona u privatnu telefonsku centralu za imerzivno kazalište. Organizatori i glumci razgovaraju s gledateljima (i međusobno) preko lokalne Wi‑Fi mreže prostora — bez oblaka, bez računa, bez oglasa. Njegova je prepoznatljiva značajka *cuplaj*: zajednička **linija** (party line) fiksnih telefona od 1980-ih do otprilike 2006., na kojoj su dva pretplatnika dijelila jednu liniju, zvonila različitim ritmom i mogla se međusobno prisluškivati.

**[Preuzmi APK](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [Preuzmi za iPhone/iPad (.ipa)](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [Sva izdanja](https://github.com/chiuta/CUPLAJ/releases)**

## Značajke

- **Šest telefonskih era** — 1985. okretni brojčanik, 1995. tipkovnica, 2003. mobitel (SMS 160), 2025. pametni telefon, 2045. nosivi uređaji (šaptani pozivi, potres za javljanje), 2080. zajednički um (bez tipkovnice). Kontrola mijenja eru uživo ili šalje *putovanje kroz vrijeme* koje prolazi kroz sve.
- **Zajednička linija (cuplaj)** — dva telefona dijele jednu liniju; poziv jednome zvoni na oba s ritmom pozvanog pretplatnika; susjed koji se prvi javi preuzima poziv; podizanje slušalice tijekom susjedova poziva omogućuje slušanje, pa čak i upadanje u razgovor.
- **Bez infrastrukture** — jedan telefon (kontrola) je čvorište. Ostali se spajaju preko Wi‑Fi‑ja ili hotspota čvorišta; čvorišta se pronalaze automatski; neobvezni kod sobe i PIN.
- **Glas** — stvarni pozivi (8 kHz), javno obraćanje pritiskom za govor iz kontrole, pozadinski kanal za ekipu.
- **Znakovi (cues)** — tekst preko cijelog zaslona, vibracija, zvonjenje, bljesak, zvučnik, promjena ere, novi kontakt, izgovoreni glas (lokalni tekst u govor), zvučni efekti, crni zaslon, fantomski poziv.
- **Scenarij** — popis znakova s GO i PLAY (vremenski), promjena redoslijeda, uvoz/izvoz kao JSON.
- **Alati kontrole** — brojevi, grupe, povezivanje/razdvajanje, automatski parovi, tihi nadzor, utišavanje, zaboravljanje, razine baterije, dnevnik događaja, stanje koje preživljava ponovna pokretanja, ograničavanje brzine.
- **8 jezika i pristupačnost** — engleski, rumunjski, francuski, talijanski, španjolski, portugalski, njemački, mađarski; podesiva veličina teksta; javljanje s zaključanog zaslona; nastavlja raditi u pozadini.
- **Internet i mobilni podaci (1.1)** — povezivanje s `host` ili `host:port`; neobvezni mrežni ključ AES‑128‑GCM; automatska G.711 kompresija izvan lokalne mreže; keepalive.
- **Izravni P2P pozivi (1.1)** — zvuk ide od telefona do telefona preko UDP‑a s hole punchingom, uz povratak na posredovanje preko čvorišta; kontrola ga može isključiti, ograničiti na lokalnu mrežu (zadano) ili dopustiti bilo gdje.
- **VoIP / SIP pristupnik (1.1)** — telefon kontrole registrira se kod SIP pružatelja ili PBX‑a; ekipa bira `0`+broj za odlazni poziv, a dolazni SIP pozivi zvone na unutarnji broj.
- **Mobilna mreža (1.1)** — SMS pristupnik preko SIM kartice telefona kontrole (slanje i primanje), znak *pravi poziv* koji otvara biranje te pokazatelj Wi‑Fi / mobilna mreža.
- **Više načina povezivanja (1.2)** — Bluetooth (bez usmjerivača, oko 7 telefona), Wi‑Fi Direct (telefon kontrole stvara vlastitu Wi‑Fi mrežu) i otkrivanje preko mDNS‑a, uz Wi‑Fi, hotspot, USB tethering, Ethernet i mobilne podatke.
- **Plug and play (1.3)** — telefon kontrole sam otvara svaku prikladnu vezu; ostali telefoni dodirnu *Pronađi i pridruži se automatski* ili dodirnu pozivnu poveznicu. Dodaje Wi‑Fi Aware.
- **Ojačano i odsječeno od mreže (1.4)** — revizija za neprijateljsku publiku s ispravcima i CUPLAJ‑AIR: tri izvorna protokola koja prenose znakove i pozivnice bez ikakve mreže (svjetiljka → kamera, zvučnik → mikrofon, vibracija → akcelerometar).
- **Upravljanje showom (1.5)** — znakovi koji se aktiviraju u zajedničkom trenutku, PANIC znak, znakovi u boji preko cijelog zaslona, ankete publike, potvrda dostave i hardverska PTT tipka. Usporedba s Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio i Livecube u `docs/COMPARISON.md`.
- **Sve iz usporedbe što stane u aplikaciju samo za Android i izvan mreže (1.6)** — prioritet obraćanja (ducking), OSC ulaz i izlaz za svjetlosne i zvučne konzole te znakovi sa slikom, videom i audioisječkom poslani preko čvorišta.
- **Pametan show (1.7)** — zone koje prate publiku po zvuku, pravila („kad netko uđe u zonu 3, pošalji mu…“), mjerač gužve, glasovni efekti, titlovi, višejezični i personalizirani tekst, grananje priče.
- **Scenski alati (1.8)** — Art‑Net/DMX svjetla, MIDI, valovi znakova, igra šaptanja, podijeljena tajna, duh‑vrpca, sigurnosni znak paljenja svjetala u dvorani, Morseova abeceda vibracijom, izvješće nakon showa.
- **iPhone i iPad** — potpun klijent i domaćin (Control) u Swiftu, isti protokol kao Android, pa se oba mogu slobodno miješati u istom showu; izgradnja iz izvornog koda u Xcodeu (`ios/`).

## Brzi početak

1. Preuzmite APK s kartice *Actions* (artefakt `CUPLAJ-apk`) ili sa stranice *Releases* i instalirajte ga na svaki telefon.
2. Na telefonu kontrole pokrenite hotspot (ili spojite sve telefone na istu Wi‑Fi mrežu).
3. Na telefonu kontrole odaberite **Control** → *Start the hub*. Zabilježite PIN za glumce i, po želji, kod sobe.
4. Na ostalim telefonima odaberite **Spectator** ili **Actor**, odaberite čvorište s popisa (ili upišite njegovu adresu) i spojite se.
5. Svaki telefon dobiva broj (kontrola 100, glumci 201…, gledatelji 6 znamenki). Podignite slušalicu i nazovite.

> Android može upozoriti na aplikacije instalirane izvan Google Playa (Play Protect): dodirnite More details, zatim Install anyway. Ažuriranja rade samo između izdanja potpisanih istim ključem.

### Brzi početak na iPhoneu i iPadu

1. Preuzmite `CUPLAJ-<version>-ios-unsigned.ipa` sa stranice *Releases*. Nije potpisan, pa ga iOS neće izravno otvoriti.
2. Instalirajte ga pomoću **AltStore** ili **Sideloadly** sa svojim Apple ID‑jem (besplatni ID traje 7 dana i dopušta 3 aplikacije; ponovno instalirajte kad istekne) ili ga sami izgradite: otvorite `ios/` u Xcodeu (`xcodegen generate`), odaberite svoj tim i pokrenite.
3. Na iOS‑u 16 i novijem uključite *Settings → Privacy & Security → Developer Mode* i ponovno pokrenite. Ako iOS kaže da razvojni programer nije pouzdan, odobrite ga u *Settings → General → VPN & Device Management*.
4. Pri prvom pokretanju dopustite **Local Network** (za pronalazak čvorišta), **Microphone** (pozivi) i **Notifications** (obavijesti o dolaznim pozivima). Kameru dopustite samo za svjetlosne znakove.
5. Spojite se na istu Wi‑Fi mrežu kao telefon kontrole ili na njegov hotspot. I iPhone može biti kontrola: uključite *Personal Hotspot*, odaberite **Control** → *Start the hub* i neka se ostali pridruže tom hotspotu.
6. Odaberite čvorište s popisa (ili upišite njegovu adresu) i spojite se. Držite aplikaciju otvorenom s uključenim zaslonom (*Display & Brightness → Auto‑Lock → Never* za vrijeme showa); telefon kontrole treba ostati na punjaču.
7. Nije dostupno na iOS‑u: Bluetooth veza, Wi‑Fi Direct i tihi SMS/call pristupnik. Aplikacija za iPhone još nije isprobana na stvarnim telefonima.

## Šest era

- **1985. · okretni** — okrugli brojčanik koji stvarno okrećete; impulsi se čuju; dva duga zvona.
- **1995. · tipkovnica** — DTMF tonovi, bilježnica s brojevima, poruke s pagera.
- **2003. · mobitel** — imena u popisu kontakata, prikaz pozivatelja, SMS ograničen na 160 znakova.
- **2025. · pametni telefon** — ljudi na prvom mjestu: dodirnite nedavni kontakt za poziv; moderan tamni izgled; chat do 500 znakova; blago zvonjenje marimbe.
- **2045. · nosivi uređaji** — bez tipkovnice, zovete odabirom imena; zvonjenje je jedva čujno šaptano kucanje; protresite telefon ili dodirnite zaslon da se javite ili poklopite; šaptane poruke do 200 znakova.
- **2080. · zajednički um** — bez slušalice: ugađate se na um u dometu; spor rastući ton umjesto zvona; misli od najviše 60 znakova.

## Kako radi zajednička linija

<p align="center"><img src="docs/partyline.svg" width="620" alt="zajednička linija"></p>

1. Kontrola *povezuje* dva telefona (ili se automatski povezuju u parove). Dijele liniju N, mjesta 1 i 2.
2. Poziv pretplatniku 1 zvoni na oba telefona; pretplatnik 1 čuje ritam vlastitog broja (jedno dugo zvono), pretplatnik 2 čuje drugi (dva kratka zvona).
3. Tko se javi, preuzima poziv; drugi telefon prestaje zvoniti.
4. Dok je linija zauzeta, susjed koji podigne slušalicu čuje razgovor, a sudionici čuju slabi klik.
5. Slušatelj može *upasti* i govoriti; poziv povezanom telefonu čija je linija zauzeta dobiva ton zauzeto.
6. Kontrola može tiho nadzirati bilo koju liniju (bez klika).

## Dokumentacija

- [Korisnički priručnik](docs/GUIDE.md)
- [Protokol](docs/PROTOCOL.md) *(engleski)*
- [Suparnička revizija](docs/AUDIT.md) *(engleski)*
- [Popis promjena](CHANGELOG.md) *(engleski)*
- [Iskren pregled i usporedba](docs/REVIEW.md) *(engleski)*
- [Prezentacijska stranica](https://chiuta.github.io/CUPLAJ/)

## Iskren status

Logika čvorišta (pozivi, zajednička linija, dozvole, ograničenja, trajna pohrana) pokrivena je s više od 250 automatskih provjera koje se izvode na JVM‑u. Korisničko sučelje i audio put na Androidu provjereni su po tipovima prema Android 14 SDK‑u, ali **još nisu testirani na fizičkim uređajima**; APK gradi GitHub Actions. Testirajte s nekoliko telefona prije showa. Promet na lokalnoj mreži nije šifriran (PIN i kod sobe drže podalje poštene neznance, ali nisu kriptografija). Mrežne značajke verzije 1.1 (šifriranje, P2P, SIP, SMS) pokrivene su testovima čvorišta prema simuliranom SIP poslužitelju, ali **nisu** isprobane s pravim operaterima, NAT‑ovima ni SIM karticama. Veze Bluetooth, Wi‑Fi Direct i mDNS (1.2) dijele isti prijenosni sloj, testiran na JVM‑u sa simuliranim kanalima, ali **nisu** isprobane na stvarnim uređajima; ponašanje se razlikuje među proizvođačima telefona. Plug and play (automatsko pridruživanje, pozivnice, Wi‑Fi Aware, 1.3) **nije** testiran na uređajima; format pozivnice pokriven je JVM testovima. Ispravci revizije 1.4 i AIR kodeci pokriveni su JVM testovima (simulirani šum, pomak sata, pogrešan ključ, smetnje); kod za svjetiljku, kameru, mikrofon, zvučnik, motor i akcelerometar **nije** testiran na stvarnim telefonima, a stvarni domet i brzina razlikovat će se. Značajke 1.5 pokrivene su JVM testovima (procjena sata, kašnjenja, pravila anketa, fotosenzitivna ograničenja); preklapanja zaslona, rukovanje tipkom slušalica i stvarna točnost sata na telefonima **nisu** testirani na uređajima. Značajke 1.6 pokrivene su JVM testovima (krivulja duckinga, fuzzing i poplava OSC parsera, cjelovitost prijenosa datoteka i sigurnost putanja, posredovanje čvorišta); reprodukcija slika, videa i isječaka, birač datoteka i dijalozi postavki **nisu** testirani na uređajima. Zone, pravila, mjerač, glasovni efekti i jezici pokriveni su JVM testovima (mehanizam pravila, pravila čvorišta, agregacija mjerača, glasovni filtri mjereni po frekvenciji); stvarni zvučni signali u zatvorenom prostoru, mjerenja mikrofonom i akcelerometrom te kvaliteta glasa na telefonima **nisu** testirani na uređajima. Snimljeni signal može se reproducirati jednom po rednom broju, pa su zone za atmosferu, a ne za sigurnost. Art‑Net paketi, DMX prijelazi, MIDI poruke, Morseovi uzorci, izvješće i logika čvorišta za valove, igru šaptanja, podijeljenu tajnu i izvješće pokriveni su JVM testovima; duh‑vrpca, stvarne svjetlosne konzole i MIDI uređaji te sve na stvarnim telefonima nisu testirani. **iOS:** Swift jezgra testira se na macOS‑u u CI‑ju i aplikacija se gradi za simulator, ali **nije isprobana na stvarnim iPhoneima ni s pravim SIP pružateljem**.

## Izgradnja

Potreban je JDK 17. `./gradlew assembleRelease` stvara `app/build/outputs/apk/release/app-release.apk` (potpisan debug ključem, može se izravno instalirati). Jedinični testovi: `./gradlew test`. Radni tijek u `.github/workflows` radi oboje s alatima Node ≥ 24 na Ubuntu 26.04.

## Privatnost

Bez analitike, bez poslužitelja, bez računa. Zvuk i poruke putuju samo unutar vaše lokalne mreže, između telefona i čvorišta. Čvorište čuva brojeve, grupe i povezivanja na telefonu kontrole kako ih ponovno pokretanje ne bi izgubilo.

## Podržite projekt

CUPLAJ je besplatan i trade‑free. Ako pomaže vašem showu, autoru možete kupiti kavu: <https://buymeacoffee.com/echo.of.the.strings>.

## Licenca

MIT © Alexandru‑Ionuț Chiuță (Alexio).
