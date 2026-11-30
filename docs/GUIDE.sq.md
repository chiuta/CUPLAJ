# CUPLAJ — Udhëzuesi i përdorimit

[English](GUIDE.md) · [Română](GUIDE.ro.md) · [Français](GUIDE.fr.md) · [Italiano](GUIDE.it.md) · [Español](GUIDE.es.md) · [Português](GUIDE.pt.md) · [Deutsch](GUIDE.de.md) · [Magyar](GUIDE.hu.md) · [Українська](GUIDE.uk.md) · [Romani čhib](GUIDE.rmy.md) · [Türkçe](GUIDE.tr.md) · [Qırımtatarca](GUIDE.crh.md) · [Русский](GUIDE.ru.md) · [Српски](GUIDE.sr.md) · [Slovenčina](GUIDE.sk.md) · [Български](GUIDE.bg.md) · [Hrvatski](GUIDE.hr.md) · [Ελληνικά](GUIDE.el.md) · [ייִדיש](GUIDE.yi.md) · [Čeština](GUIDE.cs.md) · [Polski](GUIDE.pl.md) · [Հայերեն](GUIDE.hy.md) · [Русиньскый язык](GUIDE.rue.md) · **Shqip** · [Македонски](GUIDE.mk.md) · [Esperanto](GUIDE.eo.md) · [Latina](GUIDE.la.md)

_Versioni: 1.10.0 · Përditësimi i fundit: 2026-11-26_

## 1. Para shfaqjes

- Përdorni një rrjet Wi‑Fi për të gjithë telefonat, ose hotspot-in e telefonit të kontrollit. Çaktivizoni *client isolation* në router-at.
- Instaloni APK-në, jepni lejet për mikrofonin dhe njoftimet, dhe në menunë **Aa** të aplikacionit zgjidhni *Keep the app alive* që sistemi të mos e vërë në gjumë.
- Ngarkoni të gjithë telefonat; kontrolli tregon nivelet e baterisë dhe paralajmëron nën 20 %.

## 2. Rolet dhe numrat

- **Kontrolli** — qendra; sheh gjithçka, dërgon sinjale (cue), çiftëzon telefonat. Numri 100.
- **Aktori** — ka nevojë për PIN; mund t'i transmetojë ekipit dhe të thërrasë këdo. Numrat 201 e lart.
- **Spektatori** — merr thirrje, mesazhe dhe sinjale; mund t'i flasë vetëm ekipit. Numra gjashtëshifrorë.
- Kontrolli mund të ndryshojë çdo numër dhe të caktojë grupe (për shembull *balcony*, *cellar*).

## 3. Përdorimi i telefonit

- **1985** — ngrini receptorin (butoni), prisni zhurmën, rrotulloni diskun; një numër thirret vetë pas një pauze të shkurtër.
- **1995** — ngrini, pastaj përdorni tastierën; bllokunota liston numrat që ka shtuar kontrolli.
- **2003** — shkruani numrin dhe shtypni *Call*; mesazhet kufizohen në 160 karaktere.
- Një telefon që bie mund të përgjigjet nga njoftimi, edhe në ekranin e kyçur.

## 4. Linja e përbashkët në praktikë

- Zgjidhni dy pajisje në skedën Control dhe shtypni *Couple 2*, ose shtypni *Auto pairs* për të çiftëzuar të gjithë telefonat e lirë.
- Përdorni *Listen in* te kontrolli për të monitoruar një linjë pa u dëgjuar.
- Opsionet ju lejojnë të çaktivizoni dëgjimin e fqinjit, klikimin, ose mesazhet mes telefonave.

## 5. Sinjalet (cue)

- Zgjidhni një objektiv (të gjithë, spektatorët, aktorët, pajisjet e zgjedhura, një grup, një numër), një lloj dhe një tekst, pastaj *Send cue*.
- Shembuj: `Mother;204455` shton një kontakt; `1;It is nearly midnight` e bën ekranin të zi me një tekst të zbehtë; `Dr. Voss;204455;Come to the cellar` bën një thirrje fantazmë që flet kur përgjigjet.

## 6. Skenari

- Ndërtoni shfaqjen si hapa me objektiv, lloj, tekst dhe vonesë. **GO** dërgon hapin tjetër; **PLAY** i ekzekuton automatikisht të tjerët nga hapi i zgjedhur.
- Eksportoni skenarin si JSON dhe importojeni në një telefon tjetër kontrolli.

## 7. Zgjidhja e problemeve

- *No hubs found* — kontrolloni që jeni në të njëjtin rrjet, çaktivizoni client isolation, ose shkruani adresën e hub-it.
- *Wrong PIN / room code* — kontrolli i shfaq të dyja në ekranin e tij fillestar.
- *Port busy* — mbyllni çdo aplikacion tjetër që përdor portën 8470.
- *Silent calls* — kontrolloni lejen e mikrofonit dhe çelësin e altoparlantit në skedën Voice.

## 8. Interneti, VoIP dhe rrjeti celular (1.1)

- **Çelësi i rrjetit** — në ekranin fillestar aktivizoni *Encrypted link*; kontrolli shfaq një çelës (xxxx‑xxxx‑xxxx‑xxxx). Shkruajeni në fushën *Network key* në çdo telefon tjetër. Pa çelësin e saktë hub-i e refuzon lidhjen. Përdoreni sa herë që trafiku del jashtë rrjetit tuaj lokal.
- **Nga interneti** — përcillni TCP 8470 dhe UDP 8472 në router drejt telefonit të kontrollit dhe jepni adresën publike (`host` ose `host:port`) në fushën *Hub address*. Në të dhëna mobile nuk nevojitet asgjë tjetër.
- **P2P** — në skedën Control opsioni *Direct calls* qarkullon mes çaktivizuar / vetëm rrjeti lokal / kudo. *Anywhere* i lejon dy telefonat të mësojnë IP-në publike të njëri-tjetrit; kontrolli nuk mund të monitorojë, heshtë ose ndërhyjë në një thirrje ndërsa ajo është e drejtpërdrejtë (kalon automatikisht te rele kur i duhet).
- **Linja SIP** — Settings → *VoIP / SIP line…*: serveri, përdoruesi, fjalëkalimi, domeni opsional dhe numri i brendshëm për thirrjet hyrëse (parazgjedhje 100). Rinisni hub-in për ta zbatuar. Stafi formon `0` + numrin e jashtëm; spektatorët nuk mund të bëjnë thirrje jashtë. Çdo thirrje kufizohet në 15 minuta. SIP dhe RTP nuk janë të enkriptuara.
- **SMS** — Settings → *SMS gateway* (kërkon një SIM dhe lejet e SMS). Stafi zgjedh *SMS to a real phone number* në skedën Messages; SMS-të hyrëse u shfaqen stafit si mesazhe nga *SMS*. Kufiri: 20 në minutë. Zbatohen tarifat e operatorit.
- **Thirrje reale** — sinjali *real phone call* hap formuesin e numrave të telefonit me numrin. Android nuk lejon një aplikacion të drejtojë një thirrje celulare në linjën e përbashkët, prandaj audioja e thirrjeve GSM nuk mund të lidhet; përdorni linjën SIP për këtë.

## 9. Lidhja pa router (1.2)

- **I njëjti hub, çdo lidhje** — thirrjet, linja e përbashkët, sinjalet, enkriptimi dhe PIN funksionojnë njësoj mbi çdo lidhje; ndryshon vetëm mënyra se si telefoni arrin te hub-i.
- **Hotspot, USB tethering, Ethernet** — çdo lidhje që u jep telefonave një rrjet IP funksionon pa konfigurim; përdorni adresën ose lëreni hub-in të gjendet.
- **Bluetooth** — në telefonin e kontrollit nisni hub-in me *Bluetooth link: ON* dhe shtypni *Make visible by Bluetooth*. Në telefonat e tjerë shtypni *Find via Bluetooth* dhe zgjidhni telefonin e kontrollit (🔵). Rrezja është e shkurtër dhe rreth 7 telefona hyjnë në një hub; zëri kompresohet automatikisht. Çiftëzimi nuk kërkohet; qasja mbrohet prapë nga PIN, kodi i dhomës dhe çelësi i rrjetit.
- **Wi‑Fi Direct** — në telefonin e kontrollit nisni hub-in me *Wi‑Fi Direct group: ON*. Në telefonat e tjerë shtypni *Find Wi‑Fi Direct* dhe zgjidhni telefonin e kontrollit (📡); telefoni i kontrollit mund t'ju kërkojë të pranoni çdo telefon. Pas bashkimit, hub-i shfaqet në listë. Telefonat zakonisht nuk mund të qëndrojnë në Wi‑Fi-n e tyre normal ndërsa janë në një grup Wi‑Fi Direct, dhe disa modele nuk mbështesin që telefoni i kontrollit të jetë të dyja.
- **mDNS** — hub-i njoftohet edhe me mDNS/DNS‑SD (🌐), që e gjen në rrjete që bllokojnë transmetimin e zakonshëm.
- **Nuk përfshihen** — Wi‑Fi Aware (pak telefona e mbështesin) dhe Nearby Connections i Google (kërkon Google Play Services, që ky aplikacion trade‑free i shmang). Bluetooth Low Energy është shumë i ngadaltë për zë.

## 10. Plug and play (1.3)

- **Telefoni i kontrollit** — zgjidhni *Control*, pastaj *Start the hub*. Me *Plug & play* aktiv (parazgjedhje) CUPLAJ hap Wi‑Fi / hotspot, mDNS, Bluetooth dhe Wi‑Fi Aware, dhe krijon një grup Wi‑Fi Direct kur nuk ka rrjet Wi‑Fi. Pranoni kërkesën e vetme për leje. Settings tregon lidhjet aktive.
- **Telefonat e tjerë, mënyra më e lehtë** — Settings → *Share invitation for spectators* (ose *actors*) në telefonin e kontrollit; dërgoni lidhjen me çdo aplikacion. Kushdo që e prek me CUPLAJ të instaluar konfigurohet (adresa, çelësi, PIN, dhoma) dhe lidhet.
- **Telefonat e tjerë, pa lidhje** — zgjidhni një rol dhe prekni *Find and join automatically*. CUPLAJ kërkon në çdo lidhje njëkohësisht (Wi‑Fi, mDNS, Bluetooth, Wi‑Fi Direct, Wi‑Fi Aware) dhe lidhet me hub-in më të mirë që gjen: së pari rrjeti lokal, së fundi Bluetooth.
- **Wi‑Fi Aware** — telefonat që e mbështesin gjejnë njëri-tjetrin pa router dhe pa konfigurim. Shumë telefona nuk e mbështesin; asgjë nuk prishet nëse i yti nuk e mbështet.
- **Siguria** — një ftesë mund të krijojë vetëm një spektator ose një aktor, kurrë një telefon kontrolli. Lidhjet përmbajnë çelësin dhe PIN, prandaj dërgojini vetëm njerëzve që ftoni.

## 11. Hardened + AIR (1.4)

- **Hub më i sigurt** — PIN i rastësishëm 6‑shifror, çelës i ri për çdo lidhje, kufij për lidhjet e paautentikuara dhe madhësinë e mesazhit, bllokim pas PIN-eve të gabuara të përsëritura, dhe një konfirmim përpara se të zbatohet çdo lidhje ftese.
- **LUMEN (drita)** — telefoni i kontrollit pulson elektrikun e tij; një telefon tjetër vëzhgon me kamerën e pasme. Zbehni dhomën, 1–3 m, drejtojeni elektrikun nga kamera. I ngadaltë (disa sekonda) por funksionon përmes çdo muri zhurmash.
- **SONUS (tingulli)** — altoparlanti luan një kod toni, pothuajse ultrazanor (i padëgjueshëm për shumicën e të rriturve) ose i dëgjueshëm; telefoni tjetër dëgjon me mikrofon. Mbart sinjale dhe një ftesë hub-i (adresa dhe PIN).
- **TACTUS (dridhja)** — motori i dridhjes dërgon pulse të shkurtra dhe të gjata; një telefon tjetër i vendosur në të njëjtën sipërfaqe i ndien me akselerometrin. Funksionon në heshtje dhe errësirë, mbart sinjale të shkurtra.
- **Përdorimi** — Settings → *Air links*: aktivizoni dëgjuesit që dëshironi (kamera / mikrofoni / akselerometri; telefoni kërkon leje), pastaj në telefonin e kontrollit shtypni një buton dërgimi. Paketat mbartin një etiketë të shkurtër autentikimi nga çelësi i rrjetit dhe nuk mund të riluhen.

## 12. Kontrolli i shfaqjes (1.5)

- **Çast i përbashkët** — filloni tekstin e sinjalit me `@3.5;` për ta nisur 3.5 s nga tani në çdo telefon njëkohësisht. Telefonat sinkronizojnë orën me hub-in kur lidhen dhe çdo minutë; një sinjal më shumë se 10 s me vonesë hidhet poshtë në vend që të niset i vjetruar.
- **PANIC** — lloji i sinjalit *PANIC: stop everything* heshtë zilen, dridhjen, të folurit, efektet zanore, ekranet e zinj dhe me ngjyra, thirrjet e rreme dhe sinjalet e kohëzuara në pritje. Funksionon edhe përmes AIR.
- **Ngjyra** — `#RRGGBB;seconds;pulses per second` mbush ekranin. Pulset kufizohen në 2 në sekondë për anëtarët e audiencës fotosensibël; një shtypje e gjatë mbi ekran e mbyll.
- **Sondazhi** — `question;option 1;option 2;…` pyet spektatorët dhe aktorët; çdo telefon ka një votë (e ndryshueshme). *End poll* e shfaq rezultatin te telefoni i kontrollit. Sondazhet mund të jenë hapa në skenar.
- **Dorëzimi** — pas çdo sinjali telefoni i kontrollit shfaq *sent to N of M phones online*. **PTT hardware** — Settings → *Hardware PTT key* e kthen butonin e kufjeve dhe volumin‑lart në push‑to‑talk ndërsa aplikacioni është përpara.

## 13. Media, OSC, prioriteti (1.6)

- **Prioriteti PA** — ndërsa telefoni i kontrollit (ose një aktor) u flet të gjithëve, çdo tingull tjetër në telefona bie në 30 % dhe kthehet butësisht. Settings → *PA priority* e çaktivizon.
- **Sinjale media** — në telefonin e kontrollit, skeda Cue → *Send a file…* zgjedh një skedar imazhi, videoje ose audioje (deri në 8 MB) dhe e dërgon në copa te telefonat e zgjedhur; çdo telefon kontrollon madhësinë dhe checksum-in dhe injoron një skedar të dëmtuar. Pastaj përdorni llojet e sinjaleve *Image on screen*, *Video on screen* ose *Audio clip* (lëreni tekstin bosh për të përdorur skedarin e fundit, ose `code;seconds`). Shtypja e gjatë mbyll një imazh ose video. Telefonat që bashkohen më vonë nuk e kanë skedarin: dërgojeni përsëri.
- **OSC dalës** — Settings → *OSC*: çdo sinjal dërgohet edhe si `/cuplaj/cue <to> <kind> <text>` përmes UDP te një tavolinë drite ose zëri, QLab ose Companion.
- **OSC hyrës** — tavolina mund të dërgojë `/cuplaj/<hub PIN>/go`, `/panic`, `/stop` ose `/cue <to> <kind> <text>` te telefoni i kontrollit (porta e parazgjedhur 8473). PIN në adresë është e vetmja mbrojtje: mbajeni rrjetin e shfaqjes privat. Pranohen më së shumti 20 mesazhe në sekondë.
- **Nuk përfshihen** — iOS (vetëm Android), një transmetim programi, dhe më shumë se kanalet ekzistuese të grupeve.

## 14. Shfaqja inteligjente (1.7)

- **Zonat** — vendosni një telefon në një dhomë (ose mbajeni në xhepin e një personazhi), Settings → *Air links* → *Zone beacon* dhe prekni derisa të shfaqë numrin e zonës 1–9: luan çdo 7 s një kod pothuajse ultrazanor, i padëgjueshëm për shumicën. Telefonat e audiencës me *Listen: SONUS* aktiv raportojnë cilën zonë dëgjojnë; telefoni i kontrollit shfaq 📍 pranë emrit të tyre. Heshtja 30 s do të thotë se kanë ikur.
- **Rregullat** — telefoni i kontrollit, Settings → *Rules*, një për rresht: `zone 3 once > self | text | Welcome, {name}`, `pollwin 1 > all | color | #00ff00;3`, `meter noise 70 > all | blackout | 1;`, `pollwin 2 > all | goto | Ending B`. *self* është personi që e ka nisur rregullin; `goto` e hedh skenarin te një hap sipas emrit ose numrit, kështu një sondazh mund të zgjedhë historinë.
- **Matësi i turmës** — në skedën cue: *Measure noise* ose *movement* për 5 s në telefonat e zgjedhur. Çdo telefon dërgon vetëm një numër 0–100, kurrë zë. Shihni mesataren, kulmin dhe sa u përgjigjën, dhe rregullat mund të reagojnë.
- **Efekte zëri** — zgjidhni telefona në listën e kontrollit, *Voice effect…*: robot, radio e vjetër, jehonë, i thellë, i lartë, lo‑fi. Efekti zbatohet në atë telefon përpara dërgimit, kështu që të gjithë që e dëgjojnë marrin të njëjtin zë.
- **Titra dhe gjuhë** — lloji i sinjalit *Caption* shfaq nëntituj të mëdhenj; çdo sinjal teksti mund të mbajë `en=Hello|ro=Salut|fr=Bonjour` dhe çdo telefon përdor gjuhën e vet (pastaj anglishten, pastaj të parën). `{name}` dhe `{number}` bëhen emri dhe numri i vetë telefonit marrës.

## 15. Mjetet e skenës (1.8)

- **Drita dhe muzika** — llojet e sinjaleve *dmx* (`0;1=255,2-4=128;2000` = universi 0, kanali 1 në maksimum, kanalet 2–4 në gjysmë, zbehje 2 s) dhe *midi* (`note 60 127`, `cc 7 100`, `pc 5`, `mmc play`) ekzekutohen në telefonin e kontrollit: Settings → *Art‑Net / DMX output* dërgon Art‑Net (UDP 6454) te një nyje ose tavolinë në të njëjtin Wi‑Fi; MIDI shkon te pajisja e parë MIDI USB/Bluetooth e gjetur.
- **Vala** — filloni tekstin e sinjalit me `~150;` (pas çdo `@3;`) dhe hub-i e dërgon te telefonat një nga një sipas radhës së numrave, me 150 ms mes tyre: një valëzim nëpër dhomë.
- **Loja e pëshpëritjes** — *Show tools → Whispering game*: shkruani një mesazh dhe numrat e telefonave me radhë; çdo person sheh çfarë ka kaluar ai para tij, mund ta ndryshojë dhe ta kalojë më tej. Telefoni i kontrollit merr origjinalin dhe çdo shtrembërim.
- **Sekreti i ndarë** — një frazë ndahet fjalë për fjalë mes telefonave; kush e thotë i pari frazën e plotë (Settings → *Say the secret phrase*) e zgjidh; telefoni i kontrollit njoftohet kush, dhe shkaktari i rregullit `solved` mund të nisë një sinjal (p.sh. hapet një derë).
- **Shirit fantazmë** — regjistroni deri në 60 s nga mikrofoni i një telefoni në hub dhe luajeni më vonë te çdo grup, si një zë nga askund (burimi i rezervuar 253).
- **Dritat e sallës** — lloji i sinjalit *house*: ndalon gjithçka (si PANIC), dridhet, shfaq një ekran të bardhë dhe një mesazh të qetë. **Morse** — lloji i sinjalit *morse* e dridh një tekst në kodin Morse.
- **Raporti** — *Show tools → Report*: një skedar Markdown me totalet, thirrjet/mesazhet/hyrjet në zona/baterinë për telefon dhe afatgjatësinë e plotë, i ndarë me çdo aplikacion.
- **Kufijtë dhe siguria (1.8)** — një valë nuk zgjat kurrë më shumë se 20 s (hapi zvogëlohet për dhoma të mëdha; më së shumti 4 vala njëkohësisht); një telefon i lojës së pëshpëritjes që nuk përgjigjet brenda 90 s anashkalohet; një sekret i ndarë kërkon një frazë me të paktën 2 fjalë dhe 4 shkronja latine ose shifra (kontrolli i hamendësimit injoron shkronjat e mëdha, theksat dhe pikësimin); një riprodhim shiriti fantazmë njëherësh; Morse pritet në 45 s; Art‑Net nuk dërgon asgjë deri te sinjali i parë *dmx* (që të mos errësojë një pajisje thjesht duke u aktivizuar) dhe mban deri në 8 universe; *dmx* dhe *midi* funksionojnë vetëm në telefonin e kontrollit (sinjale dhe skenarë atje), jo si veprime rregulli.

## 16. Referenca e sinjaleve (të gjitha llojet)

- **Parashtesat** — `@3.5;` e nis sinjalin pas 3.5 s në çdo telefon njëkohësisht; `~150;` (pas `@…;`) e dërgon te telefonat një nga një, 150 ms mes tyre; `en=Hello|ro=Salut` zgjedh gjuhën e çdo telefoni; `{name}` dhe `{number}` zëvendësohen në çdo telefon.
- **`text`** — Teksti në ekran: tekst i shfaqur në ekran të plotë
- **`vibrate`** — Dridhja: kohëzgjatja në ms (p.sh. 800)
- **`ring`** — Zilja: (nuk nevojitet tekst)
- **`flash`** — Blici: kohëzgjatja në ms (p.sh. 1500)
- **`speaker`** — Altoparlanti: 1 = aktiv, 0 = joaktiv
- **`contact`** — Shto kontakt: Emri;numri (p.sh. Mother;204455)
- **`era`** — Ndrysho epokën: 1985, 1995, 2003, 2025, 2045 ose 2080 (ose një listë: 1985,2080;4000)
- **`say`** — Zë i folur: teksti që do të thuhet
- **`sound`** — Efekt zanor: bell, siren, knock, static
- **`blackout`** — Ekran i zi: 1;tekst ose 0
- **`fakecall`** — Thirrje fantazmë: Emri;numri;fjalët e thëna
- **`realcall`** — Thirrje reale telefoni (hap formuesin e numrave): numri që do të thirret, p.sh. +40721000111
- **`panic`** — PANIC: ndalo gjithçka: (pa tekst)
- **`color`** — Ngjyrë në ekran të plotë: #RRGGBB;sekonda;pulse në sekondë (maks 2)
- **`poll`** — Sondazh (votë e audiencës): pyetja;opsioni 1;opsioni 2;… (2–6 opsione)
- **`pollend`** — Mbyll sondazhin dhe shfaq rezultatin: (pa tekst)
- **`image`** — Imazh në ekran: kodi i skedarit;sekonda (dërgoni fillimisht skedarin; bosh = skedari i fundit)
- **`video`** — Video në ekran: kodi i skedarit;sekonda (dërgoni fillimisht skedarin; bosh = skedari i fundit)
- **`clip`** — Klip audio: kodi i skedarit;sekonda (dërgoni fillimisht skedarin; bosh = skedari i fundit)
- **`caption`** — Titra (nëntitull në ekran): tekst, ose en=Hello|ro=Salut|fr=Bonjour (çdo telefon shfaq gjuhën e vet; {name} = emri i telefonit)
- **`dmx`** — Drita: Art‑Net/DMX (telefoni Regie): universi;kanali=vlera,diapazoni=vlera;zbehja ms — p.sh. 0;1=255,2-4=128;2000
- **`midi`** — Dalje MIDI (telefoni Regie): note 60 127 [ch] · off 60 [ch] · cc 7 100 [ch] · pc 5 [ch] · mmc play|stop|record
- **`morse`** — Kod Morse me dridhje: teksti që do të trokitet (shkronja dhe shifra; ~ 60 karaktere)
- **`house`** — Dritat e sallës (siguria: ndalim + ekran i bardhë): (opsional) mesazhi i shfaqur në ekranin e bardhë
- **Shkaktarët dhe veprimet e rregullave** — Një rregull për rresht: ‹kur› > ‹kush› | ‹lloji i sinjalit› | ‹teksti›. Kur: `zone 3 [once]`, `pollwin 0` (opsioni fitues, nga 0), `meter noise|motion 70` (mesatarja ≥ 70). Kush: all, staff, spectators, actors, self (ai që e nisi), num:/id:/grp:. Lloji i sinjalit `goto` kalon te një hap i skenarit sipas emrit ose numrit. Teksti mund të përdorë {name}. Gjithashtu `solved` (një sekret i ndarë u hamendësua).

## 17. Ekranet dhe butonat (saktësisht si në aplikacion)

- **Voice** — `ANNOUNCEMENT to all the phones` · `TALK TO THE CREW ONLY`
- **Control** — `Number` · `Group` · `Couple 2` · `Uncouple` · `Auto pairs` · `Listen in` · `Mute` · `Forget` · `Log` · `Call` · `Era …` · `Neighbour listening: …` · `Click on lift: …` · `Messages between phones: …` · `Direct calls (P2P): …` · `Send cue` · `Measure noise (5 s)` · `Measure movement (5 s)` · `Voice effect for selected phones…` · `Send a file (image, video, audio) to the selected phones…` · `Show tools: chain, secret, tape, report`
- **Script** — `Add step` · `GO ▶` · `⏮ Start` · `Delete` · `Export` · `Import`
- **Settings (menuja Aa)** — `TEXT SIZE` · `Keep the app alive (battery optimisation)` · `🔍 Find and join automatically` · `Find via Bluetooth` · `Find Wi‑Fi Direct` · `Make visible by Bluetooth (5 min)` · `Share invitation for spectators` · `Share invitation for actors` · `VoIP / SIP line…` · `Air links: light, sound, vibration` · `Zone beacon (this phone, speaker): …` · `OSC: lighting / sound desks, QLab…` · `Art‑Net / DMX output (lights)` · `Rules: zone, poll, crowd → cue` · `PA priority: other sounds duck while the control phone speaks` · `Hardware PTT key: on (headset button, volume up)` · `Say the secret phrase` · `Reset the hub's memory (numbers, couplings)` · `About CUPLAJ` · `Exit`
- Opsionet e Settings dhe Control shfaqin edhe gjendjen e tyre (aktiv/joaktiv).

## 18. iPhone dhe iPad (iOS)

- Aplikacioni iOS është klient i plotë dhe mund ta drejtojë edhe shfaqjen (Control). Flet të njëjtin protokoll, kështu telefonat Android dhe iOS përzihen lirisht.
- Ndërtimi: hapni `ios/` (XcodeGen: `cd ios && xcodegen generate`), caktoni ekipin tuaj të nënshkrimit në Xcode dhe ekzekutoni. Ende nuk ka ndërtim në App Store ose TestFlight.
- Të përfshira: thirrjet dhe linja e përbashkët, sinjalet, skenari, sondazhet, rregullat, matësi, media, sistemi i njoftimit publik, Art‑Net, MIDI, OSC, audio P2P e drejtpërdrejtë, gateway SIP, CUPLAJ‑AIR (dritë, tingull, dridhje) dhe audio në sfond.
- Nuk është e mundur në iOS (pa API publike): Bluetooth RFCOMM, Wi‑Fi Direct, SMS i heshtur dhe gateway i thirrjeve telefonike. Përdorni hotspot-in e iPhone ose një Wi‑Fi të përbashkët; sinjali *real call* hap formuesin e numrave.
- Mbajeni aplikacionin të hapur me ekranin aktiv dhe telefonin e kontrollit të lidhur me ngarkues. Deri tani janë ekzekutuar vetëm ndërtime simulatori dhe teste të automatizuara — **ende të pasuar në iPhone realë**.

---

[← README](../README.md)
