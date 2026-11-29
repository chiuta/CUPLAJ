# CUPLAJ

[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · **Shqip** · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **Telefoni me linjë të përbashkët për teatrin zhytës**

_Versioni: 1.10.0 · Përditësimi i fundit: 2026-11-26_

CUPLAJ e kthen një flotë telefonash Android të zakonshëm në një central telefonik privat për teatrin zhytës. Organizatorët dhe aktorët flasin me spektatorët (dhe mes tyre) përmes Wi‑Fi-t lokal të vendit — pa re, pa llogari, pa reklama. Tipari i tij dallues është *cuplaj*: **linja e përbashkët (party line)** e telefonave fiksë nga vitet 1980 deri rreth vitit 2006, ku dy abonentë ndanin një linjë, binin me kadenca të ndryshme dhe mund të dëgjonin njëri-tjetrin.

**[Merrni APK-në](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [Shkarkoni për iPhone/iPad (.ipa)](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [Të gjitha botimet](https://github.com/chiuta/CUPLAJ/releases)**

## Veçoritë

- **Gjashtë epoka telefonike** — rrotullues i vitit 1985, tastierë e vitit 1995, celular i vitit 2003 (SMS 160), smartfon i vitit 2025, pajisje të veshshme të vitit 2045 (thirrje me pëshpërimë, shkundje për t'iu përgjigjur), mendje e përbashkët e vitit 2080 (pa tastierë). Kontrolli e ndërron epokën drejtpërdrejt, ose dërgon një *udhëtim në kohë* që i kalon të gjitha.
- **Linja e përbashkët (cuplaj)** — dy telefona ndajnë një linjë; një thirrje për njërin i bie të dyve me kadencën e abonentit të thirrur; fqinji që e ngre i pari merr thirrjen; ngritja e receptorit gjatë thirrjes së një fqinji të lejon të dëgjosh, madje edhe të ndërhysh.
- **Pa infrastrukturë** — një telefon (kontrolli) është qendra (hub). Të tjerët bashkohen përmes Wi‑Fi-t ose pikës së qasjes (hotspot) së qendrës; qendrat gjenden automatikisht; kod dhome dhe PIN opsionalë.
- **Zëri** — thirrje reale (8 kHz), njoftim publik me push‑to‑talk nga kontrolli, kanal prapaskene për ekipin.
- **Sinjalet (cues)** — tekst në ekran të plotë, dridhje, zile, blic, altoparlant, ndryshim epoke, kontakt i ri, zë i folur (tekst‑në‑të‑folur lokal), efekte zanore, ekran i zi, thirrje fantazmë.
- **Skenari** — një listë sinjalesh me GO dhe PLAY (të kohëzuara), riradhitje, import/eksport si JSON.
- **Mjetet e kontrollit** — numra, grupe, çiftim/shkëputje, çifte automatike, monitor i heshtur, heshtim, harrim, nivelet e baterisë, regjistër ngjarjesh, gjendje që mbijeton rinisjet, kufizim shpejtësie.
- **8 gjuhë dhe qasshmëri** — anglisht, rumanisht, frëngjisht, italisht, spanjisht, portugalisht, gjermanisht, hungarisht; madhësi e rregullueshme e tekstit; përgjigje nga ekrani i kyçur; vazhdon të funksionojë në sfond.
- **Interneti dhe të dhënat celulare (1.1)** — lidhje me `host` ose `host:port`; çelës rrjeti AES‑128‑GCM opsional; kompresim automatik G.711 jashtë rrjetit lokal; keepalive.
- **Thirrje të drejtpërdrejta P2P (1.1)** — audioja shkon nga telefoni te telefoni përmes UDP me hole punching, me kthim te rele e qendrës; kontrolli mund ta çaktivizojë, ta lejojë vetëm lokalisht (parazgjedhja) ose kudo.
- **Portë VoIP / SIP (1.1)** — telefoni i kontrollit regjistrohet te një ofrues SIP ose PBX; ekipi telefonon jashtë duke thirrur `0`+numri, thirrjet SIP hyrëse i bien një numri të brendshëm.
- **Rrjeti celular (1.1)** — portë SMS përmes SIM-it të telefonit të kontrollit (dërgim dhe marrje), një sinjal *thirrje reale* që hap thirrësin, dhe një tregues Wi‑Fi / celular.
- **Më shumë mënyra lidhjeje (1.2)** — Bluetooth (pa router, rreth 7 telefona), Wi‑Fi Direct (telefoni i kontrollit krijon rrjetin e vet Wi‑Fi) dhe zbulim mDNS, përveç Wi‑Fi-t, hotspot-it, USB tethering, Ethernet-it dhe të dhënave celulare.
- **Lidh dhe përdor (1.3)** — telefoni i kontrollit hap vetë çdo lidhje të përshtatshme; telefonat e tjerë prekin *Gjej dhe bashkohu automatikisht*, ose prekin një lidhje ftese. Shton Wi‑Fi Aware.
- **I forcuar dhe i shkëputur nga rrjeti (1.4)** — një audit me publik armiqësor me korrigjime, dhe CUPLAJ‑AIR: tre protokolle origjinale që bartin sinjale dhe ftesa pa asnjë rrjet (elektrik dore → kamera, altoparlant → mikrofon, dridhje → akselerometër).
- **Drejtimi i shfaqjes (1.5)** — sinjale që aktivizohen në një çast të përbashkët, një sinjal PANIC, sinjale ngjyrash në ekran të plotë, sondazhe të publikut, konfirmim dorëzimi dhe një tast PTT harduerik. Krahasuar me Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio dhe Livecube te `docs/COMPARISON.md`.
- **Gjithçka nga krahasimi që i përshtatet një aplikacioni vetëm për Android, jashtë linje (1.6)** — përparësi PA (ducking), OSC hyrës dhe dalës për tavolinat e dritave dhe të zërit, dhe sinjale me imazh, video dhe klip audio të dërguara përmes qendrës.
- **Shfaqje e zgjuar (1.7)** — zona që ndjekin publikun me anë të zërit, rregulla («kur dikush hyn në zonën 3, dërgoji…»), matës turme, efekte zanore, titra, tekst shumëgjuhësh dhe i personalizuar, degëzim i historisë.
- **Mjetet e skenës (1.8)** — drita Art‑Net/DMX, MIDI, valë sinjalesh, lojë me pëshpërimë, sekret i ndarë, shirit fantazmë, sinjal sigurie për dritat e sallës, Morse me dridhje, raport pas shfaqjes.
- **iPhone dhe iPad** — klient dhe host (Control) i plotë në Swift, me të njëjtin protokoll si Android, kështu që të dyja përzihen lirisht në një shfaqje; ndërtohet nga burimi me Xcode (`ios/`).

## Fillim i shpejtë

1. Merrni APK-në nga skeda *Actions* (artefakti `CUPLAJ-apk`) ose nga faqja *Releases* dhe instalojeni në çdo telefon.
2. Në telefonin e kontrollit, nisni hotspot-in (ose vendosini të gjithë telefonat në të njëjtin Wi‑Fi).
3. Në telefonin e kontrollit zgjidhni **Control** → *Start the hub*. Shënoni PIN-in për aktorët dhe, opsionalisht, një kod dhome.
4. Në telefonat e tjerë zgjidhni **Spectator** ose **Actor**, zgjidhni qendrën nga lista (ose shkruani adresën e saj) dhe lidhuni.
5. Çdo telefon merr një numër (kontrolli 100, aktorët 201…, spektatorët 6 shifra). Ngrini receptorin dhe telefononi.

> Android mund të paralajmërojë për aplikacionet e instaluara jashtë Google Play (Play Protect): prekni More details, pastaj Install anyway. Përditësimet funksionojnë vetëm mes ndërtimeve të nënshkruara me të njëjtin çelës.

### Fillim i shpejtë në iPhone dhe iPad

1. Shkarkoni `CUPLAJ-<version>-ios-unsigned.ipa` nga faqja *Releases*. Është e panënshkruar, ndaj iOS nuk do ta hapë drejtpërdrejt.
2. Instalojeni me **AltStore** ose **Sideloadly** duke përdorur Apple ID-në tuaj (një ID falas zgjat 7 ditë dhe lejon 3 aplikacione; instalojeni përsëri kur skadon), ose ndërtojeni vetë: hapni `ios/` në Xcode (`xcodegen generate`), zgjidhni ekipin tuaj dhe ekzekutojeni.
3. Në iOS 16 e më të ri aktivizoni *Settings → Privacy & Security → Developer Mode* dhe rinisni. Nëse iOS thotë se zhvilluesi nuk është i besuar, besojani te *Settings → General → VPN & Device Management*.
4. Në nisjen e parë lejoni **Local Network** (për të gjetur qendrën), **Microphone** (thirrjet) dhe **Notifications** (njoftimet e thirrjeve hyrëse). Lejoni kamerën vetëm për sinjalet e dritës.
5. Bashkohuni në të njëjtin Wi‑Fi me telefonin e kontrollit, ose në hotspot-in e tij. Një iPhone mund të jetë gjithashtu kontrolli: aktivizoni *Personal Hotspot*, zgjidhni **Control** → *Start the hub* dhe lini të tjerët të bashkohen në atë hotspot.
6. Zgjidhni qendrën nga lista (ose shkruani adresën e saj) dhe lidhuni. Mbajeni aplikacionin të hapur me ekranin ndezur (*Display & Brightness → Auto‑Lock → Never* për shfaqjen); telefoni i kontrollit duhet të qëndrojë i lidhur me karikuesin.
7. Nuk disponohen në iOS: lidhja Bluetooth, Wi‑Fi Direct dhe porta e heshtur SMS/thirrjesh. Aplikacioni për iPhone nuk është provuar ende në telefona realë.

## Gjashtë epokat

- **1985 · rrotullues** — një disk i rrumbullakët që e rrotulloni vërtet; pulset dëgjohen; dy zile të gjata.
- **1995 · tastierë** — tone DTMF, bllok numrash, mesazhe pager.
- **2003 · celular** — emra në listën e kontakteve, identifikimi i thirrësit, SMS e kufizuar në 160 karaktere.
- **2025 · smartfon** — njerëzit në radhë të parë: prekni një kontakt të fundit për të telefonuar; pamje moderne e errët; bisedë deri në 500 karaktere; një zile e butë marimba.
- **2045 · pajisje të veshshme** — pa tastierë, telefononi duke zgjedhur një emër; zilja është një tik pëshpërimë pothuajse e padëgjueshme; shkundni telefonin ose prekni ekranin për t'iu përgjigjur ose për ta mbyllur; mesazhe pëshpërimë deri në 200 karaktere.
- **2080 · mendje e përbashkët** — pa receptor: akordoheni me një mendje brenda rrezes; një ton i ngadaltë që fryhet në vend të zilës; mendime deri në 60 karaktere.

## Si funksionon linja e përbashkët

<p align="center"><img src="docs/partyline.svg" width="620" alt="linja e përbashkët"></p>

1. Dy telefona *çiftohen* nga kontrolli (ose automatikisht në çifte). Ata ndajnë linjën N, vendet 1 dhe 2.
2. Një thirrje për abonentin 1 u bie të dy telefonave; abonenti 1 dëgjon kadencën e numrit të vet (një zile e gjatë), abonenti 2 dëgjon tjetrën (dy zile të shkurtra).
3. Kush përgjigjet merr thirrjen; telefoni tjetër pushon së ziri.
4. Sa kohë linja është në përdorim, fqinji që ngre receptorin dëgjon bisedën dhe palët dëgjojnë një klikim të lehtë.
5. Një dëgjues mund të *ndërhyjë* dhe të flasë; një thirrje për një telefon të çiftuar, linja e të cilit është e zënë, merr tonin e zënë.
6. Kontrolli mund ta monitorojë çdo linjë në heshtje (pa klikim).

## Dokumentacioni

- [Udhëzuesi i përdoruesit](docs/GUIDE.md)
- [Protokolli](docs/PROTOCOL.md) *(anglisht)*
- [Auditi kundërshtar](docs/AUDIT.md) *(anglisht)*
- [Regjistri i ndryshimeve](CHANGELOG.md) *(anglisht)*
- [Vlerësim i sinqertë dhe krahasim](docs/REVIEW.md) *(anglisht)*
- [Faqja e prezantimit](https://chiuta.github.io/CUPLAJ/)

## Gjendja e sinqertë

Logjika e qendrës (thirrjet, linja e përbashkët, lejet, kufijtë, ruajtja) mbulohet nga më shumë se 250 kontrolle automatike që ekzekutohen në një JVM. Ndërfaqja e përdoruesit e Android dhe rruga e audios janë kontrolluar për tipe kundrejt SDK-së së Android 14, por **ende nuk janë provuar në pajisje fizike**; APK-ja ndërtohet nga GitHub Actions. Provojeni me disa telefona para një shfaqjeje. Trafiku në rrjetin lokal nuk është i enkriptuar (PIN-i dhe kodi i dhomës i mbajnë jashtë të huajt e ndershëm, nuk janë kriptografi). Rrjetëzimi i versionit 1.1 (enkriptim, P2P, SIP, SMS) mbulohet nga teste të qendrës kundrejt një serveri SIP të simuluar, por **nuk** është provuar me operatorë realë, NAT-e ose karta SIM. Lidhjet Bluetooth, Wi‑Fi Direct dhe mDNS (1.2) përdorin të njëjtin shtresë transporti, të testuar në JVM me kanale të simuluara, por **nuk** janë provuar në pajisje reale; sjellja ndryshon mes prodhuesve të telefonave. Lidh dhe përdor (bashkim automatik, ftesa, Wi‑Fi Aware, 1.3) **nuk** është testuar në pajisje; formati i ftesës mbulohet nga teste JVM. Korrigjimet e auditit 1.4 dhe kodekët AIR mbulohen nga teste JVM (zhurmë e simuluar, zhvendosje ore, çelës i gabuar, interferencë); kodi për elektrikun e dorës, kamerën, mikrofonin, altoparlantin, motorin dhe akselerometrin **nuk** është testuar në telefona realë, dhe rrezja dhe shpejtësia reale do të ndryshojnë. Veçoritë 1.5 mbulohen nga teste JVM (vlerësimi i orës, vonesat, rregullat e sondazheve, kufijtë e fotosensitivitetit); mbivendosjet në ekran, trajtimi i butonit të kufjeve dhe saktësia reale e orës në telefona **nuk** janë testuar në pajisje. Veçoritë 1.6 mbulohen nga teste JVM (kurba e ducking, fuzzing dhe vërshim i parserit OSC, integriteti i transferimit të skedarëve dhe siguria e shtigjeve, rele e qendrës); luajtja e imazheve, videove dhe klipeve, zgjedhësi i skedarëve dhe dialogët e cilësimeve **nuk** janë testuar në pajisje. Zonat, rregullat, matësi, efektet zanore dhe gjuhët mbulohen nga teste JVM (motori i rregullave, rregullat e qendrës, agregimi i matësit, filtrat e zërit të matur sipas frekuencës); sinjalet reale zanore brenda ambienteve, matjet e mikrofonit dhe akselerometrit dhe cilësia e zërit në telefona **nuk** janë testuar në pajisje. Një sinjal i regjistruar mund të riprodhohet një herë për çdo numër sekuence, prandaj zonat janë për atmosferë, jo për siguri. Paketat Art‑Net, zbehjet DMX, mesazhet MIDI, modelet Morse, raporti dhe logjika e qendrës për valët, lojën me pëshpërimë, sekretin e ndarë dhe raportin mbulohen nga teste JVM; shiriti fantazmë, tavolinat reale të dritave dhe pajisjet MIDI, si dhe gjithçka në telefona realë, nuk janë testuar. **iOS:** bërthama Swift testohet në macOS në CI dhe aplikacioni ndërtohet për simulatorin, por **nuk është provuar në iPhone realë ose kundrejt një ofruesi real SIP**.

## Ndërtimi

Kërkon JDK 17. `./gradlew assembleRelease` prodhon `app/build/outputs/apk/release/app-release.apk` (e nënshkruar me çelësin e debug-ut, e instalueshme drejtpërdrejt). Testet njësi: `./gradlew test`. Workflow-i te `.github/workflows` bën të dyja me mjete Node ≥ 24 në Ubuntu 26.04.

## Privatësia

Pa analitikë, pa serverë, pa llogari. Audioja dhe mesazhet udhëtojnë vetëm brenda rrjetit tuaj lokal, mes telefonave dhe qendrës. Qendra i ruan numrat, grupet dhe çiftimet në telefonin e kontrollit, që një rinisje të mos i humbasë.

## Mbështetni projektin

CUPLAJ është falas dhe trade‑free. Nëse i ndihmon shfaqjes suaj, mund t'i blini autorit një kafe: <https://buymeacoffee.com/echo.of.the.strings>.

## Licenca

MIT © Alexandru‑Ionuț Chiuță (Alexio).
