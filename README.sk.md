# CUPLAJ

[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · **Slovenčina** · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **Telefónia so spoločnou linkou (party line) pre pohlcujúce divadlo**

_Verzia: 1.10.0 · Posledná aktualizácia: 26. november 2026_

CUPLAJ mení flotilu bežných telefónov s Androidom na súkromnú telefónnu ústredňu pre pohlcujúce divadlo. Organizátori a herci hovoria s divákmi (a medzi sebou) cez miestnu sieť Wi‑Fi priestoru — bez cloudu, bez účtov, bez reklám. Jej charakteristickou črtou je *cuplaj*: spoločná **linka** pevných telefónov z 80. rokov až do približne roku 2006, kde sa dvaja účastníci delili o jednu linku, zvonili s rôznou kadenciou a mohli sa navzájom odpočúvať.

**[Získať APK](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [Stiahnuť pre iPhone/iPad (.ipa)](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [Všetky vydania](https://github.com/chiuta/CUPLAJ/releases)**

## Funkcie

- **Šesť telefónnych období** — 1985 s číselníkom, 1995 s klávesnicou, 2003 mobil (SMS 160), 2025 smartfón, 2045 nositeľné zariadenia (šepkané hovory, zatrasením prijmete), 2080 spoločná myseľ (bez klávesnice). Ovládanie prepína obdobie naživo alebo odošle *cestu v čase*, ktorá prejde všetkými.
- **Spoločná linka (cuplaj)** — dva telefóny zdieľajú jednu linku; hovor jednému zvoní na oboch s kadenciou volaného účastníka; sused, ktorý zdvihne prvý, hovor prijme; zdvihnutie slúchadla počas susedovho hovoru vám umožní počúvať a dokonca aj vstúpiť do hovoru.
- **Bez infraštruktúry** — jeden telefón (ovládanie) je rozbočovač (hub). Ostatné sa pripájajú cez Wi‑Fi alebo hotspot rozbočovača; rozbočovače sa nachádzajú automaticky; voliteľný kód miestnosti a PIN.
- **Hlas** — skutočné hovory (8 kHz), hlásenie push‑to‑talk z ovládania, zákulisný kanál pre štáb.
- **Podnety (cues)** — text na celú obrazovku, vibrácie, zvonenie, blesk, reproduktor, zmena obdobia, nový kontakt, hovorený hlas (lokálna syntéza reči z textu), zvukové efekty, čierna obrazovka, fantómový hovor.
- **Scenár** — zoznam podnetov s GO a PLAY (časované), zmena poradia, import/export ako JSON.
- **Nástroje ovládania** — čísla, skupiny, spárovanie/rozpárovanie, automatické páry, tiché sledovanie, stlmenie, zabudnutie, úrovne batérie, denník udalostí, stav, ktorý prežije reštarty, obmedzenie rýchlosti.
- **8 jazykov a prístupnosť** — angličtina, rumunčina, francúzština, taliančina, španielčina, portugalčina, nemčina, maďarčina; nastaviteľná veľkosť textu; prijatie z uzamknutej obrazovky; beží ďalej na pozadí.
- **Internet a mobilné dáta (1.1)** — pripojenie cez `host` alebo `host:port`; voliteľný sieťový kľúč AES‑128‑GCM; automatická kompresia G.711 mimo lokálnej siete; keepalive.
- **Priame P2P hovory (1.1)** — zvuk ide z telefónu do telefónu cez UDP s prerážaním (hole punching), s návratom na prenos cez rozbočovač; ovládanie to môže vypnúť, nastaviť len lokálne (predvolené) alebo kdekoľvek.
- **Brána VoIP / SIP (1.1)** — ovládací telefón sa registruje u poskytovateľa SIP alebo na ústredni PBX; štáb vytočí `0`+číslo na volanie von, prichádzajúce hovory SIP zvonia na interné číslo.
- **Mobilná sieť (1.1)** — SMS brána cez SIM ovládacieho telefónu (odosielanie a príjem), podnet *skutočný hovor*, ktorý otvorí vytáčač, a indikátor Wi‑Fi / mobilnej siete.
- **Viac spôsobov pripojenia (1.2)** — Bluetooth (bez smerovača, asi 7 telefónov), Wi‑Fi Direct (ovládací telefón vytvorí vlastnú sieť Wi‑Fi) a objavovanie cez mDNS, popri Wi‑Fi, hotspote, USB tetheringu, Ethernete a mobilných dátach.
- **Plug and play (1.3)** — ovládací telefón sám otvorí všetky vhodné spojenia; ostatné telefóny ťuknú na *Nájsť a pripojiť sa automaticky* alebo ťuknú na odkaz s pozvánkou. Pridáva Wi‑Fi Aware.
- **Spevnené a odrezané od siete (1.4)** — audit s nepriateľským publikom s opravami a CUPLAJ‑AIR: tri pôvodné protokoly, ktoré prenášajú podnety a pozvánky úplne bez siete (baterka → kamera, reproduktor → mikrofón, vibrácie → akcelerometer).
- **Riadenie predstavenia (1.5)** — podnety, ktoré sa spustia v jednom spoločnom okamihu, podnet PANIC, farebné podnety na celú obrazovku, ankety publika, potvrdenie doručenia a hardvérový kláves PTT. Porovnanie s Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio a Livecube je v `docs/COMPARISON.md`.
- **Všetko z porovnania, čo sa hodí do offline aplikácie len pre Android (1.6)** — priorita PA (ducking), OSC na vstupe aj výstupe pre svetelné a zvukové pulty a podnety s obrázkami, videom a zvukovými klipmi posielané cez rozbočovač.
- **Inteligentné predstavenie (1.7)** — zóny, ktoré sledujú publikum podľa zvuku, pravidlá („keď niekto vstúpi do zóny 3, pošli mu…“), merač davu, hlasové efekty, titulky, viacjazyčný a personalizovaný text, vetvenie príbehu.
- **Javiskové nástroje (1.8)** — svetlá Art‑Net/DMX, MIDI, vlny podnetov, hra na šepkanie, rozdelené tajomstvo, páska duchov, bezpečnostný podnet osvetlenia sály, Morseova abeceda vibráciami, správa po predstavení.
- **iPhone a iPad** — plný klient a hostiteľ (Control) v Swifte, rovnaký protokol ako na Androide, takže sa obe platformy v jednom predstavení voľne miešajú; zostavenie zo zdrojového kódu v Xcode (`ios/`).

## Rýchly štart

1. Získajte APK z karty *Actions* (artefakt `CUPLAJ-apk`) alebo zo stránky *Releases* a nainštalujte ho na každý telefón.
2. Na ovládacom telefóne spustite hotspot (alebo pripojte všetky telefóny k tej istej sieti Wi‑Fi).
3. Na ovládacom telefóne vyberte **Control** → *Start the hub*. Poznačte si PIN pre hercov a voliteľne kód miestnosti.
4. Na ostatných telefónoch vyberte **Spectator** alebo **Actor**, vyberte rozbočovač zo zoznamu (alebo napíšte jeho adresu) a pripojte sa.
5. Každý telefón dostane číslo (ovládanie 100, herci 201…, diváci 6 číslic). Zdvihnite slúchadlo a volajte.

> Android môže upozorniť na aplikácie nainštalované mimo Google Play (Play Protect): ťuknite na Viac podrobností, potom na Napriek tomu nainštalovať. Aktualizácie fungujú iba medzi zostaveniami podpísanými rovnakým kľúčom.

### Rýchly štart na iPhone a iPad

1. Stiahnite `CUPLAJ-<version>-ios-unsigned.ipa` zo stránky *Releases*. Je nepodpísaný, takže ho iOS priamo neotvorí.
2. Nainštalujte ho pomocou **AltStore** alebo **Sideloadly** so svojím Apple ID (bezplatné ID vydrží 7 dní a umožňuje 3 aplikácie; po vypršaní nainštalujte znova) alebo si ho zostavte sami: otvorte `ios/` v Xcode (`xcodegen generate`), vyberte svoj tím a spustite.
3. Na iOS 16 a novšom zapnite *Settings → Privacy & Security → Developer Mode* a reštartujte. Ak iOS hlási, že vývojár nie je dôveryhodný, dôverujte mu v *Settings → General → VPN & Device Management*.
4. Pri prvom spustení povoľte **Local Network** (na nájdenie rozbočovača), **Microphone** (hovory) a **Notifications** (upozornenia na prichádzajúce hovory). Kameru povoľte iba pre svetelné podnety.
5. Pripojte sa k rovnakej sieti Wi‑Fi ako ovládací telefón alebo k jeho hotspotu. iPhone môže byť tiež ovládaním: zapnite *Personal Hotspot*, vyberte **Control** → *Start the hub* a nechajte ostatných pripojiť sa k tomuto hotspotu.
6. Vyberte rozbočovač zo zoznamu (alebo napíšte jeho adresu) a pripojte sa. Nechajte aplikáciu otvorenú so zapnutou obrazovkou (*Display & Brightness → Auto‑Lock → Never* počas predstavenia); ovládací telefón by mal zostať zapojený do nabíjačky.
7. Na iOS nie je k dispozícii: pripojenie cez Bluetooth, Wi‑Fi Direct a tichá brána SMS/hovorov. Aplikácia pre iPhone zatiaľ nebola vyskúšaná na skutočných telefónoch.

## Šesť období

- **1985 · číselník** — okrúhly číselník, ktorý naozaj točíte; impulzy sú počuteľné; dve dlhé zvonenia.
- **1995 · klávesnica** — tóny DTMF, zápisník čísel, správy z pagera.
- **2003 · mobil** — mená v zozname kontaktov, identifikácia volajúceho, SMS obmedzené na 160 znakov.
- **2025 · smartfón** — ľudia na prvom mieste: ťuknutím na nedávny kontakt zavoláte; moderný tmavý vzhľad; četovanie do 500 znakov; jemné zvonenie marimby.
- **2045 · nositeľné zariadenia** — bez klávesnice, voláte výberom mena; zvonenie je sotva počuteľné šepotavé ťuknutie; zatrasením telefónu alebo ťuknutím na obrazovku prijmete alebo zavesíte; šepkané správy do 200 znakov.
- **2080 · spoločná myseľ** — bez slúchadla: naladíte sa na myseľ v dosahu; namiesto zvonenia pomaly sa zosilňujúci tón; myšlienky najviac 60 znakov.

## Ako funguje spoločná linka

<p align="center"><img src="docs/partyline.svg" width="620" alt="spoločná linka"></p>

1. Dva telefóny *spáruje* ovládanie (alebo automaticky v pároch). Zdieľajú linku N, pozície 1 a 2.
2. Hovor účastníkovi 1 zvoní na oboch telefónoch; účastník 1 počuje kadenciu svojho čísla (jedno dlhé zvonenie), účastník 2 počuje druhú (dve krátke zvonenia).
3. Kto zdvihne, ten hovor prijme; druhý telefón prestane zvoniť.
4. Kým je linka obsadená, sused, ktorý zdvihne slúchadlo, počuje rozhovor a strany počujú slabé cvaknutie.
5. Poslucháč môže *vstúpiť do hovoru* a hovoriť; hovor na spárovaný telefón, ktorého linka je obsadená, dostane obsadzovací tón.
6. Ovládanie môže ticho sledovať ľubovoľnú linku (bez cvaknutia).

## Dokumentácia

- [Používateľská príručka](docs/GUIDE.md)
- [Protokol](docs/PROTOCOL.md) *(v angličtine)*
- [Útočný audit](docs/AUDIT.md) *(v angličtine)*
- [Zoznam zmien](CHANGELOG.md) *(v angličtine)*
- [Úprimné zhodnotenie a porovnanie](docs/REVIEW.md) *(v angličtine)*
- [Prezentačná stránka](https://chiuta.github.io/CUPLAJ/)

## Úprimný stav

Logika rozbočovača (hovory, spoločná linka, oprávnenia, limity, perzistencia) je pokrytá viac než 250 automatickými kontrolami, ktoré bežia na JVM. Používateľské rozhranie Androidu a zvuková cesta boli typovo skontrolované voči SDK Androidu 14, ale **zatiaľ neboli testované na fyzických zariadeniach**; APK zostavuje GitHub Actions. Pred predstavením vyskúšajte s niekoľkými telefónmi. Prevádzka v lokálnej sieti nie je šifrovaná (PIN a kód miestnosti držia mimo čestných cudzincov, nie sú to kryptografia). Sieťové funkcie verzie 1.1 (šifrovanie, P2P, SIP, SMS) sú pokryté testami rozbočovača voči simulovanému serveru SIP, ale **neboli** vyskúšané na skutočných operátoroch, NAT ani SIM kartách. Spojenia Bluetooth, Wi‑Fi Direct a mDNS (1.2) zdieľajú rovnakú transportnú vrstvu, testovanú na JVM so simulovanými kanálmi, ale **neboli** vyskúšané na skutočných zariadeniach; správanie sa líši medzi výrobcami telefónov. Plug and play (automatické pripojenie, pozvánky, Wi‑Fi Aware, 1.3) **nie je** testovaný na zariadeniach; formát pozvánky je pokrytý testami JVM. Opravy z auditu 1.4 a kodeky AIR sú pokryté testami JVM (simulovaný šum, drift hodín, nesprávny kľúč, rušenie); kód pre baterku, kameru, mikrofón, reproduktor, motor a akcelerometer **nie je** testovaný na skutočných telefónoch a reálny dosah a rýchlosť sa budú líšiť. Funkcie 1.5 sú pokryté testami JVM (odhad hodín, oneskorenia, pravidlá ankiet, limity pre fotosenzitivitu); prekrytia obrazovky, spracovanie tlačidla slúchadiel a skutočná presnosť hodín na telefónoch **nie sú** testované na zariadeniach. Funkcie 1.6 sú pokryté testami JVM (krivka ducking, fuzzing a zaplavenie analyzátora OSC, integrita prenosu súborov a bezpečnosť ciest, prenos cez rozbočovač); prehrávanie obrázkov, videí a klipov, výber súborov a dialógy nastavení **nie sú** testované na zariadeniach. Zóny, pravidlá, merač, hlasové efekty a jazyky sú pokryté testami JVM (pravidlový nástroj, pravidlá rozbočovača, agregácia merača, hlasové filtre merané podľa frekvencie); skutočné zvukové majáky v interiéri, merania mikrofónom a akcelerometrom a kvalita hlasu na telefónoch **nie sú** testované na zariadeniach. Zaznamenaný maják možno prehrať raz na poradové číslo, takže zóny slúžia na atmosféru, nie na bezpečnosť. Pakety Art‑Net, prelínania DMX, správy MIDI, vzory Morseovej abecedy, správa a logika rozbočovača pre vlny, hru na šepkanie, rozdelené tajomstvo a správu sú pokryté testami JVM; páska duchov, skutočné svetelné pulty a zariadenia MIDI a všetko na skutočných telefónoch nie sú testované. **iOS:** jadro v Swifte sa testuje na macOS v CI a aplikácia sa zostavuje pre simulátor, ale **nebola vyskúšaná na skutočných iPhonoch ani voči skutočnému poskytovateľovi SIP**.

## Zostavenie

Vyžaduje JDK 17. `./gradlew assembleRelease` vytvorí `app/build/outputs/apk/release/app-release.apk` (podpísaný ladiacim kľúčom, inštalovateľný priamo). Jednotkové testy: `./gradlew test`. Pracovný postup v `.github/workflows` robí oboje s nástrojmi Node ≥ 24 na Ubuntu 26.04.

## Súkromie

Žiadna analytika, žiadne servery, žiadne účty. Zvuk a správy putujú iba vo vašej lokálnej sieti, medzi telefónmi a rozbočovačom. Rozbočovač uchováva čísla, skupiny a spárovania na ovládacom telefóne, aby ich reštart nestratil.

## Podporte projekt

CUPLAJ je zadarmo a trade‑free. Ak pomáha vášmu predstaveniu, môžete autorovi kúpiť kávu: <https://buymeacoffee.com/echo.of.the.strings>.

## Licencia

MIT © Alexandru‑Ionuț Chiuță (Alexio).
