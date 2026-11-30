# CUPLAJ — Uzogvidilo

[English](GUIDE.md) · [Română](GUIDE.ro.md) · [Français](GUIDE.fr.md) · [Italiano](GUIDE.it.md) · [Español](GUIDE.es.md) · [Português](GUIDE.pt.md) · [Deutsch](GUIDE.de.md) · [Magyar](GUIDE.hu.md) · [Українська](GUIDE.uk.md) · [Romani čhib](GUIDE.rmy.md) · [Türkçe](GUIDE.tr.md) · [Qırımtatarca](GUIDE.crh.md) · [Русский](GUIDE.ru.md) · [Српски](GUIDE.sr.md) · [Slovenčina](GUIDE.sk.md) · [Български](GUIDE.bg.md) · [Hrvatski](GUIDE.hr.md) · [Ελληνικά](GUIDE.el.md) · [ייִדיש](GUIDE.yi.md) · [Čeština](GUIDE.cs.md) · [Polski](GUIDE.pl.md) · [Հայերեն](GUIDE.hy.md) · [Русиньскый язык](GUIDE.rue.md) · [Shqip](GUIDE.sq.md) · [Македонски](GUIDE.mk.md) · **Esperanto** · [Latina](GUIDE.la.md)

_Versio: 1.10.0 · Lasta ĝisdatigo: 2026-11-26_

## 1. Antaŭ la spektaklo

- Uzu unu Wi‑Fi-reton por ĉiuj telefonoj, aŭ la retpunkton (hotspot) de la regila telefono. Malŝaltu *client isolation* en enkursigiloj.
- Instalu la APK, donu permesojn pri mikrofono kaj sciigoj, kaj en la menuo **Aa** de la apo elektu *Keep the app alive*, por ke la sistemo ne endormigu ĝin.
- Ŝargu ĉiujn telefonojn; la regilo montras bateriajn nivelojn kaj avertas sub 20 %.

## 2. Roloj kaj nombroj

- **Regilo (Control)** — la nabo; vidas ĉion, sendas signalojn (cues), kunligas telefonojn. Nombro 100.
- **Aktoro (Actor)** — bezonas la PIN; povas dissendi al la teamo kaj voki iun ajn. Nombroj 201 kaj pli.
- **Spektanto (Spectator)** — ricevas vokojn, mesaĝojn kaj signalojn; povas paroli nur al la teamo. Sescifera nombroj.
- La regilo povas ŝanĝi ajnan nombron kaj asigni grupojn (ekzemple *balcony*, *cellar*).

## 3. Uzado de la telefono

- **1985** — levu la aŭskultilon (butono), atendu la tonon, turnu la ciferdiskon; nombro mem vokiĝas post mallonga paŭzo.
- **1995** — levu, poste uzu la klavaron; la notlibro listigas nombrojn aldonitajn de la regilo.
- **2003** — tajpu la nombron kaj premu *Call*; mesaĝoj limiĝas al 160 signoj.
- Sonoranta telefono povas esti respondita el la sciigo, eĉ sur la ŝlosita ekrano.

## 4. Komuna linio en praktiko

- Elektu du aparatojn en la langeto Control kaj premu *Couple 2*, aŭ premu *Auto pairs* por paroj de ĉiuj liberaj telefonoj.
- Uzu *Listen in* sur la regilo por kontroli linion sen esti aŭdata.
- Opcioj ebligas malŝalti najbaran aŭskultadon, la klakon, aŭ mesaĝojn inter telefonoj.

## 5. Signaloj (cues)

- Elektu celon (ĉiuj, spektantoj, aktoroj, elektitaj aparatoj, grupo, unu nombro), specon kaj tekston, poste *Send cue*.
- Ekzemploj: `Mother;204455` aldonas kontakton; `1;It is nearly midnight` nigrigas la ekranon kun malforta teksto; `Dr. Voss;204455;Come to the cellar` kreas fantoman vokon, kiu parolas kiam respondita.

## 6. Scenaro

- Konstruu la spektaklon kiel paŝojn kun celo, speco, teksto kaj prokrasto. **GO** sendas la sekvan paŝon; **PLAY** aŭtomate rulas la reston ekde la elektita paŝo.
- Eksportu la scenaron kiel JSON kaj importu ĝin sur alia regila telefono.

## 7. Problemsolvado

- *No hubs found* — kontrolu la saman reton, malŝaltu client isolation, aŭ tajpu la adreson de la nabo.
- *Wrong PIN / room code* — la regilo montras ambaŭ sur sia komenca ekrano.
- *Port busy* — fermu ajnan alian apon uzantan la pordon 8470.
- *Silent calls* — kontrolu la permeson pri mikrofono kaj la laŭtparolilan ŝaltilon en la langeto Voice.

## 8. Interreto, VoIP kaj poŝtelefona reto (1.1)

- **Reta ŝlosilo** — sur la komenca ekrano ŝaltu *Encrypted link*; la regilo montras ŝlosilon (xxxx‑xxxx‑xxxx‑xxxx). Tajpu ĝin en la kampo *Network key* sur ĉiu alia telefono. Sen la ĝusta ŝlosilo la nabo rifuzas la konekton. Uzu ĝin ĉiam, kiam trafiko eliras el via loka reto.
- **El interreto** — plusendu TCP 8470 kaj UDP 8472 en la enkursigilo al la regila telefono kaj donu la publikan adreson (`host` aŭ `host:port`) en la kampo *Hub address*. Ĉe poŝtelefona datumreto nenio alia necesas.
- **P2P** — en la langeto Control la opcio *Direct calls* ciklas inter malŝaltita / nur loka reto / ie ajn. *Anywhere* ebligas al du telefonoj lerni la publikan IP de unu la alia; la regilo ne povas kontroli, silentigi aŭ enŝovi sin en vokon dum ĝi estas rekta (ĝi aŭtomate revenas al la relajso, kiam necesas).
- **SIP-linio** — Settings → *VoIP / SIP line…*: servilo, uzanto, pasvorto, laŭvola domajno kaj la interna nombro por envenantaj vokoj (defaŭlte 100). Restartigu la nabon por apliki. Teamanoj voku `0` + ekstera nombro; spektantoj ne povas fari eksterajn vokojn. Ĉiu voko limiĝas al 15 minutoj. SIP kaj RTP ne estas ĉifritaj.
- **SMS** — Settings → *SMS gateway* (bezonas SIM-karton kaj la SMS-permesojn). Teamanoj elektas *SMS to a real phone number* en la langeto Messages; envenantaj SMS aperas al teamanoj kiel mesaĝoj de *SMS*. Limo: 20 minute. Aplikiĝas operatoraj kostoj.
- **Reala voko** — la signalo *real phone call* malfermas la numerumilon de la telefono kun la nombro. Android ne permesas al apo direkti ĉelan vokon en la komunan linion, do GSM-voka sono ne povas esti pontita; uzu la SIP-linion por tio.

## 9. Konekto sen enkursigilo (1.2)

- **Sama nabo, ajna ligo** — vokoj, komuna linio, signaloj, ĉifrado kaj PIN funkcias same tra ĉiu ligo; ŝanĝiĝas nur la maniero, kiel la telefono atingas la nabon.
- **Hotspot, USB-tethering, Ethernet** — ajna ligo, kiu donas al la telefonoj IP-reton, funkcias sen agordo; uzu la adreson aŭ lasu la nabon troviĝi.
- **Bluetooth** — sur la regila telefono startu la nabon kun *Bluetooth link: ON* kaj premu *Make visible by Bluetooth*. Sur aliaj telefonoj premu *Find via Bluetooth* kaj elektu la regilan telefonon (🔵). La atingo estas mallonga kaj ĉirkaŭ 7 telefonoj taŭgas por unu nabo; voĉo estas aŭtomate kunpremata. Parigo ne necesas; aliro restas protektata de la PIN, ĉambra kodo kaj reta ŝlosilo.
- **Wi‑Fi Direct** — sur la regila telefono startu la nabon kun *Wi‑Fi Direct group: ON*. Sur aliaj telefonoj premu *Find Wi‑Fi Direct* kaj elektu la regilan telefonon (📡); la regila telefono povas peti, ke vi akceptu ĉiun telefonon. Post aliĝo la nabo aperas en la listo. Telefonoj kutime ne povas resti en sia ordinara Wi‑Fi dum ili estas en Wi‑Fi Direct-grupo, kaj kelkaj modeloj ne subtenas, ke la regila telefono estu ambaŭ.
- **mDNS** — la nabo anoncas sin ankaŭ per mDNS/DNS‑SD (🌐), kio trovas ĝin en retoj, kiuj blokas la kutiman dissendon.
- **Ne inkluzivitaj** — Wi‑Fi Aware (malmultaj telefonoj subtenas ĝin) kaj Nearby Connections de Google (bezonas Google Play Services, kiujn ĉi tiu senkomerca apo evitas). Bluetooth Low Energy estas tro malrapida por voĉo.

## 10. Konekti kaj ludi (1.3)

- **Regila telefono** — elektu *Control*, poste *Start the hub*. Kun *Plug & play* ŝaltita (defaŭlte) CUPLAJ malfermas Wi‑Fi / hotspot, mDNS, Bluetooth kaj Wi‑Fi Aware, kaj kreas Wi‑Fi Direct-grupon kiam ne ekzistas Wi‑Fi-reto. Akceptu la unusolan peton pri permeso. Settings montras la aktivajn ligojn.
- **Aliaj telefonoj, plej facile** — Settings → *Share invitation for spectators* (aŭ *actors*) sur la regila telefono; sendu la ligilon per ajna apo. Kiu ajn tuŝas ĝin kun instalita CUPLAJ estas agordita (adreso, ŝlosilo, PIN, ĉambro) kaj konektita.
- **Aliaj telefonoj, sen ligilo** — elektu rolon kaj tuŝu *Find and join automatically*. CUPLAJ serĉas tra ĉiu ligo samtempe (Wi‑Fi, mDNS, Bluetooth, Wi‑Fi Direct, Wi‑Fi Aware) kaj konektas al la plej bona nabo, kiun ĝi trovas: loka reto unue, Bluetooth laste.
- **Wi‑Fi Aware** — telefonoj, kiuj subtenas ĝin, trovas unu la alian sen enkursigilo kaj sen agordo. Multaj telefonoj ne subtenas ĝin; nenio paneas, se la via ne.
- **Sekureco** — invito povas fari nur spektanton aŭ aktoron, neniam regilan telefonon. Ligiloj enhavas la ŝlosilon kaj PIN, do sendu ilin nur al invititaj homoj.

## 11. Plifortigita + AIR (1.4)

- **Pli sekura nabo** — 6-cifera hazarda PIN, nova ŝlosilo por ĉiu konekto, limoj por naŭtentigitaj konektoj kaj mesaĝgrandeco, blokiĝo post ripetitaj malĝustaj PIN-oj, kaj konfirmo antaŭ ol ajna invita ligilo estas aplikata.
- **LUMEN (lumo)** — la regila telefono palpebrumigas sian poŝlampon; alia telefono observas per sia malantaŭa kamerao. Malheligu la ĉambron, 1–3 m, direktu la lampon al la kamerao. Malrapida (kelkaj sekundoj) sed funkcias tra ajna muro de bruo.
- **SONUS (sono)** — la laŭtparolilo ludas tonkodon, preskaŭ‑ultrasonan (neaŭdeblan por plej plenkreskuloj) aŭ aŭdeblan; la alia telefono aŭskultas per sia mikrofono. Portas signalojn kaj nabinviton (adreso kaj PIN).
- **TACTUS (vibro)** — la vibra motoro sendas mallongajn kaj longajn pulsojn; alia telefono ripozanta sur la sama surfaco sentas ilin per sia akcelometro. Funkcias en silento kaj mallumo, portas mallongajn signalojn.
- **Uzado** — Settings → *Air links*: ŝaltu la aŭskultilojn, kiujn vi volas (kamerao / mikrofono / akcelometro; la telefono petas permeson), poste sur la regila telefono premu sendan butonon. Pakaĵoj portas mallongan aŭtentigan etikedon el la reta ŝlosilo kaj ne povas esti ripetataj.

## 12. Spektakla kontrolo (1.5)

- **Komuna momento** — komencu la signalan tekston per `@3.5;` por ekfunkciigi ĝin post 3,5 s sur ĉiuj telefonoj samtempe. Telefonoj sinkronigas sian horloĝon kun la nabo ĉe konekto kaj ĉiun minuton; signalo pli ol 10 s malfrua estas forĵetata anstataŭ ekfunkcii malaktuale.
- **PANIC** — signalspeco *PANIC: stop everything* silentigas sonorojn, vibrojn, parolon, sonefektojn, nigrajn kaj kolorajn ekranojn, falsajn vokojn kaj pritraktatajn tempigitajn signalojn. Funkcias ankaŭ tra AIR.
- **Koloro** — `#RRGGBB;seconds;pulses per second` plenigas la ekranon. Pulsoj limiĝas al 2 sekunde pro fotosentemaj spektantoj; longa premo sur la ekrano fermas ĝin.
- **Enketo (Poll)** — `question;option 1;option 2;…` demandas spektantojn kaj aktorojn; ĉiu telefono ricevas unu voĉdonon (ŝanĝeblan). *End poll* montras la rezulton al la regila telefono. Enketoj povas esti paŝoj en la scenaro.
- **Livero** — post ĉiu signalo la regila telefono montras *sent to N of M phones online*. **Aparatara PTT** — Settings → *Hardware PTT key* igas la kapaŭskultilan butonon kaj laŭtigon en premu‑por‑paroli dum la apo estas antaŭa.

## 13. Aŭdvidaĵoj, OSC, prioritato (1.6)

- **PA-prioritato** — dum la regila telefono (aŭ aktoro) parolas al ĉiuj, ĉiu alia sono sur la telefonoj fariĝas 30 % kaj revenas glate. Settings → *PA priority* malŝaltas ĝin.
- **Aŭdvidaj signaloj** — sur la regila telefono, langeto Cue → *Send a file…* elektas bildon, videon aŭ sondosieron (ĝis 8 MB) kaj sendas ĝin pece al la elektitaj telefonoj; ĉiu telefono kontrolas grandecon kaj kontrolsumon kaj ignoras difektitan dosieron. Poste uzu la signalspecojn *Image on screen*, *Video on screen* aŭ *Audio clip* (lasu la tekston malplena por uzi la lastan dosieron, aŭ `code;seconds`). Longa premo fermas bildon aŭ videon. Telefonoj, kiuj aliĝas poste, ne havas la dosieron: sendu ĝin denove.
- **OSC eliro** — Settings → *OSC*: ĉiu signalo estas sendata ankaŭ kiel `/cuplaj/cue <to> <kind> <text>` tra UDP al lumpulto aŭ sonpulto, QLab aŭ Companion.
- **OSC enirejo** — la pulto povas sendi `/cuplaj/<hub PIN>/go`, `/panic`, `/stop` aŭ `/cue <to> <kind> <text>` al la regila telefono (defaŭlta pordo 8473). La PIN en la adreso estas la sola protekto: konservu la spektaklan reton privata. Maksimume 20 mesaĝoj sekunde estas akceptataj.
- **Ne inkluzivitaj** — iOS (nur Android), programa fluo, kaj pli ol la ekzistantaj grupaj kanaloj.

## 14. Saĝa spektaklo (1.7)

- **Zonoj** — metu telefonon en ĉambron (aŭ tenu ĝin en poŝo de rolulo), Settings → *Air links* → *Zone beacon* kaj tuŝu ĝis ĝi montras la zonan nombron 1–9: ĝi ludas preskaŭ‑ultrasonan kodon, neaŭdeblan por plej multaj, ĉiujn 7 s. Spektantaj telefonoj kun *Listen: SONUS* ŝaltita raportas, kiun zonon ili aŭdas; la regila telefono montras 📍 apud ilia nomo. Silento dum 30 s signifas, ke ili foriris.
- **Reguloj** — regila telefono, Settings → *Rules*, unu por linio: `zone 3 once > self | text | Welcome, {name}`, `pollwin 1 > all | color | #00ff00;3`, `meter noise 70 > all | blackout | 1;`, `pollwin 2 > all | goto | Ending B`. *self* estas la persono, kiu ekigis la regulon; `goto` saltigas la scenaron al paŝo laŭ nomo aŭ nombro, do enketo povas elekti la rakonton.
- **Homamasa mezurilo** — en la langeto Cue: *Measure noise* aŭ *movement* dum 5 s sur la elektitaj telefonoj. Ĉiu telefono sendas nur nombron 0–100, neniam sonon. Vi vidas mezumon, pinton kaj kiom respondis, kaj reguloj povas reagi.
- **Voĉaj efektoj** — elektu telefonojn en la regila listo, *Voice effect…*: roboto, malnova radio, eĥo, profunda, alta, lo‑fi. La efekto estas aplikata sur tiu telefono antaŭ sendo, do ĉiu, kiu aŭdas, ricevas la saman voĉon.
- **Subtekstoj kaj lingvoj** — signalspeco *Caption* montras grandajn subtekstojn; ajna teksta signalo povas porti `en=Hello|ro=Salut|fr=Bonjour` kaj ĉiu telefono uzas sian propran lingvon (poste la anglan, poste la unuan). `{name}` kaj `{number}` fariĝas la propra nomo kaj nombro de la ricevanta telefono.

## 15. Scenejaj iloj (1.8)

- **Lumoj kaj muziko** — signalspecoj *dmx* (`0;1=255,2-4=128;2000` = universo 0, kanalo 1 plene, kanaloj 2–4 duone, 2 s paliĝo) kaj *midi* (`note 60 127`, `cc 7 100`, `pc 5`, `mmc play`) funkcias sur la regila telefono: Settings → *Art‑Net / DMX output* sendas Art‑Net (UDP 6454) al nodo aŭ pulto en la sama Wi‑Fi; MIDI iras al la unua trovita USB/Bluetooth MIDI-aparato.
- **Ondo** — komencu signalan tekston per `~150;` (post ajna `@3;`) kaj la nabo sendas ĝin al la telefonoj unu post alia laŭ nombra ordo, 150 ms disde: ondeto tra la ĉambro.
- **Flustra ludo** — *Show tools → Whispering game*: tajpu mesaĝon kaj la telefonnombrojn laŭorde; ĉiu persono vidas, kion transdonis la antaŭa, povas ŝanĝi ĝin kaj transdonas ĝin plu. La regila telefono ricevas la originalon kaj ĉiun misformon.
- **Disigita sekreto** — frazo estas dispartigita vorte inter la telefonoj; kiu unue diras la tutan frazon (Settings → *Say the secret phrase*) solvas ĝin; la regila telefono ricevas informon pri kiu, kaj la regula ekigilo `solved` povas ekfunkciigi signalon (ekz. pordo malfermiĝas).
- **Fantoma bendo** — registru ĝis 60 s el la mikrofono de unu telefono sur la nabo kaj ludu ĝin poste al ajna grupo, kiel voĉon de nenie (rezervita fonto 253).
- **Domaj lumoj** — signalspeco *house*: haltigas ĉion (kiel PANIC), vibras, montras blankan ekranon kaj trankvilan mesaĝon. **Morse** — signalspeco *morse* vibras tekston en Morsa kodo.
- **Raporto** — *Show tools → Report*: Markdown-dosiero kun sumoj, vokoj/mesaĝoj/zonaj enirŝtupoj/bateria nivelo po telefono kaj la plena templinio, kunhavigebla per ajna apo.
- **Limoj kaj sekureco (1.8)** — ondo neniam daŭras pli ol 20 s (la paŝo ŝrumpas por grandaj ĉambroj; maksimume 4 ondoj samtempe); telefono en flustra ludo, kiu ne respondas en 90 s, estas preterlasata; disigita sekreto bezonas frazon de almenaŭ 2 vortoj kaj 4 latinaj literoj aŭ ciferoj (la diveno-kontrolo ignoras usklecon, supersignojn kaj interpunkcion); unu fantoma bendo ludata samtempe; Morso estas tranĉata je 45 s; Art‑Net sendas nenion ĝis la unua signalo *dmx* (do ĝi ne povas senlumigi aparataron per sia ŝalto) kaj tenas ĝis 8 universojn; *dmx* kaj *midi* funkcias nur sur la regila telefono (signaloj kaj scenaroj tie), ne kiel regulaj agoj.

## 16. Signala referenco (ĉiuj specoj)

- **Prefiksoj** — `@3.5;` ekfunkciigas la signalon post 3,5 s sur ĉiuj telefonoj samtempe; `~150;` (post `@…;`) sendas ĝin al la telefonoj unu post alia, 150 ms disde; `en=Hello|ro=Salut` elektas la lingvon de ĉiu telefono; `{name}` kaj `{number}` estas anstataŭigataj sur ĉiu telefono.
- **`text`** — Teksto sur ekrano: Teksto montrata tutekrane
- **`vibrate`** — Vibro: Daŭro en ms (ekz. 800)
- **`ring`** — Sonorigo: (neniu teksto necesas)
- **`flash`** — Ekbrilo: Daŭro en ms (ekz. 1500)
- **`speaker`** — Laŭtparolilo: 1 = ŝaltita, 0 = malŝaltita
- **`contact`** — Aldoni kontakton: Nomo;nombro (ekz. Mother;204455)
- **`era`** — Ŝanĝi epokon: 1985, 1995, 2003, 2025, 2045 aŭ 2080 (aŭ listo: 1985,2080;4000)
- **`say`** — Parolata voĉo: Teksto parolota
- **`sound`** — Sonefekto: bell, siren, knock, static
- **`blackout`** — Nigra ekrano: 1;teksto aŭ 0
- **`fakecall`** — Fantoma voko: Nomo;nombro;parolataj vortoj
- **`realcall`** — Reala telefonvoko (malfermas la numerumilon): Numerota nombro, ekz. +40721000111
- **`panic`** — PANIC: haltigi ĉion: (neniu teksto)
- **`color`** — Tutekrana koloro: #RRGGBB;sekundoj;pulsoj sekunde (maks. 2)
- **`poll`** — Enketo (voĉdono de spektantaro): demando;opcio 1;opcio 2;… (2–6 opcioj)
- **`pollend`** — Fini enketon kaj montri rezulton: (neniu teksto)
- **`image`** — Bildo sur ekrano: dosierkodo;sekundoj (sendu unue la dosieron; malplena = lasta dosiero)
- **`video`** — Video sur ekrano: dosierkodo;sekundoj (sendu unue la dosieron; malplena = lasta dosiero)
- **`clip`** — Sonbendeto: dosierkodo;sekundoj (sendu unue la dosieron; malplena = lasta dosiero)
- **`caption`** — Subteksto (subtitolo sur ekrano): teksto, aŭ en=Hello|ro=Salut|fr=Bonjour (ĉiu telefono montras sian propran lingvon; {name} = la nomo de la telefono)
- **`dmx`** — Lumoj: Art‑Net/DMX (Regie-telefono): universo;kanalo=valoro,amplekso=valoro;paliĝo ms — ekz. 0;1=255,2-4=128;2000
- **`midi`** — MIDI eliro (Regie-telefono): note 60 127 [ch] · off 60 [ch] · cc 7 100 [ch] · pc 5 [ch] · mmc play|stop|record
- **`morse`** — Morsa kodo per vibro: teksto frapota (literoj kaj ciferoj; ~ 60 signoj)
- **`house`** — Domaj lumoj (sekureco: halto + blanka ekrano): (laŭvola) mesaĝo montrata sur la blanka ekrano
- **Regulaj ekigiloj kaj agoj** — Unu regulo por linio: ‹kiam› > ‹kiu› | ‹signalspeco› | ‹teksto›. Kiam: `zone 3 [once]`, `pollwin 0` (venka opcio, ekde 0), `meter noise|motion 70` (mezumo ≥ 70). Kiu: all, staff, spectators, actors, self (kiu ekigis), num:/id:/grp:. Signalspeco `goto` saltas al scenara paŝo laŭ nomo aŭ nombro. La teksto povas uzi {name}. Ankaŭ `solved` (disigita sekreto estis diveninta).

## 17. Ekranoj kaj butonoj (precize kiel en la apo)

- **Voice** — `ANNOUNCEMENT to all the phones` · `TALK TO THE CREW ONLY`
- **Control** — `Number` · `Group` · `Couple 2` · `Uncouple` · `Auto pairs` · `Listen in` · `Mute` · `Forget` · `Log` · `Call` · `Era …` · `Neighbour listening: …` · `Click on lift: …` · `Messages between phones: …` · `Direct calls (P2P): …` · `Send cue` · `Measure noise (5 s)` · `Measure movement (5 s)` · `Voice effect for selected phones…` · `Send a file (image, video, audio) to the selected phones…` · `Show tools: chain, secret, tape, report`
- **Script** — `Add step` · `GO ▶` · `⏮ Start` · `Delete` · `Export` · `Import`
- **Settings (Aa menu)** — `TEXT SIZE` · `Keep the app alive (battery optimisation)` · `🔍 Find and join automatically` · `Find via Bluetooth` · `Find Wi‑Fi Direct` · `Make visible by Bluetooth (5 min)` · `Share invitation for spectators` · `Share invitation for actors` · `VoIP / SIP line…` · `Air links: light, sound, vibration` · `Zone beacon (this phone, speaker): …` · `OSC: lighting / sound desks, QLab…` · `Art‑Net / DMX output (lights)` · `Rules: zone, poll, crowd → cue` · `PA priority: other sounds duck while the control phone speaks` · `Hardware PTT key: on (headset button, volume up)` · `Say the secret phrase` · `Reset the hub's memory (numbers, couplings)` · `About CUPLAJ` · `Exit`
- Opcioj de Settings kaj Control montras ankaŭ sian staton (ŝaltita/malŝaltita).

## 18. iPhone kaj iPad (iOS)

- La iOS-apo estas plena kliento kaj povas ankaŭ gastigi la spektaklon (Control). Ĝi parolas la saman protokolon, do Android- kaj iOS-telefonoj miksiĝas libere.
- Konstruo: malfermu `ios/` (XcodeGen: `cd ios && xcodegen generate`), agordu vian subskriban teamon en Xcode kaj rulu. Ankoraŭ ne ekzistas konstruo por App Store aŭ TestFlight.
- Inkluzivitaj: vokoj kaj komuna linio, signaloj, scenaro, enketoj, reguloj, mezurilo, aŭdvidaĵoj, publika alparolo, Art‑Net, MIDI, OSC, rekta P2P-sono, SIP-pordego, CUPLAJ‑AIR (lumo, sono, vibro) kaj fona sono.
- Neeblaj sur iOS (neniu publika API): Bluetooth RFCOMM, Wi‑Fi Direct, silenta SMS kaj pordego al telefonvokoj. Uzu la retpunkton de la iPhone aŭ komunan Wi‑Fi; la signalo *real call* malfermas la numerumilon.
- Tenu la apon malfermita kun la ekrano ŝaltita, kaj la regilan telefonon konektitan al ŝargilo. Ĝis nun rulis nur simulilaj konstruoj kaj aŭtomataj testoj — **ankoraŭ ne provite sur realaj iPhone-oj**.

---

[← README](../README.md)
