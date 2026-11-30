# CUPLAJ — Používateľská príručka

[English](GUIDE.md) · [Română](GUIDE.ro.md) · [Français](GUIDE.fr.md) · [Italiano](GUIDE.it.md) · [Español](GUIDE.es.md) · [Português](GUIDE.pt.md) · [Deutsch](GUIDE.de.md) · [Magyar](GUIDE.hu.md) · [Українська](GUIDE.uk.md) · [Romani čhib](GUIDE.rmy.md) · [Türkçe](GUIDE.tr.md) · [Qırımtatarca](GUIDE.crh.md) · [Русский](GUIDE.ru.md) · [Српски](GUIDE.sr.md) · **Slovenčina** · [Български](GUIDE.bg.md) · [Hrvatski](GUIDE.hr.md) · [Ελληνικά](GUIDE.el.md) · [ייִדיש](GUIDE.yi.md) · [Čeština](GUIDE.cs.md) · [Polski](GUIDE.pl.md) · [Հայերեն](GUIDE.hy.md) · [Русиньскый язык](GUIDE.rue.md) · [Shqip](GUIDE.sq.md) · [Македонски](GUIDE.mk.md) · [Esperanto](GUIDE.eo.md) · [Latina](GUIDE.la.md)

_Verzia: 1.10.0 · Posledná aktualizácia: 2026-11-26_

## 1. Pred predstavením

- Použite jednu sieť Wi‑Fi pre všetky telefóny alebo hotspot riadiaceho telefónu. Na routeroch vypnite *client isolation* (izoláciu klientov).
- Nainštalujte APK, udeľte povolenia pre mikrofón a oznámenia a v ponuke **Aa** v aplikácii zvoľte *Keep the app alive*, aby systém aplikáciu neuspal.
- Nabite všetky telefóny; riadiaci telefón zobrazuje úrovne batérie a upozorní pod 20 %.

## 2. Roly a čísla

- **Control (Riadenie)** — centrum (hub); vidí všetko, posiela narážky (cues), páruje telefóny. Číslo 100.
- **Actor (Herec)** — potrebuje PIN; môže vysielať posádke a volať komukoľvek. Čísla od 201.
- **Spectator (Divák)** — prijíma hovory, správy a narážky; môže hovoriť iba s posádkou. Šesťmiestne čísla.
- Riadenie môže zmeniť ľubovoľné číslo a priradiť skupiny (napríklad *balkón*, *pivnica*).

## 3. Používanie telefónu

- **1985** — zdvihnite slúchadlo (tlačidlo), počkajte na tón, otočte číselníkom; číslo sa po krátkej pauze vytočí samo.
- **1995** — zdvihnite a potom použite klávesnicu; zápisník uvádza čísla, ktoré pridalo riadenie.
- **2003** — napíšte číslo a stlačte *Call*; správy sú obmedzené na 160 znakov.
- Zvoniaci telefón možno prijať z oznámenia, dokonca aj na zamknutej obrazovke.

## 4. Spoločná linka v praxi

- Na karte Control vyberte dve zariadenia a stlačte *Couple 2*, alebo stlačením *Auto pairs* spárujte všetky voľné telefóny.
- Pomocou *Listen in* na riadení sledujte linku bez toho, aby vás bolo počuť.
- Možnosti umožňujú vypnúť počúvanie susedov, cvaknutie alebo správy medzi telefónmi.

## 5. Narážky (cues)

- Vyberte cieľ (všetci, diváci, herci, vybrané zariadenia, skupina, jedno číslo), druh a text, potom *Send cue*.
- Príklady: `Mother;204455` pridá kontakt; `1;It is nearly midnight` zmení obrazovku na čiernu so slabým textom; `Dr. Voss;204455;Come to the cellar` vytvorí fantómový hovor, ktorý prehovorí po prijatí.

## 6. Scenár

- Zostavte predstavenie ako kroky s cieľom, druhom, textom a oneskorením. **GO** odošle ďalší krok; **PLAY** automaticky spustí zvyšok od vybraného kroku.
- Exportujte scenár ako JSON a importujte ho na inom riadiacom telefóne.

## 7. Riešenie problémov

- *No hubs found* — skontrolujte, či ide o tú istú sieť, vypnite izoláciu klientov alebo zadajte adresu centra.
- *Wrong PIN / room code* — riadenie zobrazuje oboje na svojej úvodnej obrazovke.
- *Port busy* — zatvorte každú inú aplikáciu, ktorá používa port 8470.
- *Silent calls* — skontrolujte povolenie mikrofónu a prepínač reproduktora na karte Voice.

## 8. Internet, VoIP a mobilná sieť (1.1)

- **Sieťový kľúč** — na úvodnej obrazovke zapnite *Encrypted link*; riadenie zobrazí kľúč (xxxx‑xxxx‑xxxx‑xxxx). Zadajte ho do poľa *Network key* na každom ďalšom telefóne. Bez správneho kľúča centrum spojenie odmietne. Používajte ho vždy, keď prevádzka opúšťa vašu lokálnu sieť.
- **Z internetu** — presmerujte na routeri TCP 8470 a UDP 8472 na riadiaci telefón a verejnú adresu (`host` alebo `host:port`) zadajte do poľa *Hub address*. Na mobilných dátach nie je potrebné nič iné.
- **P2P** — na karte Control možnosť *Direct calls* prepína medzi vypnuté / iba lokálna sieť / kdekoľvek. *Anywhere* umožní dvom telefónom zistiť verejnú IP toho druhého; riadenie nemôže počas priameho hovoru sledovať, stlmiť ani doň vstúpiť (keď to potrebuje, automaticky prepne späť na relé).
- **Linka SIP** — Settings → *VoIP / SIP line…*: server, používateľ, heslo, voliteľná doména a interné číslo pre prichádzajúce hovory (predvolene 100). Aby sa zmena prejavila, reštartujte centrum. Personál vytáča `0` + externé číslo; diváci nemôžu uskutočňovať externé hovory. Každý hovor je obmedzený na 15 minút. SIP a RTP nie sú šifrované.
- **SMS** — Settings → *SMS gateway* (vyžaduje SIM kartu a povolenia SMS). Personál na karte Messages zvolí *SMS to a real phone number*; prichádzajúce SMS sa personálu zobrazia ako správy od *SMS*. Limit: 20 za minútu. Účtujú sa poplatky operátora.
- **Skutočný hovor** — narážka *real phone call* otvorí vytáčač telefónu s číslom. Android aplikácii nedovoľuje presmerovať mobilný hovor do spoločnej linky, takže zvuk hovoru GSM nemožno premostiť; na to použite linku SIP.

## 9. Pripojenie bez routera (1.2)

- **To isté centrum, akékoľvek spojenie** — hovory, spoločná linka, narážky, šifrovanie a PIN fungujú rovnako na každom spojení; mení sa iba spôsob, akým sa telefón k centru dostane.
- **Hotspot, tethering cez USB, Ethernet** — akékoľvek spojenie, ktoré telefónom poskytne sieť IP, funguje bez nastavenia; použite adresu alebo nechajte centrum nájsť.
- **Bluetooth** — na riadiacom telefóne spustite centrum s *Bluetooth link: ON* a stlačte *Make visible by Bluetooth*. Na ostatných telefónoch stlačte *Find via Bluetooth* a vyberte riadiaci telefón (🔵). Dosah je krátky a na jedno centrum sa zmestí asi 7 telefónov; hlas sa komprimuje automaticky. Párovanie nie je potrebné; prístup je stále chránený PIN-om, kódom miestnosti a sieťovým kľúčom.
- **Wi‑Fi Direct** — na riadiacom telefóne spustite centrum s *Wi‑Fi Direct group: ON*. Na ostatných telefónoch stlačte *Find Wi‑Fi Direct* a vyberte riadiaci telefón (📡); riadiaci telefón vás môže požiadať o schválenie každého telefónu. Po pripojení sa centrum zobrazí v zozname. Telefóny zvyčajne nemôžu zostať v svojej bežnej sieti Wi‑Fi, kým sú v skupine Wi‑Fi Direct, a niektoré modely nepodporujú, aby bol riadiaci telefón oboje.
- **mDNS** — centrum sa ohlasuje aj cez mDNS/DNS‑SD (🌐), čím sa nájde v sieťach, ktoré blokujú bežný broadcast.
- **Nie je zahrnuté** — Wi‑Fi Aware (podporuje ho málo telefónov) a Nearby Connections od Googlu (vyžaduje Google Play Services, ktorým sa táto trade‑free aplikácia vyhýba). Bluetooth Low Energy je na hlas príliš pomalý.

## 10. Plug and play (1.3)

- **Riadiaci telefón** — zvoľte *Control*, potom *Start the hub*. So zapnutým *Plug & play* (predvolene) CUPLAJ otvorí Wi‑Fi / hotspot, mDNS, Bluetooth a Wi‑Fi Aware a vytvorí skupinu Wi‑Fi Direct, keď nie je k dispozícii sieť Wi‑Fi. Potvrďte jedinú výzvu na povolenie. Nastavenia zobrazujú aktívne spojenia.
- **Ostatné telefóny, najjednoduchšie** — na riadiacom telefóne Settings → *Share invitation for spectators* (alebo *actors*); odošlite odkaz ľubovoľnou aplikáciou. Každý, kto naň klepne s nainštalovaným CUPLAJ, sa nakonfiguruje (adresa, kľúč, PIN, miestnosť) a pripojí.
- **Ostatné telefóny, bez odkazu** — zvoľte rolu a klepnite na *Find and join automatically*. CUPLAJ prehľadá všetky spojenia naraz (Wi‑Fi, mDNS, Bluetooth, Wi‑Fi Direct, Wi‑Fi Aware) a pripojí sa k najlepšiemu centru, aké nájde: najprv lokálna sieť, naposledy Bluetooth.
- **Wi‑Fi Aware** — telefóny, ktoré ho podporujú, sa nájdu navzájom bez routera a bez nastavenia. Mnohé telefóny ho nepodporujú; ak ho váš nepodporuje, nič sa nepokazí.
- **Bezpečnosť** — pozvánka môže vytvoriť iba diváka alebo herca, nikdy nie riadiaci telefón. Odkazy obsahujú kľúč a PIN, preto ich posielajte iba ľuďom, ktorých pozývate.

## 11. Posilnené zabezpečenie + AIR (1.4)

- **Bezpečnejšie centrum** — 6‑ciferný náhodný PIN, nový kľúč pre každé spojenie, limity na neoverené spojenia a veľkosť správ, zablokovanie po opakovaných nesprávnych PIN a potvrdenie pred použitím akéhokoľvek odkazu na pozvánku.
- **LUMEN (svetlo)** — riadiaci telefón bliká svojou baterkou; iný telefón ju sleduje zadnou kamerou. Stlmte svetlo v miestnosti, 1–3 m, namierte baterku na kameru. Pomalé (niekoľko sekúnd), ale funguje cez akúkoľvek stenu šumu.
- **SONUS (zvuk)** — reproduktor prehráva tónový kód, takmer ultrazvukový (pre väčšinu dospelých nepočuteľný) alebo počuteľný; druhý telefón počúva mikrofónom. Prenáša narážky a pozvánku do centra (adresa a PIN).
- **TACTUS (vibrácia)** — vibračný motor vysiela krátke a dlhé impulzy; iný telefón položený na tom istom povrchu ich cíti akcelerometrom. Funguje v tichu a tme, prenáša krátke narážky.
- **Použitie** — Settings → *Air links*: zapnite počúvače, ktoré chcete (kamera / mikrofón / akcelerometer; telefón požiada o povolenie), potom na riadiacom telefóne stlačte tlačidlo odoslania. Pakety nesú krátku overovaciu značku zo sieťového kľúča a nemožno ich prehrať znova.

## 12. Riadenie predstavenia (1.5)

- **Spoločný okamih** — začnite text narážky `@3.5;`, aby sa spustila za 3,5 s od teraz na všetkých telefónoch naraz. Telefóny synchronizujú svoje hodiny s centrom pri pripojení a každú minútu; narážka s oneskorením viac ako 10 s sa zahodí namiesto spustenia v neaktuálnom čase.
- **PANIC** — druh narážky *PANIC: stop everything* umlčí zvonenie, vibrácie, reč, zvukové efekty, čierne a farebné obrazovky, falošné hovory a čakajúce časované narážky. Funguje aj cez AIR.
- **Farba** — `#RRGGBB;seconds;pulses per second` vyplní obrazovku. Impulzy sú obmedzené na 2 za sekundu kvôli divákom citlivým na svetlo; dlhé stlačenie obrazovky ju zatvorí.
- **Hlasovanie (poll)** — `question;option 1;option 2;…` sa pýta divákov a hercov; každý telefón má jeden hlas (dá sa zmeniť). *End poll* zobrazí výsledok riadiacemu telefónu. Hlasovania môžu byť krokmi scenára.
- **Doručenie** — po každej narážke riadiaci telefón zobrazí *sent to N of M phones online*. **Hardvérové PTT** — Settings → *Hardware PTT key* zmení tlačidlo slúchadiel a zvýšenie hlasitosti na push‑to‑talk, kým je aplikácia v popredí.

## 13. Médiá, OSC, priorita (1.6)

- **Priorita PA** — kým riadiaci telefón (alebo herec) hovorí všetkým, každý ďalší zvuk na telefónoch klesne na 30 % a plynule sa vráti. Settings → *PA priority* to vypne.
- **Mediálne narážky** — na riadiacom telefóne karta Cue → *Send a file…* vyberie súbor s obrázkom, videom alebo zvukom (do 8 MB) a po častiach ho odošle vybraným telefónom; každý telefón skontroluje veľkosť a kontrolný súčet a poškodený súbor ignoruje. Potom použite druhy narážok *Image on screen*, *Video on screen* alebo *Audio clip* (nechajte text prázdny, aby sa použil posledný súbor, alebo `code;seconds`). Dlhé stlačenie zatvorí obrázok alebo video. Telefóny, ktoré sa pripoja neskôr, súbor nemajú: odošlite ho znova.
- **OSC out** — Settings → *OSC*: každá narážka sa odošle aj ako `/cuplaj/cue <to> <kind> <text>` cez UDP na svetelný alebo zvukový pult, QLab alebo Companion.
- **OSC in** — pult môže posielať `/cuplaj/<hub PIN>/go`, `/panic`, `/stop` alebo `/cue <to> <kind> <text>` na riadiaci telefón (predvolený port 8473). PIN v adrese je jediná ochrana: udržujte sieť predstavenia súkromnú. Prijíma sa najviac 20 správ za sekundu.
- **Nie je zahrnuté** — iOS (iba Android), programový prenos (program feed) a viac než existujúce skupinové kanály.

## 14. Inteligentné predstavenie (1.7)

- **Zóny** — dajte telefón do miestnosti (alebo do vrecka postavy), Settings → *Air links* → *Zone beacon* a klepajte, kým nezobrazí číslo zóny 1–9: každých 7 s prehrá takmer ultrazvukový kód, ktorý väčšina ľudí nepočuje. Telefóny publika so zapnutým *Listen: SONUS* hlásia, ktorú zónu počujú; riadiaci telefón zobrazí 📍 vedľa ich mena. Ticho po dobu 30 s znamená, že odišli.
- **Pravidlá** — riadiaci telefón, Settings → *Rules*, jedno na riadok: `zone 3 once > self | text | Welcome, {name}`, `pollwin 1 > all | color | #00ff00;3`, `meter noise 70 > all | blackout | 1;`, `pollwin 2 > all | goto | Ending B`. *self* je osoba, ktorá pravidlo spustila; `goto` presunie scenár na krok podľa názvu alebo čísla, takže hlasovanie môže vybrať príbeh.
- **Meter davu** — na karte cue: *Measure noise* alebo *movement* počas 5 s na vybraných telefónoch. Každý telefón odošle iba číslo 0–100, nikdy nie zvuk. Uvidíte priemer, vrchol a koľko telefónov odpovedalo a pravidlá môžu reagovať.
- **Hlasové efekty** — vyberte telefóny v zozname riadenia, *Voice effect…*: robot, staré rádio, ozvena, hlboký, vysoký, lo‑fi. Efekt sa použije na tom telefóne pred odoslaním, takže každý, kto ho počuje, dostane ten istý hlas.
- **Titulky a jazyky** — druh narážky *Caption* zobrazuje veľké titulky; ľubovoľná textová narážka môže niesť `en=Hello|ro=Salut|fr=Bonjour` a každý telefón použije svoj vlastný jazyk (potom angličtinu, potom prvý). `{name}` a `{number}` sa zmenia na vlastné meno a číslo prijímajúceho telefónu.

## 15. Javiskové nástroje (1.8)

- **Svetlá a hudba** — druhy narážok *dmx* (`0;1=255,2-4=128;2000` = vesmír 0, kanál 1 naplno, kanály 2–4 na polovicu, 2 s prechod) a *midi* (`note 60 127`, `cc 7 100`, `pc 5`, `mmc play`) bežia na riadiacom telefóne: Settings → *Art‑Net / DMX output* posiela Art‑Net (UDP 6454) do uzla alebo pultu v tej istej sieti Wi‑Fi; MIDI ide na prvé nájdené zariadenie MIDI cez USB/Bluetooth.
- **Vlna** — začnite text narážky `~150;` (po prípadnom `@3;`) a centrum ju pošle telefónom jeden po druhom v poradí čísel, s odstupom 150 ms: vlnenie cez miestnosť.
- **Hra na tichú poštu** — *Show tools → Whispering game*: napíšte správu a telefónne čísla v poradí; každý človek vidí, čo mu odovzdal predchádzajúci, môže to zmeniť a odovzdá to ďalej. Riadiaci telefón dostane originál a každé skreslenie.
- **Rozdelené tajomstvo** — veta sa rozdelí slovo po slove medzi telefóny; kto ako prvý povie celú vetu (Settings → *Say the secret phrase*), vyrieši to; riadiacemu telefónu sa povie kto, a spúšťač pravidla `solved` môže spustiť narážku (napr. otvoria sa dvere).
- **Duchovia na páske (Ghost tape)** — nahrajte až 60 s mikrofónu jedného telefónu v centre a neskôr ho prehrajte ľubovoľnej skupine ako hlas odnikiaľ (rezervovaný zdroj 253).
- **Svetlá v hľadisku** — druh narážky *house*: zastaví všetko (ako PANIC), zavibruje, zobrazí bielu obrazovku a pokojnú správu. **Morse** — druh narážky *morse* zavibruje text v Morseovej abecede.
- **Správa** — *Show tools → Report*: súbor Markdown s celkovými hodnotami, hovormi/správami/vstupmi do zón/batériou pre každý telefón a úplnou časovou osou, zdieľaný ľubovoľnou aplikáciou.
- **Limity a bezpečnosť (1.8)** — vlna nikdy netrvá dlhšie než 20 s (krok sa pre veľké miestnosti zmenšuje; najviac 4 vlny naraz); telefón v hre na tichú poštu, ktorý neodpovie do 90 s, sa preskočí; rozdelené tajomstvo potrebuje vetu s aspoň 2 slovami a 4 latinskými písmenami alebo číslicami (kontrola odhadu ignoruje veľkosť písmen, diakritiku a interpunkciu); naraz sa prehráva jedna páska duchov; Morse sa skracuje na 45 s; Art‑Net nič neposiela až do prvej narážky *dmx* (takže zapnutím nemôže zhasnúť osvetľovaciu zostavu) a udržuje až 8 vesmírov; *dmx* a *midi* fungujú iba na riadiacom telefóne (narážky a scenáre tam), nie ako akcie pravidiel.

## 16. Referenčný prehľad narážok (všetky druhy)

- **Predpony** — `@3.5;` spustí narážku po 3,5 s na všetkých telefónoch naraz; `~150;` (po `@…;`) ju pošle telefónom jeden po druhom, s odstupom 150 ms; `en=Hello|ro=Salut` vyberie jazyk každého telefónu; `{name}` a `{number}` sa na každom telefóne nahradia.
- **`text`** — Text na obrazovke: text zobrazený na celú obrazovku
- **`vibrate`** — Vibrácia: trvanie v ms (napr. 800)
- **`ring`** — Zvonenie: (text nie je potrebný)
- **`flash`** — Blesk: trvanie v ms (napr. 1500)
- **`speaker`** — Reproduktor: 1 = zapnutý, 0 = vypnutý
- **`contact`** — Pridať kontakt: Meno;číslo (napr. Mother;204455)
- **`era`** — Zmeniť éru: 1985, 1995, 2003, 2025, 2045 alebo 2080 (alebo zoznam: 1985,2080;4000)
- **`say`** — Hovorený hlas: text, ktorý sa má prečítať
- **`sound`** — Zvukový efekt: bell, siren, knock, static
- **`blackout`** — Čierna obrazovka: 1;text alebo 0
- **`fakecall`** — Fantómový hovor: Meno;číslo;vyslovené slová
- **`realcall`** — Skutočný telefónny hovor (otvorí vytáčač): číslo na vytočenie, napr. +40721000111
- **`panic`** — PANIC: zastaviť všetko: (bez textu)
- **`color`** — Farba na celú obrazovku: #RRGGBB;sekundy;impulzy za sekundu (max 2)
- **`poll`** — Hlasovanie (hlasovanie publika): otázka;možnosť 1;možnosť 2;… (2–6 možností)
- **`pollend`** — Ukončiť hlasovanie a zobraziť výsledok: (bez textu)
- **`image`** — Obrázok na obrazovke: kód súboru;sekundy (najprv odošlite súbor; prázdne = posledný súbor)
- **`video`** — Video na obrazovke: kód súboru;sekundy (najprv odošlite súbor; prázdne = posledný súbor)
- **`clip`** — Zvukový klip: kód súboru;sekundy (najprv odošlite súbor; prázdne = posledný súbor)
- **`caption`** — Titulok (titulky na obrazovke): text, alebo en=Hello|ro=Salut|fr=Bonjour (každý telefón zobrazí svoj jazyk; {name} = meno telefónu)
- **`dmx`** — Svetlá: Art‑Net/DMX (telefón Regie): vesmír;kanál=hodnota,rozsah=hodnota;prechod v ms — napr. 0;1=255,2-4=128;2000
- **`midi`** — Výstup MIDI (telefón Regie): note 60 127 [ch] · off 60 [ch] · cc 7 100 [ch] · pc 5 [ch] · mmc play|stop|record
- **`morse`** — Morseova abeceda vibráciou: text na odklepanie (písmená a číslice; ~ 60 znakov)
- **`house`** — Svetlá v hľadisku (bezpečnosť: zastaviť + biela obrazovka): (voliteľná) správa zobrazená na bielej obrazovke
- **Spúšťače a akcie pravidiel** — Jedno pravidlo na riadok: ‹kedy› > ‹kto› | ‹druh narážky› | ‹text›. Kedy: `zone 3 [once]`, `pollwin 0` (víťazná možnosť, od 0), `meter noise|motion 70` (priemer ≥ 70). Kto: all, staff, spectators, actors, self (ten, kto spustil), num:/id:/grp:. Druh narážky `goto` presunie scenár na krok podľa názvu alebo čísla. Text môže používať {name}. Tiež `solved` (rozdelené tajomstvo bolo uhádnuté).

## 17. Obrazovky a tlačidlá (presne ako v aplikácii)

- **Voice** — `ANNOUNCEMENT to all the phones` · `TALK TO THE CREW ONLY`
- **Control** — `Number` · `Group` · `Couple 2` · `Uncouple` · `Auto pairs` · `Listen in` · `Mute` · `Forget` · `Log` · `Call` · `Era …` · `Neighbour listening: …` · `Click on lift: …` · `Messages between phones: …` · `Direct calls (P2P): …` · `Send cue` · `Measure noise (5 s)` · `Measure movement (5 s)` · `Voice effect for selected phones…` · `Send a file (image, video, audio) to the selected phones…` · `Show tools: chain, secret, tape, report`
- **Script** — `Add step` · `GO ▶` · `⏮ Start` · `Delete` · `Export` · `Import`
- **Settings (ponuka Aa)** — `TEXT SIZE` · `Keep the app alive (battery optimisation)` · `🔍 Find and join automatically` · `Find via Bluetooth` · `Find Wi‑Fi Direct` · `Make visible by Bluetooth (5 min)` · `Share invitation for spectators` · `Share invitation for actors` · `VoIP / SIP line…` · `Air links: light, sound, vibration` · `Zone beacon (this phone, speaker): …` · `OSC: lighting / sound desks, QLab…` · `Art‑Net / DMX output (lights)` · `Rules: zone, poll, crowd → cue` · `PA priority: other sounds duck while the control phone speaks` · `Hardware PTT key: on (headset button, volume up)` · `Say the secret phrase` · `Reset the hub's memory (numbers, couplings)` · `About CUPLAJ` · `Exit`
- Možnosti v Settings a Control zobrazujú aj svoj stav (zap./vyp.).

## 18. iPhone a iPad (iOS)

- Aplikácia pre iOS je plnohodnotný klient a môže aj hostiť predstavenie (Control). Hovorí rovnakým protokolom, takže telefóny s Androidom a iOS sa môžu voľne miešať.
- Zostavenie: otvorte `ios/` (XcodeGen: `cd ios && xcodegen generate`), nastavte svoj podpisový tím v Xcode a spustite. Zatiaľ neexistuje zostavenie pre App Store ani TestFlight.
- Zahrnuté: hovory a spoločná linka, narážky, scenár, hlasovania, pravidlá, meter, médiá, ozvučenie (public address), Art‑Net, MIDI, OSC, priamy zvuk P2P, brána SIP, CUPLAJ‑AIR (svetlo, zvuk, vibrácia) a zvuk na pozadí.
- Na iOS nie je možné (bez verejného API): Bluetooth RFCOMM, Wi‑Fi Direct, tiché SMS a brána telefónnych hovorov. Použite hotspot iPhonu alebo spoločnú sieť Wi‑Fi; narážka *real call* otvorí vytáčač.
- Nechajte aplikáciu otvorenú so zapnutou obrazovkou a riadiaci telefón pripojený k nabíjačke. Zatiaľ sa spustili iba zostavenia pre simulátor a automatizované testy — **zatiaľ neskúšané na skutočných iPhonoch**.

---

[← README](../README.md)
