# CUPLAJ — Uživatelská příručka

[English](GUIDE.md) · [Română](GUIDE.ro.md) · [Français](GUIDE.fr.md) · [Italiano](GUIDE.it.md) · [Español](GUIDE.es.md) · [Português](GUIDE.pt.md) · [Deutsch](GUIDE.de.md) · [Magyar](GUIDE.hu.md) · [Українська](GUIDE.uk.md) · [Romani čhib](GUIDE.rmy.md) · [Türkçe](GUIDE.tr.md) · [Qırımtatarca](GUIDE.crh.md) · [Русский](GUIDE.ru.md) · [Српски](GUIDE.sr.md) · [Slovenčina](GUIDE.sk.md) · [Български](GUIDE.bg.md) · [Hrvatski](GUIDE.hr.md) · [Ελληνικά](GUIDE.el.md) · [ייִדיש](GUIDE.yi.md) · **Čeština** · [Polski](GUIDE.pl.md) · [Հայերեն](GUIDE.hy.md) · [Русиньскый язык](GUIDE.rue.md) · [Shqip](GUIDE.sq.md) · [Македонски](GUIDE.mk.md) · [Esperanto](GUIDE.eo.md) · [Latina](GUIDE.la.md)

_Verze: 1.10.0 · Poslední aktualizace: 2026-11-26_

## 1. Před představením

- Použijte pro všechny telefony jednu síť Wi‑Fi nebo hotspot řídicího telefonu. Na směrovačích vypněte *izolaci klientů*.
- Nainstalujte APK, udělte oprávnění k mikrofonu a oznámením a v menu **Aa** v aplikaci zvolte *Udržovat aplikaci aktivní*, aby ji systém neuspal.
- Nabijte všechny telefony; řízení zobrazuje stav baterií a varuje pod 20 %.

## 2. Role a čísla

- **Řízení** — centrála; vidí vše, posílá podněty (cues), propojuje telefony. Číslo 100.
- **Herec** — potřebuje PIN; může vysílat k týmu a volat komukoli. Čísla od 201 výše.
- **Divák** — přijímá hovory, zprávy a podněty; může mluvit jen k týmu. Šestimístná čísla.
- Řízení může změnit libovolné číslo a přiřazovat skupiny (například *balkon*, *sklep*).

## 3. Používání telefonu

- **1985** — zvedněte sluchátko (tlačítko), počkejte na tón, otočte číselníkem; číslo se po krátké pauze vytočí samo.
- **1995** — zvedněte a pak použijte klávesnici; v zápisníku jsou čísla, která přidalo řízení.
- **2003** — napište číslo a stiskněte *Volat*; zprávy jsou omezeny na 160 znaků.
- Zvonící telefon lze zvednout z oznámení, i na zamčené obrazovce.

## 4. Společná linka v praxi

- Na kartě Řízení vyberte dvě zařízení a stiskněte *Propojit 2*, nebo stiskněte *Automatické dvojice* a spárují se všechny volné telefony.
- Pomocí *Odposlech* na řízení sledujte linku, aniž by vás bylo slyšet.
- V možnostech lze vypnout poslech sousedů, cvaknutí nebo zprávy mezi telefony.

## 5. Podněty (cues)

- Vyberte cíl (všichni, diváci, herci, vybraná zařízení, skupina, jedno číslo), druh a text, pak *Odeslat podnět*.
- Příklady: `Mother;204455` přidá kontakt; `1;It is nearly midnight` zčerná obrazovku se slabým textem; `Dr. Voss;204455;Come to the cellar` vyvolá fantomový hovor, který po přijetí promluví.

## 6. Scénář

- Sestavte představení jako kroky s cílem, druhem, textem a zpožděním. **GO** odešle další krok; **PLAY** spustí zbytek automaticky od vybraného kroku.
- Scénář exportujte jako JSON a naimportujte na jiném řídicím telefonu.

## 7. Řešení potíží

- *Nenalezeny žádné huby* — zkontrolujte, zda jste na stejné síti, vypněte izolaci klientů nebo zadejte adresu hubu ručně.
- *Špatný PIN / kód místnosti* — řízení zobrazuje oba na úvodní obrazovce.
- *Port je obsazený* — zavřete jinou aplikaci, která používá port 8470.
- *Tiché hovory* — zkontrolujte oprávnění k mikrofonu a přepínač reproduktoru na kartě Hlas.

## 8. Internet, VoIP a mobilní síť (1.1)

- **Síťový klíč** — na úvodní obrazovce zapněte *Šifrované spojení*; řízení zobrazí klíč (xxxx‑xxxx‑xxxx‑xxxx). Zadejte jej do pole *Síťový klíč* na každém dalším telefonu. Bez správného klíče hub spojení odmítne. Používejte jej vždy, když provoz opouští vaši lokální síť.
- **Z internetu** — na směrovači přesměrujte TCP 8470 a UDP 8472 na řídicí telefon a do pole *Adresa hubu* zadejte veřejnou adresu (`host` nebo `host:port`). Na mobilních datech nic dalšího netřeba.
- **P2P** — na kartě Řízení volba *Přímé hovory* přepíná mezi vypnuto / jen místní síť / kdekoli. *Kdekoli* umožní dvěma telefonům zjistit veřejnou IP adresu toho druhého; řízení nemůže přímý hovor monitorovat, ztlumit ani do něj vstoupit (když to potřebuje, automaticky se přepne zpět na relé).
- **Linka SIP** — Nastavení → *Linka VoIP / SIP…*: server, uživatel, heslo, volitelná doména a interní číslo pro příchozí hovory (výchozí 100). Změnu použijete restartem hubu. Personál vytáčí `0` + externí číslo; diváci nemohou volat ven. Každý hovor je omezen na 15 minut. SIP a RTP nejsou šifrovány.
- **SMS** — Nastavení → *Brána SMS* (vyžaduje SIM kartu a oprávnění k SMS). Personál na kartě Zprávy zvolí *SMS na skutečné telefonní číslo*; příchozí SMS se personálu zobrazují jako zprávy od *SMS*. Limit: 20 za minutu. Účtují se poplatky operátora.
- **Skutečný hovor** — podnět *skutečný telefonní hovor* otevře číselník telefonu s číslem. Android aplikaci nedovoluje převést mobilní hovor do společné linky, takže zvuk hovoru GSM nelze přemostit; k tomu použijte linku SIP.

## 9. Připojení bez směrovače (1.2)

- **Stejný hub, jakékoli spojení** — hovory, společná linka, podněty, šifrování a PIN fungují u každého spojení stejně; mění se jen způsob, jakým se telefon k hubu dostane.
- **Hotspot, USB tethering, Ethernet** — jakékoli spojení, které telefonům poskytne IP síť, funguje bez nastavení; použijte adresu nebo nechte hub vyhledat.
- **Bluetooth** — na řídicím telefonu spusťte hub s *Spojení Bluetooth: ZAP* a stiskněte *Zviditelnit přes Bluetooth*. Na ostatních telefonech stiskněte *Najít přes Bluetooth* a vyberte řídicí telefon (🔵). Dosah je krátký a na jeden hub se vejde asi 7 telefonů; hlas se komprimuje automaticky. Párování není nutné; přístup je i nadále chráněn PIN, kódem místnosti a síťovým klíčem.
- **Wi‑Fi Direct** — na řídicím telefonu spusťte hub s *Skupina Wi‑Fi Direct: ZAP*. Na ostatních telefonech stiskněte *Najít Wi‑Fi Direct* a vyberte řídicí telefon (📡); řídicí telefon může požadovat potvrzení každého telefonu. Po připojení se hub objeví v seznamu. Telefony obvykle nemohou zůstat na své běžné Wi‑Fi, když jsou ve skupině Wi‑Fi Direct, a některé modely nepodporují, aby řídicí telefon dělal obojí.
- **mDNS** — hub se také ohlašuje přes mDNS/DNS‑SD (🌐), čímž ho najdete v sítích, které blokují obvyklé vysílání (broadcast).
- **Nezahrnuto** — Wi‑Fi Aware (podporuje ho málo telefonů) a Google Nearby Connections (vyžaduje Google Play Services, kterým se tato aplikace bez obchodních vazeb (trade‑free) vyhýbá). Bluetooth Low Energy je pro hlas příliš pomalé.

## 10. Plug and play (1.3)

- **Řídicí telefon** — zvolte *Řízení*, pak *Spustit hub*. Při zapnutém *Plug & play* (výchozí) CUPLAJ otevře Wi‑Fi / hotspot, mDNS, Bluetooth a Wi‑Fi Aware a vytvoří skupinu Wi‑Fi Direct, pokud není k dispozici síť Wi‑Fi. Potvrďte jediný dotaz na oprávnění. V Nastavení uvidíte aktivní spojení.
- **Ostatní telefony, nejsnáze** — na řídicím telefonu Nastavení → *Sdílet pozvánku pro diváky* (nebo *herce*); odkaz pošlete libovolnou aplikací. Kdo na něj klepne s nainstalovanou aplikací CUPLAJ, je nastaven (adresa, klíč, PIN, místnost) a připojen.
- **Ostatní telefony, bez odkazu** — zvolte roli a klepněte na *Najít a připojit automaticky*. CUPLAJ prohledá všechna spojení najednou (Wi‑Fi, mDNS, Bluetooth, Wi‑Fi Direct, Wi‑Fi Aware) a připojí se k nejlepšímu nalezenému hubu: nejdřív místní síť, naposled Bluetooth.
- **Wi‑Fi Aware** — telefony, které ji podporují, se najdou navzájem bez směrovače a bez nastavování. Mnoho telefonů ji nepodporuje; pokud ji váš nemá, nic se nerozbije.
- **Bezpečnost** — pozvánka může vytvořit jen diváka nebo herce, nikdy řídicí telefon. Odkazy obsahují klíč a PIN, proto je posílejte jen lidem, které zvete.

## 11. Zabezpečení + AIR (1.4)

- **Bezpečnější hub** — náhodný 6místný PIN, nový klíč pro každé spojení, limity na neověřená spojení a velikost zprávy, zablokování po opakovaných chybných PIN a potvrzení před použitím jakéhokoli odkazu s pozvánkou.
- **LUMEN (světlo)** — řídicí telefon bliká svítilnou; jiný telefon ji sleduje zadní kamerou. Ztlumte osvětlení místnosti, vzdálenost 1–3 m, namiřte svítilnu na kameru. Pomalé (několik sekund), ale funguje přes jakoukoli stěnu šumu.
- **SONUS (zvuk)** — reproduktor přehrává tónový kód, téměř ultrazvukový (pro většinu dospělých neslyšitelný) nebo slyšitelný; druhý telefon poslouchá mikrofonem. Přenáší podněty a pozvánku do hubu (adresu a PIN).
- **TACTUS (vibrace)** — vibrační motor vysílá krátké a dlouhé pulzy; jiný telefon ležící na stejném povrchu je cítí akcelerometrem. Funguje v tichu a tmě, přenáší krátké podněty.
- **Použití** — Nastavení → *Vzdušné spoje*: zapněte požadované posluchače (kamera / mikrofon / akcelerometr; telefon požádá o oprávnění), pak na řídicím telefonu stiskněte tlačítko odeslání. Pakety nesou krátký ověřovací štítek odvozený ze síťového klíče a nelze je přehrát znovu.

## 12. Řízení představení (1.5)

- **Společný okamžik** — začněte text podnětu `@3.5;` a spustí se za 3,5 s od teď na všech telefonech najednou. Telefony synchronizují své hodiny s hubem při připojení a každou minutu; podnět opožděný o více než 10 s se zahodí, místo aby se spustil zastaralý.
- **PANIC** — druh podnětu *PANIC: zastavit vše* ztiší vyzvánění, vibrace, řeč, zvukové efekty, černé a barevné obrazovky, falešné hovory a čekající časované podněty. Funguje i přes AIR.
- **Barva** — `#RRGGBB;seconds;pulses per second` vyplní obrazovku. Pulzy jsou kvůli fotosenzitivním divákům omezeny na 2 za sekundu; dlouhým stiskem obrazovky ji zavřete.
- **Anketa** — `question;option 1;option 2;…` osloví diváky a herce; každý telefon má jeden hlas (lze změnit). *Ukončit anketu* zobrazí výsledek na řídicím telefonu. Ankety mohou být kroky scénáře.
- **Doručení** — po každém podnětu řídicí telefon zobrazí *odesláno na N z M telefonů online*. **Hardwarové PTT** — Nastavení → *Klávesa hardwarového PTT* promění tlačítko sluchátek a zvýšení hlasitosti v push‑to‑talk, dokud je aplikace v popředí.

## 13. Média, OSC, priorita (1.6)

- **Priorita hlášení (PA)** — když řídicí telefon (nebo herec) mluví ke všem, každý další zvuk na telefonech klesne na 30 % a plynule se vrátí. Nastavení → *Priorita PA* ji vypne.
- **Mediální podněty** — na řídicím telefonu karta Podnět → *Odeslat soubor…* vybere obrázek, video nebo zvukový soubor (do 8 MB) a po částech jej odešle na vybrané telefony; každý telefon zkontroluje velikost a kontrolní součet a poškozený soubor ignoruje. Poté použijte druhy podnětů *Obrázek na obrazovce*, *Video na obrazovce* nebo *Zvukový klip* (text nechte prázdný, aby se použil poslední soubor, nebo `code;seconds`). Dlouhý stisk zavře obrázek nebo video. Telefony, které se připojí později, soubor nemají: odešlete jej znovu.
- **OSC ven** — Nastavení → *OSC*: každý podnět se navíc odesílá jako `/cuplaj/cue <to> <kind> <text>` přes UDP do světelného nebo zvukového pultu, QLab nebo Companion.
- **OSC dovnitř** — pult může na řídicí telefon posílat `/cuplaj/<hub PIN>/go`, `/panic`, `/stop` nebo `/cue <to> <kind> <text>` (výchozí port 8473). PIN v adrese je jediná ochrana: udržujte síť představení soukromou. Přijímá se nejvýše 20 zpráv za sekundu.
- **Nezahrnuto** — iOS (pouze Android), programový přenos a více než stávající skupinové kanály.

## 14. Chytré představení (1.7)

- **Zóny** — umístěte telefon do místnosti (nebo do kapsy postavy), Nastavení → *Vzdušné spoje* → *Maják zóny* a klepejte, dokud se nezobrazí číslo zóny 1–9: každých 7 s přehraje téměř ultrazvukový kód, který většina lidí neslyší. Telefony diváků se zapnutým *Poslech: SONUS* hlásí, kterou zónu slyší; řídicí telefon zobrazí 📍 vedle jejich jména. Ticho po dobu 30 s znamená, že odešli.
- **Pravidla** — řídicí telefon, Nastavení → *Pravidla*, jedno na řádek: `zone 3 once > self | text | Welcome, {name}`, `pollwin 1 > all | color | #00ff00;3`, `meter noise 70 > all | blackout | 1;`, `pollwin 2 > all | goto | Ending B`. *self* je osoba, která pravidlo vyvolala; `goto` přeskočí scénář na krok podle jména nebo čísla, takže anketa může zvolit příběh.
- **Měřič davu** — na kartě podnětů: *Měřit hluk* nebo *pohyb* po dobu 5 s na vybraných telefonech. Každý telefon posílá jen číslo 0–100, nikdy zvuk. Uvidíte průměr, maximum a kolik telefonů odpovědělo; pravidla mohou reagovat.
- **Hlasové efekty** — vyberte telefony v seznamu řízení, *Hlasový efekt…*: robot, staré rádio, ozvěna, hluboký, vysoký, lo‑fi. Efekt se použije na daném telefonu před odesláním, takže všichni, kdo hlas uslyší, dostanou stejný hlas.
- **Titulky a jazyky** — druh podnětu *Titulek* zobrazí velké titulky; jakýkoli textový podnět může obsahovat `en=Hello|ro=Salut|fr=Bonjour` a každý telefon použije svůj jazyk (pak angličtinu, pak první v pořadí). `{name}` a `{number}` se změní na vlastní jméno a číslo přijímajícího telefonu.

## 15. Jevištní nástroje (1.8)

- **Světla a hudba** — druhy podnětů *dmx* (`0;1=255,2-4=128;2000` = vesmír 0, kanál 1 naplno, kanály 2–4 napůl, přechod 2 s) a *midi* (`note 60 127`, `cc 7 100`, `pc 5`, `mmc play`) běží na řídicím telefonu: Nastavení → *Výstup Art‑Net / DMX* odesílá Art‑Net (UDP 6454) do uzlu nebo pultu ve stejné síti Wi‑Fi; MIDI jde na první nalezené zařízení MIDI přes USB/Bluetooth.
- **Vlna** — začněte text podnětu `~150;` (po případném `@3;`) a hub jej odešle telefonům jeden po druhém v pořadí čísel, s odstupem 150 ms: vlnění sálem.
- **Hra na tichou poštu** — *Nástroje představení → Tichá pošta*: napište zprávu a čísla telefonů v pořadí; každý uvidí, co předal ten před ním, může to změnit a předá dál. Řídicí telefon dostane originál i každé zkreslení.
- **Rozdělené tajemství** — věta se rozdělí po slovech mezi telefony; kdo jako první řekne celou větu (Nastavení → *Říct tajnou větu*), vyřeší ji; řídicí telefon se dozví kdo a spouštěč pravidla `solved` může vyvolat podnět (např. otevřou se dveře).
- **Duchový pásek** — nahrajte na hubu až 60 s z mikrofonu jednoho telefonu a později je přehrajte libovolné skupině jako hlas odnikud (vyhrazený zdroj 253).
- **Sálová světla** — druh podnětu *house*: zastaví vše (jako PANIC), zavibruje, zobrazí bílou obrazovku a klidnou zprávu. **Morse** — druh podnětu *morse* vibruje text v Morseově abecedě.
- **Zpráva** — *Nástroje představení → Zpráva*: soubor Markdown s celkovými počty, hovory/zprávami/vstupy do zón/baterií pro každý telefon a úplnou časovou osou, sdílený libovolnou aplikací.
- **Limity a bezpečnost (1.8)** — vlna nikdy netrvá déle než 20 s (krok se pro velké sály zkracuje; nejvýše 4 vlny najednou); telefon ve hře na tichou poštu, který neodpoví do 90 s, se přeskočí; rozdělené tajemství vyžaduje větu o alespoň 2 slovech a 4 latinských písmenech nebo číslicích (kontrola odhadu ignoruje velikost písmen, diakritiku a interpunkci); vždy jen jedno přehrávání duchového pásku; Morse se ukončí po 45 s; Art‑Net neposílá nic do prvního podnětu *dmx* (aby jeho zapnutí nemohlo zhasnout světelný park) a udržuje až 8 vesmírů; *dmx* a *midi* fungují jen na řídicím telefonu (podněty a scénáře tam), nikoli jako akce pravidel.

## 16. Přehled podnětů (všechny druhy)

- **Předpony** — `@3.5;` spustí podnět po 3,5 s na všech telefonech najednou; `~150;` (po `@…;`) jej posílá telefonům jednomu po druhém s odstupem 150 ms; `en=Hello|ro=Salut` vybere jazyk každého telefonu; `{name}` a `{number}` se na každém telefonu nahradí.
- **`text`** — Text na obrazovce: Text zobrazený na celou obrazovku
- **`vibrate`** — Vibrace: Doba v ms (např. 800)
- **`ring`** — Vyzvánění: (text není potřeba)
- **`flash`** — Blesk: Doba v ms (např. 1500)
- **`speaker`** — Reproduktor: 1 = zapnuto, 0 = vypnuto
- **`contact`** — Přidat kontakt: Jméno;číslo (např. Mother;204455)
- **`era`** — Změnit éru: 1985, 1995, 2003, 2025, 2045 nebo 2080 (nebo seznam: 1985,2080;4000)
- **`say`** — Mluvený hlas: Text, který se má vyslovit
- **`sound`** — Zvukový efekt: bell, siren, knock, static
- **`blackout`** — Černá obrazovka: 1;text nebo 0
- **`fakecall`** — Fantomový hovor: Jméno;číslo;mluvená slova
- **`realcall`** — Skutečný telefonní hovor (otevře číselník): Číslo k vytočení, např. +40721000111
- **`panic`** — PANIC: zastavit vše: (bez textu)
- **`color`** — Barva na celou obrazovku: #RRGGBB;seconds;pulses per second (max 2)
- **`poll`** — Anketa (hlasování publika): question;option 1;option 2;… (2–6 možností)
- **`pollend`** — Ukončit anketu a zobrazit výsledek: (bez textu)
- **`image`** — Obrázek na obrazovce: kód souboru;seconds (nejdřív odešlete soubor; prázdné = poslední soubor)
- **`video`** — Video na obrazovce: kód souboru;seconds (nejdřív odešlete soubor; prázdné = poslední soubor)
- **`clip`** — Zvukový klip: kód souboru;seconds (nejdřív odešlete soubor; prázdné = poslední soubor)
- **`caption`** — Titulek (podtitul na obrazovce): text, nebo en=Hello|ro=Salut|fr=Bonjour (každý telefon zobrazí svůj jazyk; {name} = jméno telefonu)
- **`dmx`** — Světla: Art‑Net/DMX (telefon režie): universe;channel=value,range=value;fade ms — např. 0;1=255,2-4=128;2000
- **`midi`** — Výstup MIDI (telefon režie): note 60 127 [ch] · off 60 [ch] · cc 7 100 [ch] · pc 5 [ch] · mmc play|stop|record
- **`morse`** — Morseova abeceda vibracemi: text k vyklepání (písmena a číslice; ~ 60 znaků)
- **`house`** — Sálová světla (bezpečnost: zastavit + bílá obrazovka): (volitelná) zpráva zobrazená na bílé obrazovce
- **Spouštěče a akce pravidel** — Jedno pravidlo na řádek: ‹kdy› > ‹kdo› | ‹druh podnětu› | ‹text›. Kdy: `zone 3 [once]`, `pollwin 0` (vítězná možnost, od 0), `meter noise|motion 70` (průměr ≥ 70). Kdo: all, staff, spectators, actors, self (ten, kdo to vyvolal), num:/id:/grp:. Druh podnětu `goto` skočí na krok scénáře podle jména nebo čísla. Text může používat {name}. Také `solved` (rozdělené tajemství bylo uhodnuto).

## 17. Obrazovky a tlačítka (přesně jako v aplikaci)

- **Hlas** — `ANNOUNCEMENT to all the phones` · `TALK TO THE CREW ONLY`
- **Řízení** — `Number` · `Group` · `Couple 2` · `Uncouple` · `Auto pairs` · `Listen in` · `Mute` · `Forget` · `Log` · `Call` · `Era …` · `Neighbour listening: …` · `Click on lift: …` · `Messages between phones: …` · `Direct calls (P2P): …` · `Send cue` · `Measure noise (5 s)` · `Measure movement (5 s)` · `Voice effect for selected phones…` · `Send a file (image, video, audio) to the selected phones…` · `Show tools: chain, secret, tape, report`
- **Scénář** — `Add step` · `GO ▶` · `⏮ Start` · `Delete` · `Export` · `Import`
- **Nastavení (menu Aa)** — `TEXT SIZE` · `Keep the app alive (battery optimisation)` · `🔍 Find and join automatically` · `Find via Bluetooth` · `Find Wi‑Fi Direct` · `Make visible by Bluetooth (5 min)` · `Share invitation for spectators` · `Share invitation for actors` · `VoIP / SIP line…` · `Air links: light, sound, vibration` · `Zone beacon (this phone, speaker): …` · `OSC: lighting / sound desks, QLab…` · `Art‑Net / DMX output (lights)` · `Rules: zone, poll, crowd → cue` · `PA priority: other sounds duck while the control phone speaks` · `Hardware PTT key: on (headset button, volume up)` · `Say the secret phrase` · `Reset the hub's memory (numbers, couplings)` · `About CUPLAJ` · `Exit`
- Volby Nastavení a Řízení také zobrazují svůj stav (zap/vyp).

## 18. iPhone a iPad (iOS)

- Aplikace pro iOS je plnohodnotný klient a může představení také hostit (Řízení). Mluví stejným protokolem, takže telefony s Androidem a iOS lze volně míchat.
- Sestavení: otevřete `ios/` (XcodeGen: `cd ios && xcodegen generate`), v Xcode nastavte svůj podpisový tým a spusťte. Zatím neexistuje sestavení pro App Store ani TestFlight.
- Zahrnuto: hovory a společná linka, podněty, scénář, ankety, pravidla, měřič, média, hlášení do sálu, Art‑Net, MIDI, OSC, přímý zvuk P2P, brána SIP, CUPLAJ‑AIR (světlo, zvuk, vibrace) a zvuk na pozadí.
- Na iOS nemožné (žádné veřejné API): Bluetooth RFCOMM, Wi‑Fi Direct, tiché SMS a brána telefonních hovorů. Použijte hotspot iPhonu nebo sdílenou síť Wi‑Fi; podnět *skutečný hovor* otevře číselník.
- Nechte aplikaci otevřenou se zapnutou obrazovkou a řídicí telefon zapojený do nabíječky. Dosud proběhla jen sestavení pro simulátor a automatizované testy — **na skutečných iPhonech zatím nevyzkoušeno**.

---

[← README](../README.md)
