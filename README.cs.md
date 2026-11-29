# CUPLAJ

[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · **Čeština** · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **Telefonie se společnou linkou pro imerzivní divadlo**

_Verze: 1.10.0 · Poslední aktualizace: 2026-11-26_

CUPLAJ promění flotilu obyčejných telefonů s Androidem v soukromou telefonní ústřednu pro imerzivní divadlo. Organizátoři a herci mluví s diváky (i mezi sebou) přes místní Wi‑Fi sál — bez cloudu, bez účtů, bez reklam. Jeho charakteristickou funkcí je *cuplaj*: sdílená **společná linka** (party line) pevných telefonů od 80. let do zhruba roku 2006, kde dva účastníci sdíleli jednu linku, zvonili v různém rytmu a mohli se vzájemně odposlouchávat.

**[Stáhnout APK](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [Stáhnout pro iPhone/iPad (.ipa)](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [Všechna vydání](https://github.com/chiuta/CUPLAJ/releases)**

## Funkce

- **Šest telefonních dob** — otočný číselník z roku 1985, klávesnice z roku 1995, mobil z roku 2003 (SMS 160), chytrý telefon z roku 2025, nositelná zařízení z roku 2045 (šeptané hovory, zatřesením přijmout), sdílená mysl z roku 2080 (bez klávesnice). Ovládání přepíná dobu naživo, nebo odešle *cestu časem*, která projde všemi.
- **Společná linka (cuplaj)** — dva telefony sdílejí jednu linku; hovor jednomu zazvoní oběma v rytmu volaného účastníka; soused, který zvedne první, hovor převezme; zvednutí sluchátka během sousedova hovoru umožní poslouchat, a dokonce vstoupit do hovoru.
- **Bez infrastruktury** — jeden telefon (ovládání) je rozbočovač. Ostatní se připojují přes Wi‑Fi nebo hotspot rozbočovače; rozbočovače se najdou automaticky; volitelný kód místnosti a PIN.
- **Hlas** — skutečné hovory (8 kHz), veřejné hlášení stisknutím a mluvením z ovládání, zákulisní kanál pro štáb.
- **Podněty (cues)** — text na celou obrazovku, vibrace, vyzvánění, blesk, reproduktor, změna doby, nový kontakt, mluvený hlas (místní převod textu na řeč), zvukové efekty, černá obrazovka, fantomový hovor.
- **Scénář** — seznam podnětů s GO a PLAY (časovaně), změna pořadí, import/export jako JSON.
- **Nástroje ovládání** — čísla, skupiny, spojení/rozpojení, automatické dvojice, tiché sledování, ztlumení, zapomenutí, stav baterií, protokol událostí, stav, který přežije restart, omezení rychlosti.
- **8 jazyků a přístupnost** — angličtina, rumunština, francouzština, italština, španělština, portugalština, němčina, maďarština; nastavitelná velikost textu; příjem hovoru ze zamčené obrazovky; běží dál na pozadí.
- **Internet a mobilní data (1.1)** — připojení přes `host` nebo `host:port`; volitelný síťový klíč AES‑128‑GCM; automatická komprese G.711 mimo místní síť; keepalive.
- **Přímé hovory P2P (1.1)** — zvuk jde z telefonu do telefonu přes UDP s hole punchingem, s návratem k přenosu přes rozbočovač; ovládání může P2P vypnout, omezit na místní síť (výchozí) nebo povolit kdekoli.
- **Brána VoIP / SIP (1.1)** — telefon ovládání se zaregistruje u poskytovatele SIP nebo ústředny PBX; štáb vytáčí `0`+číslo pro odchozí hovor a příchozí hovory SIP zvoní na vnitřní číslo.
- **Mobilní síť (1.1)** — brána SMS přes SIM kartu telefonu ovládání (odesílání i příjem), podnět *skutečný hovor*, který otevře číselník, a ukazatel Wi‑Fi / mobilní síť.
- **Další způsoby připojení (1.2)** — Bluetooth (bez routeru, asi 7 telefonů), Wi‑Fi Direct (telefon ovládání vytvoří vlastní síť Wi‑Fi) a vyhledávání pomocí mDNS, navíc k Wi‑Fi, hotspotu, tetheringu přes USB, Ethernetu a mobilním datům.
- **Plug and play (1.3)** — telefon ovládání sám otevře každé vhodné spojení; ostatní telefony klepnou na *Najít a připojit automaticky* nebo klepnou na odkaz pozvánky. Přidává Wi‑Fi Aware.
- **Zabezpečení a odpojení od sítě (1.4)** — audit pro nepřátelské publikum s opravami a CUPLAJ‑AIR: tři původní protokoly, které přenášejí podněty a pozvánky bez jakékoli sítě (svítilna → kamera, reproduktor → mikrofon, vibrace → akcelerometr).
- **Řízení představení (1.5)** — podněty spouštěné v jednom společném okamžiku, podnět PANIC, barevné podněty na celou obrazovku, ankety publika, potvrzení doručení a hardwarová klávesa PTT. Srovnání s Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio a Livecube v `docs/COMPARISON.md`.
- **Vše ze srovnání, co se hodí do aplikace jen pro Android a offline (1.6)** — přednost hlášení (ducking), vstup a výstup OSC pro světelné a zvukové pulty a obrazové, video a zvukové podněty odesílané přes rozbočovač.
- **Chytré představení (1.7)** — zóny, které sledují publikum podle zvuku, pravidla („když někdo vstoupí do zóny 3, pošli mu…“), měřič davu, hlasové efekty, titulky, vícejazyčný a personalizovaný text, větvení příběhu.
- **Jevištní nástroje (1.8)** — světla Art‑Net/DMX, MIDI, vlny podnětů, hra na šeptanou, rozdělené tajemství, duchová páska, bezpečnostní podnět rozsvícení sálu, Morseovka vibrací, zpráva po představení.
- **iPhone a iPad** — plnohodnotný klient i hostitel (Control) ve Swiftu, stejný protokol jako Android, takže se oba druhy dají v jednom představení volně míchat; sestavení ze zdrojového kódu v Xcode (`ios/`).

## Rychlý start

1. Získejte APK z karty *Actions* (artefakt `CUPLAJ-apk`) nebo ze stránky *Releases* a nainstalujte ho na každý telefon.
2. Na telefonu ovládání spusťte hotspot (nebo připojte všechny telefony ke stejné síti Wi‑Fi).
3. Na telefonu ovládání zvolte **Control** → *Start the hub*. Poznamenejte si PIN pro herce a případně kód místnosti.
4. Na ostatních telefonech zvolte **Spectator** nebo **Actor**, vyberte rozbočovač ze seznamu (nebo zadejte jeho adresu) a připojte se.
5. Každý telefon dostane číslo (ovládání 100, herci 201…, diváci 6 číslic). Zvedněte sluchátko a volejte.

> Android může varovat před aplikacemi nainstalovanými mimo Google Play (Play Protect): klepněte na More details, poté na Install anyway. Aktualizace fungují jen mezi sestaveními podepsanými stejným klíčem.

### Rychlý start na iPhonu a iPadu

1. Stáhněte `CUPLAJ-<version>-ios-unsigned.ipa` ze stránky *Releases*. Není podepsaný, takže ho iOS přímo neotevře.
2. Nainstalujte ho pomocí **AltStore** nebo **Sideloadly** se svým Apple ID (bezplatné ID vydrží 7 dní a povolí 3 aplikace; po vypršení nainstalujte znovu), nebo si ho sestavte sami: otevřete `ios/` v Xcode (`xcodegen generate`), vyberte svůj tým a spusťte.
3. Na iOS 16 a novějším zapněte *Settings → Privacy & Security → Developer Mode* a restartujte. Pokud iOS hlásí, že vývojáři nedůvěřuje, důvěřujte mu v *Settings → General → VPN & Device Management*.
4. Při prvním spuštění povolte **Local Network** (k nalezení rozbočovače), **Microphone** (hovory) a **Notifications** (upozornění na příchozí hovory). Kameru povolte jen pro světelné podněty.
5. Připojte se ke stejné síti Wi‑Fi jako telefon ovládání, nebo k jeho hotspotu. Ovládáním může být i iPhone: zapněte *Personal Hotspot*, zvolte **Control** → *Start the hub* a nechte ostatní připojit se k tomuto hotspotu.
6. Vyberte rozbočovač ze seznamu (nebo zadejte jeho adresu) a připojte se. Nechte aplikaci otevřenou se zapnutou obrazovkou (*Display & Brightness → Auto‑Lock → Never* po dobu představení); telefon ovládání by měl zůstat připojený k nabíječce.
7. Na iOS nedostupné: spojení přes Bluetooth, Wi‑Fi Direct a tichá brána SMS/hovorů. Aplikace pro iPhone zatím nebyla vyzkoušena na skutečných telefonech.

## Šest dob

- **1985 · otočný** — kulatý číselník, který skutečně otáčíte; pulzy jsou slyšet; dvě dlouhá zazvonění.
- **1995 · klávesnice** — tóny DTMF, zápisník čísel, zprávy z pageru.
- **2003 · mobil** — jména v seznamu kontaktů, identifikace volajícího, SMS omezené na 160 znaků.
- **2025 · chytrý telefon** — lidé na prvním místě: klepnutím na nedávný kontakt zavoláte; moderní tmavý vzhled; chat až 500 znaků; měkké vyzvánění marimby.
- **2045 · nositelná zařízení** — bez klávesnice, voláte výběrem jména; vyzvánění je sotva slyšitelné šeptané tikání; zatřesením telefonu nebo klepnutím na obrazovku hovor přijmete nebo zavěsíte; šeptané zprávy až 200 znaků.
- **2080 · sdílená mysl** — bez sluchátka: naladíte se na mysl v dosahu; pomalu sílící tón místo zvonění; myšlenky nejvýše 60 znaků.

## Jak funguje společná linka

<p align="center"><img src="docs/partyline.svg" width="620" alt="společná linka"></p>

1. Dva telefony *spojí* ovládání (nebo automaticky po dvojicích). Sdílejí linku N, místa 1 a 2.
2. Hovor účastníkovi 1 zazvoní na obou telefonech; účastník 1 slyší rytmus vlastního čísla (jedno dlouhé zazvonění), účastník 2 slyší ten druhý (dvě krátká zazvonění).
3. Kdo hovor přijme, ten ho převezme; druhý telefon přestane zvonit.
4. Dokud je linka obsazená, soused, který zvedne sluchátko, slyší rozhovor a účastníci slyší slabé cvaknutí.
5. Posluchač může *vstoupit do hovoru* a mluvit; hovor na spojený telefon, jehož linka je obsazená, dostane obsazovací tón.
6. Ovládání může kteroukoli linku tiše sledovat (bez cvaknutí).

## Dokumentace

- [Uživatelská příručka](docs/GUIDE.md)
- [Protokol](docs/PROTOCOL.md) *(anglicky)*
- [Útočný audit](docs/AUDIT.md) *(anglicky)*
- [Seznam změn](CHANGELOG.md) *(anglicky)*
- [Upřímné hodnocení a srovnání](docs/REVIEW.md) *(anglicky)*
- [Prezentační web](https://chiuta.github.io/CUPLAJ/)

## Upřímný stav

Logika rozbočovače (hovory, společná linka, oprávnění, limity, uchování stavu) je pokryta více než 250 automatickými kontrolami, které běží na JVM. Uživatelské rozhraní a zvuková cesta na Androidu byly zkontrolovány z hlediska typů proti Android 14 SDK, ale **dosud nebyly testovány na fyzických zařízeních**; APK sestavuje GitHub Actions. Před představením vyzkoušejte s hrstkou telefonů. Provoz v místní síti není šifrován (PIN a kód místnosti drží stranou poctivé cizince, nejsou to kryptografie). Síťové funkce verze 1.1 (šifrování, P2P, SIP, SMS) jsou pokryty testy rozbočovače proti simulovanému serveru SIP, ale **nebyly** vyzkoušeny se skutečnými operátory, NAT ani SIM kartami. Spojení Bluetooth, Wi‑Fi Direct a mDNS (1.2) sdílejí stejnou přenosovou vrstvu, testovanou na JVM se simulovanými kanály, ale **nebyla** vyzkoušena na skutečných zařízeních; chování se u jednotlivých výrobců telefonů liší. Plug and play (automatické připojení, pozvánky, Wi‑Fi Aware, 1.3) **není** testován na zařízeních; formát pozvánky je pokryt testy JVM. Opravy auditu 1.4 a kodeky AIR jsou pokryty testy JVM (simulovaný šum, posun hodin, špatný klíč, rušení); kód pro svítilnu, kameru, mikrofon, reproduktor, motorek a akcelerometr **není** testován na skutečných telefonech a skutečný dosah a rychlost se budou lišit. Funkce 1.5 jsou pokryty testy JVM (odhad hodin, zpoždění, pravidla anket, fotosenzitivní limity); překryvy obrazovky, obsluha tlačítka sluchátek a skutečná přesnost hodin na telefonech **nejsou** testovány na zařízeních. Funkce 1.6 jsou pokryty testy JVM (křivka ducking, fuzzing a zahlcení parseru OSC, integrita přenosu souborů a bezpečnost cest, přenos přes rozbočovač); přehrávání obrázků, videa a klipů, výběr souborů a dialogy nastavení **nejsou** testovány na zařízeních. Zóny, pravidla, měřič, hlasové efekty a jazyky jsou pokryty testy JVM (pravidlový stroj, pravidla rozbočovače, agregace měřiče, hlasové filtry měřené podle frekvence); skutečné zvukové majáky v interiéru, měření mikrofonem a akcelerometrem a kvalita hlasu na telefonech **nejsou** testovány na zařízeních. Nahraný maják lze přehrát jednou pro každé pořadové číslo, takže zóny slouží pro atmosféru, ne pro bezpečnost. Pakety Art‑Net, prolínání DMX, zprávy MIDI, vzory Morseovy abecedy, zpráva a logika rozbočovače pro vlny, hru na šeptanou, rozdělené tajemství a zprávu jsou pokryty testy JVM; duchová páska, skutečné světelné pulty a zařízení MIDI a vše na skutečných telefonech nejsou testovány. **iOS:** jádro ve Swiftu se testuje na macOS v CI a aplikace se sestavuje pro simulátor, ale **nebyla vyzkoušena na skutečných iPhonech ani se skutečným poskytovatelem SIP**.

## Sestavení

Vyžaduje JDK 17. `./gradlew assembleRelease` vytvoří `app/build/outputs/apk/release/app-release.apk` (podepsané ladicím klíčem, lze přímo instalovat). Jednotkové testy: `./gradlew test`. Pracovní postup v `.github/workflows` dělá obojí s nástroji Node ≥ 24 na Ubuntu 26.04.

## Soukromí

Žádná analytika, žádné servery, žádné účty. Zvuk a zprávy putují jen uvnitř vaší místní sítě, mezi telefony a rozbočovačem. Rozbočovač uchovává čísla, skupiny a spojení na telefonu ovládání, aby je restart neztratil.

## Podpořte projekt

CUPLAJ je zdarma a trade‑free. Pokud pomáhá vašemu představení, můžete autorovi koupit kávu: <https://buymeacoffee.com/echo.of.the.strings>.

## Licence

MIT © Alexandru‑Ionuț Chiuță (Alexio).
