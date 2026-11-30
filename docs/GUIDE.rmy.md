# CUPLAJ — Ghid le istemalnikoso

[English](GUIDE.md) · [Română](GUIDE.ro.md) · [Français](GUIDE.fr.md) · [Italiano](GUIDE.it.md) · [Español](GUIDE.es.md) · [Português](GUIDE.pt.md) · [Deutsch](GUIDE.de.md) · [Magyar](GUIDE.hu.md) · [Українська](GUIDE.uk.md) · **Romani čhib** · [Türkçe](GUIDE.tr.md) · [Qırımtatarca](GUIDE.crh.md) · [Русский](GUIDE.ru.md) · [Српски](GUIDE.sr.md) · [Slovenčina](GUIDE.sk.md) · [Български](GUIDE.bg.md) · [Hrvatski](GUIDE.hr.md) · [Ελληνικά](GUIDE.el.md) · [ייִדיש](GUIDE.yi.md) · [Čeština](GUIDE.cs.md) · [Polski](GUIDE.pl.md) · [Հայերեն](GUIDE.hy.md) · [Русиньскый язык](GUIDE.rue.md) · [Shqip](GUIDE.sq.md) · [Македонски](GUIDE.mk.md) · [Esperanto](GUIDE.eo.md) · [Latina](GUIDE.la.md)

_Versioni: 1.10.0 · Paluni aktualizacija: 2026-11-26_

## 1. Angleder o show

- Isteminen jekh Wi‑Fi rețea vaś sa e telefonurja, vaj o hotspot le telefonosko le kontrolosko. Ušťar o *client isolation* ko routerurja.
- Instalin o APK, de e permisiji vaś o mikrofono thaj e notifikaciji, thaj ando **Aa** meniu le aplikacijako alav *Keep the app alive*, so te na thol o sistemo e aplikacija te sovel.
- Šaraven sa e telefonurja; o kontrolo sikavel e nivelurja le bateriako thaj dikhavel kana si tele 20 %.

## 2. Rolurja thaj numera

- **Kontrolo** — o hub; dikhel sa, bičhalel e cue-urja, kuplujinel e telefonurja. Numero 100.
- **Aktoro** — mangel o PIN; šaj te bičhalel ko ekipa thaj te vičinel sako. Numera 201 thaj opre.
- **Dikhlo (spectator)** — primil vičinipe, mesajurja thaj cue-urja; šaj te vakerel samo le ekipasa. Šov‑cifrengere numera.
- O kontrolo šaj te paruvel sako numero thaj te del grupe (sar *balcony*, *cellar*).

## 3. Sar kames o telefono

- **1985** — ušťar o slušalko (buton), ažukar o ton, kher o dial; o numero vičinel pes korkoro pala jekh ṭhikni pauza.
- **1995** — ušťar, pala kava isteminen e tastatura; o notebook sikavel e numera so thodas o kontrolo.
- **2003** — pišin o numero thaj thab *Call*; e mesajurja si limitime ko 160 karakterurja.
- Jekh telefono so bašavel šaj te primisarel pes andar e notifikacija, bi ko lock screen.

## 4. Party line ando praktika

- Alav duj aparaturja ando tab Control thaj thab *Couple 2*, vaj thab *Auto pairs* te kuplujis sa e slobode telefonurja.
- Isteminen *Listen in* ko kontrolo te dikhes jekh linija bi te ašunel pes.
- E opcii mukhen te phandes o neighbour listening, o click, vaj e mesajurja maškar e telefonurja.

## 5. Cue-urja

- Alav jekh target (sa, dikhle, aktora, alade aparaturja, jekh grupa, jekh numero), jekh felo thaj jekh text, pala kava *Send cue*.
- Misalurja: `Mother;204455` thol jekh kontakto; `1;It is nearly midnight` kerel o ekrano kalo le jekhe slabo textosa; `Dr. Voss;204455;Come to the cellar` kerel jekh phantom vičinipe so vakerel kana lel pes.

## 6. Script

- Ker o show sar stepurja le jekhe targetosa, felosa, textosa thaj delay. **GO** bičhalel o aver step; **PLAY** bičhalel korkoro o sa o avre andar o alado step.
- Eksportin o script sar JSON thaj importin les ko aver telefono kontrolo.

## 7. Rezolvisaripe le problemenqo

- *No hubs found* — dikh te si i ista rețea, ušťar o client isolation, vaj pišin e adresa le hubosqi.
- *Wrong PIN / room code* — o kontrolo sikavel le duj ko lesko start ekrano.
- *Port busy* — phand sa aver aplikacija so isteminel o port 8470.
- *Silent calls* — dikh e permisija le mikrofonosqi thaj o toggle le loudspeakeresko ando tab Voice.

## 8. Internet, VoIP thaj mobilo rețea (1.1)

- **Network key** — ko start ekrano ušťar *Encrypted link*; o kontrolo sikavel jekh kheja (xxxx‑xxxx‑xxxx‑xxxx). Pišin la ando ćhet *Network key* ko sa avere telefonurja. Bi e čači kheja o hub na primil e konekcija. Isteminen la sar o traffic nikhlel andar ți lokalo rețea.
- **Andar o internet** — forwardin TCP 8470 thaj UDP 8472 ko router ko telefono kontrolo thaj de e publiko adresa (`host` vaj `host:port`) ando ćhet *Hub address*. Ko mobilo data na trebul khanči aver.
- **P2P** — ando tab Control e opcija *Direct calls* phirel off / samo lokalo rețea / sa kaj. *Anywhere* mukhel le duj telefonen te dikhen jekh avereskere publike IP; o kontrolo na šaj te ašunel, te mutisarel vaj te peravel ando vičinipe sar si direkto (irinel pes korkoro ko relay kana trebul).
- **SIP linija** — Settings → *VoIP / SIP line…*: server, istemalniko, parola, opcionalno domeno thaj o ando numero vaś e vičinipa so aven (default 100). Restartin o hub te lel pes. O staff vičinel `0` + avrutno numero; e dikhle na šaj te vičinen avri. Sako vičinipe si limitime ko 15 minutura. SIP thaj RTP na si encrypted.
- **SMS** — Settings → *SMS gateway* (mangel SIM thaj e permisiji SMS). O staff alavel *SMS to a real phone number* ando tab Messages; e SMS so aven dikhen pes le staffoske sar mesajurja katar *SMS*. Limito: 20 pe minuta. Si le operatoreskere koštura.
- **Čačipnaskero vičinipe** — o cue *real phone call* ušťarel o dialer le telefonosko le numerosa. Android na mukhel aplikacija te bičhalel jekh celular vičinipe ando party line, ako GSM audio na šaj te phandel pes; isteminen e SIP linija vaś kava.

## 9. Konektisaripe bi router (1.2)

- **Ek hub, sa linkos** — vičinipa, party line, cue-urja, encryption thaj PIN kamen jekh sar pe sako link; paruvel pes samo sar o telefono resel ko hub.
- **Hotspot, USB tethering, Ethernet** — sa link so del e telefonurjen jekh IP rețea kamel bi setup; isteminen e adresa vaj mukh o hub te arakhel pes.
- **Bluetooth** — ko telefono kontrolo startin o hub le *Bluetooth link: ON* thaj thab *Make visible by Bluetooth*. Ko avere telefonurja thab *Find via Bluetooth* thaj alav o telefono kontrolo (🔵). O raxo si ṭhikno thaj thaj 7 telefonurja šaj te sovel ko jekh hub; o glaso si compresuime korkoro. Pairing na si zurales; o access si arakhlo ke PIN, room code thaj network key.
- **Wi‑Fi Direct** — ko telefono kontrolo startin o hub le *Wi‑Fi Direct group: ON*. Ko avere telefonurja thab *Find Wi‑Fi Direct* thaj alav o telefono kontrolo (📡); o telefono kontrolo šaj te puchel te primis sako telefono. Pala o join o hub ikljol ando lista. E telefonurja zuralo na šaj te ačhen ko lengo normalno Wi‑Fi kana si ande jekh Wi‑Fi Direct grupa, thaj varesave modelurja na isteminen te si o telefono kontrolo le duje.
- **mDNS** — o hub vičinel korkoro pes ke mDNS/DNS‑SD (🌐), so arakhel les ando rețeli so phandle o normalo broadcast.
- **Na si ande** — Wi‑Fi Aware (cikne telefonurja supportin les) thaj Google Nearby Connections (mangel Google Play Services, so kaja trade‑free aplikacija na kamel). Bluetooth Low Energy si buti zumavdo vaś o glaso.

## 10. Plug and play (1.3)

- **Telefono kontrolo** — alav *Control*, pala kava *Start the hub*. Le *Plug & play* ušťardo (default) CUPLAJ ušťarel Wi‑Fi / hotspot, mDNS, Bluetooth thaj Wi‑Fi Aware, thaj kerel jekh Wi‑Fi Direct grupa kana nane Wi‑Fi rețea. Primin e jekh permisija. Settings sikavel e aktivne linkurja.
- **Avere telefonurja, majsigo** — Settings → *Share invitation for spectators* (vaj *actors*) ko telefono kontrolo; bičhal o link ke sa aplikacija. Kon thabel les le instaluime CUPLAJ si konfiguruime (adresa, kheja, PIN, room) thaj konektuime.
- **Avere telefonurja, bi link** — alav jekh rolo thaj thab *Find and join automatically*. CUPLAJ rodel pe sa e linkurja jekhe than (Wi‑Fi, mDNS, Bluetooth, Wi‑Fi Direct, Wi‑Fi Aware) thaj konektinel pes ko majšukar hub so arakhel: majanglal lokalo rețea, Bluetooth ando paluno than.
- **Wi‑Fi Aware** — e telefonurja so supportin les arakhen pes bi router thaj bi setup. But telefonurja na supportin les; khanči na phagel pes te na si ko tiro.
- **Siguranca** — jekh invitacija šaj te kerel samo jekh dikhlo vaj jekh aktoro, ni kana jekh telefono kontrolo. E linkurja si ande e kheja thaj PIN, ažutin len samo le manušenge so vičines.

## 11. Hardened + AIR (1.4)

- **Majsiguro hub** — 6‑cifrengero random PIN, nevi kheja vaś sako konekcija, limiturja ko na‑autentifikuime konekciji thaj ko baripe le mesajosko, blokiripe pala but sasti PIN-urja thaj jekh konfirmacija angleder te lel pes sako invitacija link.
- **LUMEN (svetlo)** — o telefono kontrolo sikavel e lampa; aver telefono dikhel e pozadi kamerasa. Tunjaraven e kamera, 1–3 m, thaj thav e lampa ko kamera. Linto (nesave sekundurja) ali kerel buti prik sa e šuma.
- **SONUS (glaso)** — o boxa bašavel jekh ton kod, kuči‑ultrasonic (na ašunel pes le but baro manušenge) vaj ašundo; o aver telefono ašunel le mikrofonosa. Lel cue-urja thaj jekh hub invitacija (adresa thaj PIN).
- **TACTUS (vibracija)** — o vibration motor bičhalel cikne thaj lunge impulsurja; aver telefono ko ista surface dikhel len le accelerometeroha. Kerel buti ando mudaripe thaj ando kalipe, lel cikne cue-urja.
- **Sar kames** — Settings → *Air links*: ušťar e ašunipaske so kames (camera / microphone / accelerometer; o telefono puchel vaś permisija), pala kava ko telefono kontrolo thab jekh send buton. E paketurja si le cikno autentifikacija tag katar e network key thaj na šaj te bičhalen pes palpale.

## 12. Show control (1.5)

- **Jekhutno momento** — dichol o text le cue-osko le `@3.5;` te ankalel 3.5 s katar akana ko sa e telefonurja jekhe. E telefonurja sinkronin lengo clock le hubosa ko connect thaj sako minuta; jekh cue majbut sar 10 s palal si hulado, na ankalel pes purano.
- **PANIC** — cue felo *PANIC: stop everything* mudarel o ring, vibracija, vakeriben, sound effects, kale thaj rangutne ekranurja, fake vičinipa thaj o cue-urja so ažukaren. Kerel buti vi pe AIR.
- **Ranga** — `#RRGGBB;seconds;pulses per second` bharel o ekrano. E pulsurja si limitime ko 2 pe sekunda vaś e fotosensitive publikoskere manuša; jekh lungo thabipe ko ekrano phandel les.
- **Poll** — `question;option 1;option 2;…` puchel e dikhlen thaj e aktoren; sako telefono si le jekh glaso (šaj te paruvel les). *End poll* sikavel o rezultato ko telefono kontrolo. E pollurja šaj te si stepurja ando script.
- **Delivery** — pala sako cue o telefono kontrolo sikavel *sent to N of M phones online*. **Hardware PTT** — Settings → *Hardware PTT key* kerel e headset buton thaj volume‑up push‑to‑talk dok i aplikacija si angle.

## 13. Media, OSC, prioriteti (1.6)

- **PA prioriteti** — dok o telefono kontrolo (vaj jekh aktoro) vakerel ko sa, sa o avrutne glasurja ko telefonurja perel ko 30 % thaj irinel pes mekhlo. Settings → *PA priority* ušťarel les.
- **Media cue-urja** — ko telefono kontrolo, tab Cue → *Send a file…* alavel jekh image, video vaj audio file (dži ko 8 MB) thaj bičhalel les ando kotora ko alade telefonurja; sako telefono dikhel o baripe thaj o checksum thaj na lel jekh phagardo file. Pala kava isteminen e cue felurja *Image on screen*, *Video on screen* vaj *Audio clip* (mukh o text bi ništa te isteminel o paluno file, vaj `code;seconds`). Lungo thabipe phandel jekh image vaj video. E telefonurja so aven majpalal na si le file: bičhal les palpale.
- **OSC avri** — Settings → *OSC*: sako cue bičhalel pes vi sar `/cuplaj/cue <to> <kind> <text>` pe UDP ko jekh svetlo vaj glaso desk, QLab vaj Companion.
- **OSC andre** — o desk šaj te bičhalel `/cuplaj/<hub PIN>/go`, `/panic`, `/stop` vaj `/cue <to> <kind> <text>` ko telefono kontrolo (default port 8473). O PIN ando adresa si i jekh arakhlipe: arakh o show rețea privat. Primin pes maximum 20 mesajurja pe sekunda.
- **Na si ande** — iOS (samo Android), program feed, thaj majbut sar e egzistente grupa kanalurja.

## 14. Smart show (1.7)

- **Zone** — thov jekh telefono ande jekh odaj (vaj ikerdo ando xoxavno džovlosko dzepo), Settings → *Air links* → *Zone beacon* thaj thab dži kaj sikavel o numero le zonako 1–9: bašavel jekh kuči‑ultrasonic kod so na ašunel pes le butenge sako 7 s. E publikoskere telefonurja le *Listen: SONUS* ušťarde phenen savi zona ašunen; o telefono kontrolo sikavel 📍 paše lengo nav. Tišina 30 s sikavel kaj nikle.
- **Rules** — telefono kontrolo, Settings → *Rules*, jekh pe rig: `zone 3 once > self | text | Welcome, {name}`, `pollwin 1 > all | color | #00ff00;3`, `meter noise 70 > all | blackout | 1;`, `pollwin 2 > all | goto | Ending B`. *self* si o manuš so ankaladas e rule; `goto` kudel o script ko jekh step pala nav vaj numero, so jekh poll šaj te alavel e historija.
- **Crowd meter** — ando tab cue: *Measure noise* vaj *movement* vaś 5 s ko alade telefonurja. Sako telefono bičhalel samo jekh numero 0–100, ni kana glaso. Dikhes o medio, o peak thaj kobor ćhinde, thaj e rules šaj te reagin.
- **Voice effects** — alav telefonurja ando kontrolo lista, *Voice effect…*: robot, purano radio, echo, dumo, bukhalo, lo‑fi. O efekto kerel pes ko ista telefono angleder te bičhalel, aj sako kon ašunel les lel o ista glaso.
- **Captions thaj čhiba** — cue felo *Caption* sikavel bare subtitlurja; sa text cue šaj te del `en=Hello|ro=Salut|fr=Bonjour` thaj sako telefono isteminel pesko čhiba (pala kava anglikano, pala kava o pheno). `{name}` thaj `{number}` ačhen o korkoro nav thaj numero le telefonosko so primil.

## 15. Stage tools (1.8)

- **Svetla thaj muzika** — cue felurja *dmx* (`0;1=255,2-4=128;2000` = universe 0, channel 1 zuralo, channels 2–4 ko jekh kotor, 2 s fade) thaj *midi* (`note 60 127`, `cc 7 100`, `pc 5`, `mmc play`) kerel pes ko telefono kontrolo: Settings → *Art‑Net / DMX output* bičhalel Art‑Net (UDP 6454) ko jekh node vaj desk ko ista Wi‑Fi; MIDI džal ko angluno USB/Bluetooth MIDI aparato so arakhel pes.
- **Wave** — startin jekh cue text le `~150;` (pala sa `@3;`) thaj o hub bičhalel les ko telefonurja jekh pala aver ando numero order, 150 ms jekh pala aver: jekh valo prik e odaj.
- **Whispering game** — *Show tools → Whispering game*: pišin jekh mesaj thaj e numera le telefonenqe ando order; sako manuš dikhel so bičhaldas o angluno, šaj te paruvel les, thaj bičhalel les maj dur. O telefono kontrolo lel o original thaj sako paruvipe.
- **Split secret** — jekh phrase phagel pes alav pe alav ko telefonurja; kon phenel sa i phrase angluno (Settings → *Say the secret phrase*) rezolvil la; o telefono kontrolo džanel kon, thaj e rule trigger `solved` šaj te ankalel jekh cue (sar ušťarel pes jekh vudar).
- **Ghost tape** — ino dži ko 60 s katar o mikrofono jekhe telefonosko ko hub thaj bašav les palpale majpalal vaś sa grupa, sar jekh glaso katar khanči (rezervuime izvor 253).
- **House lights** — cue felo *house*: mudarel sa (sar PANIC), vibrinel, sikavel jekh parno ekrano thaj jekh mirno mesaj. **Morse** — cue felo *morse* vibrinel jekh text ando Morse kod.
- **Report** — *Show tools → Report*: jekh Markdown file le totalurjenca, pe telefono vičinipa/mesajurja/zone entries/bateria thaj sa timeline, ažutino le sa aplikacijenca.
- **Limiturja thaj siguranca (1.8)** — jekh wave ni kana na činel majbut sar 20 s (o step ciknjol vaś bare odaji; maximum 4 waves jekhe); jekh telefono ando whispering game so na del jokhar ando 90 s si nakhado; jekh split secret mangel jekh phrase le minimum 2 alavenqo thaj 4 Latin lilavurja vaj cifre (o guess check na dikhel baro‑cikno, akcente thaj punktuacija); jekh ghost‑tape playback jekhe; Morse činel pes ko 45 s; Art‑Net na bičhalel khanči dži ko angluno *dmx* cue (aj na šaj te kalarel jekh rig kana ušťarel pes) thaj ikerel dži ko 8 universe; *dmx* thaj *midi* kerel buti samo ko telefono kontrolo (cue-urja thaj scripturja odori), na sar rule akciji.

## 16. Cue referenca (sa e felurja)

- **Prefixurja** — `@3.5;` ankalel o cue pala 3.5 s ko sa e telefonurja jekhe; `~150;` (pala `@…;`) bičhalel les ko telefonurja jekh pala aver, 150 ms jekh pala aver; `en=Hello|ro=Salut` alavel o čhiba sako telefonosko; `{name}` thaj `{number}` paruven pes ko sako telefono.
- **`text`** — Text ko ekrano: Text sikado pe sa ekrano
- **`vibrate`** — Vibracija: Dikhipe ando ms (sar 800)
- **`ring`** — Ring: (na mangel text)
- **`flash`** — Flash: Dikhipe ando ms (sar 1500)
- **`speaker`** — Loudspeaker: 1 = ušťardo, 0 = phandlo
- **`contact`** — Thov kontakto: Name;number (sar Mother;204455)
- **`era`** — Paruv e era: 1985, 1995, 2003, 2025, 2045 vaj 2080 (vaj jekh lista: 1985,2080;4000)
- **`say`** — Vakerdo glaso: Text so te vakerel pes
- **`sound`** — Sound effect: bell, siren, knock, static
- **`blackout`** — Kalo ekrano: 1;text vaj 0
- **`fakecall`** — Phantom vičinipe: Name;number;vakerde alava
- **`realcall`** — Čačipnaskero telefono vičinipe (ušťarel o dialer): Numero so te vičines, sar +40721000111
- **`panic`** — PANIC: mudar sa: (bi text)
- **`color`** — Rang pe sa ekrano: #RRGGBB;seconds;pulses per second (max 2)
- **`poll`** — Poll (glaso le publikoskero): question;option 1;option 2;… (2–6 opcii)
- **`pollend`** — Phand o poll thaj sikav o rezultato: (bi text)
- **`image`** — Image ko ekrano: file code;seconds (bičhal angleder o file; ništa = o paluno file)
- **`video`** — Video ko ekrano: file code;seconds (bičhal angleder o file; ništa = o paluno file)
- **`clip`** — Audio clip: file code;seconds (bičhal angleder o file; ništa = o paluno file)
- **`caption`** — Caption (subtitlo ko ekrano): text, vaj en=Hello|ro=Salut|fr=Bonjour (sako telefono sikavel pesko čhiba; {name} = o nav le telefonosko)
- **`dmx`** — Svetla: Art‑Net/DMX (Regie telefono): universe;channel=value,range=value;fade ms — sar 0;1=255,2-4=128;2000
- **`midi`** — MIDI avri (Regie telefono): note 60 127 [ch] · off 60 [ch] · cc 7 100 [ch] · pc 5 [ch] · mmc play|stop|record
- **`morse`** — Morse kod ke vibracija: text so te thabel pes (lilavurja thaj cifre; ~ 60 karakterurja)
- **`house`** — House lights (siguranca: stop + parno ekrano): (opcionalno) mesaj sikado ko parno ekrano
- **Rule triggers thaj akciji** — Jekh rule pe rig: ‹when› > ‹who› | ‹cue kind› | ‹text›. When: `zone 3 [once]`, `pollwin 0` (o đindo opcija, katar 0), `meter noise|motion 70` (medio ≥ 70). Who: all, staff, spectators, actors, self (kon ankaladas), num:/id:/grp:. Cue felo `goto` kudel ko jekh script step pala nav vaj numero. O text šaj te isteminel {name}. Vi `solved` (jekh split secret sas phendo).

## 17. Ekranurja thaj butonurja (čačes sar ando app)

- **Voice** — `ANNOUNCEMENT to all the phones` · `TALK TO THE CREW ONLY`
- **Control** — `Number` · `Group` · `Couple 2` · `Uncouple` · `Auto pairs` · `Listen in` · `Mute` · `Forget` · `Log` · `Call` · `Era …` · `Neighbour listening: …` · `Click on lift: …` · `Messages between phones: …` · `Direct calls (P2P): …` · `Send cue` · `Measure noise (5 s)` · `Measure movement (5 s)` · `Voice effect for selected phones…` · `Send a file (image, video, audio) to the selected phones…` · `Show tools: chain, secret, tape, report`
- **Script** — `Add step` · `GO ▶` · `⏮ Start` · `Delete` · `Export` · `Import`
- **Settings (Aa meniu)** — `TEXT SIZE` · `Keep the app alive (battery optimisation)` · `🔍 Find and join automatically` · `Find via Bluetooth` · `Find Wi‑Fi Direct` · `Make visible by Bluetooth (5 min)` · `Share invitation for spectators` · `Share invitation for actors` · `VoIP / SIP line…` · `Air links: light, sound, vibration` · `Zone beacon (this phone, speaker): …` · `OSC: lighting / sound desks, QLab…` · `Art‑Net / DMX output (lights)` · `Rules: zone, poll, crowd → cue` · `PA priority: other sounds duck while the control phone speaks` · `Hardware PTT key: on (headset button, volume up)` · `Say the secret phrase` · `Reset the hub's memory (numbers, couplings)` · `About CUPLAJ` · `Exit`
- E Settings thaj Control opcii sikaven vi lengo state (on/off).

## 18. iPhone thaj iPad (iOS)

- O iOS app si jekh kompleto client thaj šaj te hostil o show (Control). Vakerel o ista protokolo, aj e Android thaj iOS telefonurja šaj te mixin slobodo.
- Build: ušťar `ios/` (XcodeGen: `cd ios && xcodegen generate`), thov o signing team ando Xcode thaj startin. Nane ankhi App Store vaj TestFlight build.
- Si ande: vičinipa thaj party line, cue-urja, script, pollurja, rules, meter, media, public address, Art‑Net, MIDI, OSC, direkto P2P audio, SIP gateway, CUPLAJ‑AIR (svetlo, glaso, vibracija) thaj background audio.
- Na šaj ko iOS (nane publiko API): Bluetooth RFCOMM, Wi‑Fi Direct, silent SMS thaj phone‑call gateway. Isteminen o iPhone hotspot vaj jekh jekhutno Wi‑Fi; o cue *real call* ušťarel o dialer.
- Ikerav e aplikacija ušťardi le ekranosa ušťardo, thaj o telefono kontrolo ko šaraviben. Dži akana ankaldile samo simulator build-urja thaj automatizuime testurja — **na zumavde ko čačipnaske iPhone-urja**.

---

[← README](../README.md)
