# CUPLAJ — Manuale usoris

[English](GUIDE.md) · [Română](GUIDE.ro.md) · [Français](GUIDE.fr.md) · [Italiano](GUIDE.it.md) · [Español](GUIDE.es.md) · [Português](GUIDE.pt.md) · [Deutsch](GUIDE.de.md) · [Magyar](GUIDE.hu.md) · [Українська](GUIDE.uk.md) · [Romani čhib](GUIDE.rmy.md) · [Türkçe](GUIDE.tr.md) · [Qırımtatarca](GUIDE.crh.md) · [Русский](GUIDE.ru.md) · [Српски](GUIDE.sr.md) · [Slovenčina](GUIDE.sk.md) · [Български](GUIDE.bg.md) · [Hrvatski](GUIDE.hr.md) · [Ελληνικά](GUIDE.el.md) · [ייִדיש](GUIDE.yi.md) · [Čeština](GUIDE.cs.md) · [Polski](GUIDE.pl.md) · [Հայերեն](GUIDE.hy.md) · [Русиньскый язык](GUIDE.rue.md) · [Shqip](GUIDE.sq.md) · [Македонски](GUIDE.mk.md) · [Esperanto](GUIDE.eo.md) · **Latina**

_Version: 1.10.0 · Last update: 2026-11-26_

## 1. Ante spectaculum

- Una rete Wi‑Fi pro omnibus telephonis utere, vel puncto accessus telephoni moderatoris. In itineratoribus *segregationem clientium* exstingue.
- APK installa, permissiones microphoni et notificationum da, et in menu **Aa** applicationis *Applicationem vigilem tene* elige, ne systema eam dormire iubeat.
- Omnia telephona onera; moderator gradus pilae ostendit et sub 20 % monet.

## 2. Partes et numeri

- **Moderator** — centrum; omnia videt, signa mittit, telephona copulat. Numerus 100.
- **Actor** — PIN requirit; ad turmam diffundere et quemvis vocare potest. Numeri 201 et supra.
- **Spectator** — vocationes, nuntios et signa accipit; solum cum turma loqui potest. Numeri sex digitorum.
- Moderator quemlibet numerum mutare et greges assignare potest (exempli gratia *podium*, *cella*).

## 3. Telephono uti

- **1985** — receptaculum tolle (bullam preme), sonum exspecta, discum verte; numerus post brevem moram sponte vocatur.
- **1995** — tolle, deinde claviatura utere; tabellae numeros a moderatore additos enumerant.
- **2003** — numerum scribe et *Vocare* preme; nuntii ad 160 characteres limitantur.
- Telephonum sonans ex notificatione, etiam in scraeno clauso, respondere potest.

## 4. Linea communis in usu

- In tabula Moderatoris duo instrumenta elige et *Copulare 2* preme, vel *Paria automatica* ut omnia telephona libera copulentur.
- *Auscultare* in moderatore utere ad lineam observandam sine auditu.
- Optiones sinunt auscultationem vicinorum, sonum clicki vel nuntios inter telephona exstinguere.

## 5. Signa

- Scopum elige (omnes, spectatores, actores, instrumenta selecta, grex, unus numerus), genus et textum, deinde *Mittere signum*.
- Exempla: `Mother;204455` contactum addit; `1;It is nearly midnight` scraenum nigrum cum textu tenui facit; `Dr. Voss;204455;Come to the cellar` vocationem phantasmam facit quae, cum respondetur, loquitur.

## 6. Scriptum

- Spectaculum ut gradus cum scopo, genere, textu et mora construe. **GO** gradum proximum mittit; **PLAY** reliqua a gradu selecto sponte agit.
- Scriptum ut JSON exporta et in alio telephono moderatore importa.

## 7. Solutio difficultatum

- *Nulla centra inventa* — eandem rete inspice, segregationem clientium exstingue, vel inscriptionem centri scribe.
- *PIN / codex cubiculi erroneus* — moderator utrumque in scraeno initiali ostendit.
- *Porta occupata* — aliam applicationem portam 8470 utentem claude.
- *Vocationes mutae* — permissionem microphoni et commutatorem loquentis in tabula Vocis inspice.

## 8. Interrete, VoIP et rete mobilis (1.1)

- **Clavis retis** — in scraeno initiali *Nexum cryptatum* accende; moderator clavem ostendit (xxxx‑xxxx‑xxxx‑xxxx). Eam in campo *Clavis retis* in omni alio telephono scribe. Sine clave recta centrum nexum recusat. Utere quotiens commercium ex rete locali exit.
- **Ex interrete** — TCP 8470 et UDP 8472 in itineratore ad telephonum moderatorem transmitte et inscriptionem publicam (`host` vel `host:port`) in campo *Inscriptio centri* da. In datis mobilibus nihil aliud opus est.
- **P2P** — in tabula Moderatoris optio *Vocationes directae* inter exstinctum / solum rete locale / ubique vertitur. *Ubique* sinit duo telephona IP publicum alterius discere; moderator vocationem directam observare, silere vel interrumpere non potest (ad transmissorem sponte redit cum opus est).
- **Linea SIP** — Optiones → *Linea VoIP / SIP…*: servator, usor, tessera, dominium optionale et numerus internus pro vocationibus ingredientibus (praefinitus 100). Centrum itera ut valeat. Ministri `0` + numerum externum vocant; spectatores vocationes externas facere non possunt. Quaeque vocatio ad 15 minuta limitatur. SIP et RTP non cryptantur.
- **SMS** — Optiones → *Porta SMS* (SIM et permissiones SMS requirit). Ministri in tabula Nuntiorum *SMS ad numerum telephoni verum* eligunt; SMS ingredientia ministris ut nuntii a *SMS* apparent. Limes: 20 per minutum. Sumptus operatoris valent.
- **Vocatio vera** — signum *vocatio telephonica vera* discum telephoni cum numero aperit. Android applicationi non permittit vocationem cellularem in lineam communem dirigere, itaque sonus vocationis GSM ponte iungi non potest; ad id lineam SIP utere.

## 9. Nexus sine itineratore (1.2)

- **Idem centrum, quaelibet via** — vocationes, linea communis, signa, cryptatio et PIN eodem modo per omnem viam operantur; solum modus quo telephonum centrum attingit mutatur.
- **Hotspot, USB tethering, Ethernet** — quaevis via quae telephonis rete IP dat sine apparatu operatur; inscriptione utere vel centrum inveniri sine.
- **Bluetooth** — in telephono moderatore centrum cum *Nexu Bluetooth: ON* incipe et *Visibilem per Bluetooth facere* preme. In aliis telephonis *Quaerere per Bluetooth* preme et telephonum moderatorem (🔵) elige. Spatium breve est et circa 7 telephona in uno centro capiuntur; vox sponte comprimitur. Copulatio non requiritur; aditus adhuc PIN, codice cubiculi et clave retis custoditur.
- **Wi‑Fi Direct** — in telephono moderatore centrum cum *Grege Wi‑Fi Direct: ON* incipe. In aliis telephonis *Quaerere Wi‑Fi Direct* preme et telephonum moderatorem (📡) elige; telephonum moderator rogare potest ut quodque telephonum accipias. Post accessum centrum in indice apparet. Telephona plerumque in Wi‑Fi solito manere non possunt dum in grege Wi‑Fi Direct sunt, et quaedam exemplaria non sustinent ut telephonum moderator utrumque sit.
- **mDNS** — centrum etiam per mDNS/DNS‑SD (🌐) se annuntiat, quod in retibus invenit quae diffusionem solitam impediunt.
- **Non inclusa** — Wi‑Fi Aware (pauca telephona sustinent) et Nearby Connections Google (Google Play Services requirit, quas haec applicatio «trade‑free» vitat). Bluetooth Low Energy ad vocem nimis lentum est.

## 10. Plug and play (1.3)

- **Telephonum moderator** — *Moderator* elige, deinde *Centrum incipere*. Cum *Plug & play* accensum est (praefinitum) CUPLAJ Wi‑Fi / hotspot, mDNS, Bluetooth et Wi‑Fi Aware aperit, et gregem Wi‑Fi Direct creat cum nulla rete Wi‑Fi est. Unam petitionem permissionis accipe. Optiones nexus activos ostendunt.
- **Alia telephona, facillime** — in telephono moderatore Optiones → *Invitationem pro spectatoribus communicare* (vel *actoribus*); nexum per quamvis applicationem mitte. Quicumque eum cum CUPLAJ installato tangit, configuratur (inscriptio, clavis, PIN, cubiculum) et iungitur.
- **Alia telephona, sine nexu** — partem elige et *Quaerere et sponte iungi* tange. CUPLAJ omnes vias simul quaerit (Wi‑Fi, mDNS, Bluetooth, Wi‑Fi Direct, Wi‑Fi Aware) et ad optimum centrum inventum iungitur: rete locale primum, Bluetooth ultimum.
- **Wi‑Fi Aware** — telephona quae id sustinent se invicem sine itineratore et sine apparatu inveniunt. Multa telephona non sustinent; nihil frangitur si tuum non sustinet.
- **Securitas** — invitatio spectatorem vel actorem solum facere potest, numquam telephonum moderatorem. Nexus clavem et PIN continent, itaque eos solum hominibus a te invitatis mitte.

## 11. Munitum + AIR (1.4)

- **Centrum tutius** — PIN fortuitum 6 digitorum, clavis nova pro omni nexu, limites nexuum non authenticatorum et magnitudinis nuntii, exclusio post PIN erroneos repetitos, et confirmatio ante omnem nexum invitationis applicandum.
- **LUMEN (lux)** — telephonum moderator facem suam micat; aliud telephonum camera posteriore spectat. Cubiculum obscura, 1–3 m, facem ad cameram dirige. Lentum (aliquot secunda) sed per omnem murum strepitus operatur.
- **SONUS (sonus)** — sonitor codicem tonorum ludit, prope ultrasonicum (plerisque adultis inaudibile) vel audibilem; aliud telephonum microphono auscultat. Signa et invitationem centri (inscriptionem et PIN) portat.
- **TACTUS (vibratio)** — motor vibrationis pulsus breves et longos mittit; aliud telephonum in eadem superficie quiescens eos accelerometro sentit. In silentio et tenebris operatur, signa brevia portat.
- **Usus** — Optiones → *Nexus aerii*: auscultatores quos vis accende (camera / microphonum / accelerometrum; telephonum permissionem rogat), deinde in telephono moderatore bullam mittendi preme. Pacta notam authenticationis brevem ex clave retis portant et iterari non possunt.

## 12. Gubernatio spectaculi (1.5)

- **Momentum commune** — textum signi cum `@3.5;` incipe ut 3.5 s ab nunc in omnibus telephonis simul exeat. Telephona horologium cum centro in nexu et omni minuto synchronizant; signum plus quam 10 s serum omittitur potius quam obsoletum exeat.
- **PANIC** — genus signi *PANIC: omnia siste* sonitum, vibrationem, locutionem, effectus sonoros, scraena nigra et colorata, vocationes fictas et signa temporata pendentia silentio redigit. Etiam per AIR operatur.
- **Color** — `#RRGGBB;seconds;pulses per second` scraenum implet. Pulsus ad 2 per secundum limitantur propter auditores photosensibiles; pressio longa in scraeno id claudit.
- **Suffragatio** — `question;option 1;option 2;…` spectatores et actores rogat; quodque telephonum unum suffragium habet (mutabile). *Finire suffragationem* eventum telephono moderatori ostendit. Suffragationes gradus in scripto esse possunt.
- **Traditio** — post quodque signum telephonum moderator *missum ad N ex M telephonis in linea* ostendit. **PTT materiale** — Optiones → *Clavis PTT materialis* bullam auriculorum et volumen sursum in «push‑to‑talk» vertit dum applicatio in prospectu est.

## 13. Media, OSC, prioritas (1.6)

- **Prioritas PA** — dum telephonum moderator (vel actor) omnibus loquitur, omnis alius sonus in telephonis ad 30 % descendit et leniter redit. Optiones → *Prioritas PA* eam exstinguit.
- **Signa media** — in telephono moderatore, tabula Signorum → *Mittere fasciculum…* imaginem, video vel fasciculum sonorum (usque ad 8 MB) eligit et partibus ad telephona selecta mittit; quodque telephonum magnitudinem et summam probationis inspicit et fasciculum laesum ignorat. Deinde genera signorum *Imago in scraeno*, *Video in scraeno* vel *Fragmentum sonorum* utere (textum vacuum relinque ut ultimus fasciculus adhibeatur, vel `code;seconds`). Pressio longa imaginem vel video claudit. Telephona quae postea iunguntur fasciculum non habent: iterum mitte.
- **OSC egrediens** — Optiones → *OSC*: omne signum etiam ut `/cuplaj/cue <to> <kind> <text>` per UDP ad mensam luminum vel sonorum, QLab vel Companion mittitur.
- **OSC ingrediens** — mensa ad telephonum moderatorem `/cuplaj/<hub PIN>/go`, `/panic`, `/stop` vel `/cue <to> <kind> <text>` mittere potest (porta praefinita 8473). PIN in inscriptione sola custodia est: spectaculi rete privatam serva. Ad summum 20 nuntii per secundum accipiuntur.
- **Non inclusa** — iOS (solum Android), fons programmatis, et plus quam canales gregum exstantes.

## 14. Spectaculum sagax (1.7)

- **Zonae** — telephonum in cubiculo pone (vel in sacculo personae tene), Optiones → *Nexus aerii* → *Signum zonae* et tange donec numerum zonae 1–9 ostendat: codicem prope ultrasonicum plerisque inaudibilem omnibus 7 s ludit. Telephona auditorum cum *Auscultare: SONUS* accenso referunt quam zonam audiant; telephonum moderator 📍 iuxta nomen eorum ostendit. Silentium per 30 s significat eos discessisse.
- **Regulae** — telephonum moderator, Optiones → *Regulae*, una per lineam: `zone 3 once > self | text | Welcome, {name}`, `pollwin 1 > all | color | #00ff00;3`, `meter noise 70 > all | blackout | 1;`, `pollwin 2 > all | goto | Ending B`. *self* est persona quae regulam excitavit; `goto` scriptum ad gradum nomine vel numero salit, itaque suffragatio fabulam eligere potest.
- **Mensura multitudinis** — in tabula signorum: *Strepitum* vel *motum* per 5 s in telephonis selectis metire. Quodque telephonum solum numerum 0–100 mittit, numquam sonum. Medium, summum et quot responderint vides, et regulae reagere possunt.
- **Effectus vocis** — in indice moderatoris telephona elige, *Effectus vocis…*: automaton, radiophonum vetus, echo, gravis, acuta, lo‑fi. Effectus in eo telephono ante missionem applicatur, itaque omnes qui audiunt eandem vocem accipiunt.
- **Subtitula et linguae** — genus signi *Subtitulum* magna subtitula ostendit; quodvis signum textuale `en=Hello|ro=Salut|fr=Bonjour` portare potest et quodque telephonum suam linguam utitur (deinde Anglicam, deinde primam). `{name}` et `{number}` fiunt nomen et numerus ipsius telephoni accipientis.

## 15. Instrumenta scaenae (1.8)

- **Luces et musica** — genera signorum *dmx* (`0;1=255,2-4=128;2000` = universum 0, canalis 1 plenus, canales 2–4 dimidii, evanescentia 2 s) et *midi* (`note 60 127`, `cc 7 100`, `pc 5`, `mmc play`) in telephono moderatore operantur: Optiones → *Exitus Art‑Net / DMX* Art‑Net (UDP 6454) ad nodum vel mensam in eadem Wi‑Fi mittit; MIDI ad primum instrumentum MIDI USB/Bluetooth inventum it.
- **Unda** — textum signi cum `~150;` incipe (post quodvis `@3;`) et centrum id telephonis alium post alium ordine numerorum, 150 ms inter se, mittit: undula per cubiculum.
- **Ludus susurrationis** — *Instrumenta spectaculi → Ludus susurrationis*: nuntium et numeros telephonorum ordine scribe; quisque videt quod prior tradidit, mutare potest, et tradit. Telephonum moderator originem et omnem distortionem accipit.
- **Arcanum divisum** — locutio verbum post verbum per telephona dividitur; qui totam locutionem primus dicit (Optiones → *Dic locutionem arcanam*) solvit; telephonum moderator quis sit docetur, et excitator regulae `solved` signum excitare potest (exempli gratia ianua aperitur).
- **Taenia spectri** — ad 60 s microphoni unius telephoni in centro registra et postea cuilibet gregi redde, ut vocem ex nusquam (fons reservatus 253).
- **Luces domus** — genus signi *house*: omnia sistit (ut PANIC), vibrat, scraenum album et nuntium placidum ostendit. **Morse** — genus signi *morse* textum in codice Morse vibrat.
- **Relatio** — *Instrumenta spectaculi → Relatio*: fasciculus Markdown cum summis, per telephonum vocationibus/nuntiis/introitibus zonarum/pila et tota serie temporum, cum quavis applicatione communicatus.
- **Limites et securitas (1.8)** — unda numquam ultra 20 s durat (gradus pro cubiculis magnis minuitur; ad summum 4 undae simul); telephonum ludi susurrationis quod intra 90 s non respondet praetermittitur; arcanum divisum locutionem saltem 2 verborum et 4 litterarum Latinarum vel digitorum requirit (probatio coniecturae maiusculas, accentus et interpunctionem ignorat); una tantum redditio taeniae spectri simul; Morse ad 45 s praeciditur; Art‑Net nihil mittit usque ad primum signum *dmx* (itaque apparatum obscurare non potest eo quod accenditur) et ad 8 universa servat; *dmx* et *midi* solum in telephono moderatore operantur (signa et scripta ibi), non ut actiones regularum.

## 16. Index signorum (omnia genera)

- **Praefixa** — `@3.5;` signum post 3.5 s in omnibus telephonis simul excitat; `~150;` (post `@…;`) id telephonis alium post alium, 150 ms inter se, mittit; `en=Hello|ro=Salut` linguam cuiusque telephoni eligit; `{name}` et `{number}` in quoque telephono substituuntur.
- **`text`** — Textus in scraeno: Textus toto scraeno ostensus
- **`vibrate`** — Vibratio: Duratio in ms (exempli gratia 800)
- **`ring`** — Sonitus: (nullus textus necessarius)
- **`flash`** — Fulgor: Duratio in ms (exempli gratia 1500)
- **`speaker`** — Sonitor: 1 = accensus, 0 = exstinctus
- **`contact`** — Contactum addere: Nomen;numerus (exempli gratia Mother;204455)
- **`era`** — Aetatem mutare: 1985, 1995, 2003, 2025, 2045 vel 2080 (vel index: 1985,2080;4000)
- **`say`** — Vox locuta: Textus pronuntiandus
- **`sound`** — Effectus sonorus: bell, siren, knock, static
- **`blackout`** — Scraenum nigrum: 1;textus vel 0
- **`fakecall`** — Vocatio phantasma: Nomen;numerus;verba pronuntiata
- **`realcall`** — Vocatio telephonica vera (discum aperit): Numerus vocandus, exempli gratia +40721000111
- **`panic`** — PANIC: omnia siste: (nullus textus)
- **`color`** — Color toto scraeno: #RRGGBB;seconds;pulses per second (max 2)
- **`poll`** — Suffragatio (suffragium auditorum): quaestio;optio 1;optio 2;… (2–6 optiones)
- **`pollend`** — Suffragationem finire et eventum ostendere: (nullus textus)
- **`image`** — Imago in scraeno: codex fasciculi;seconds (fasciculum prius mitte; vacuum = ultimus fasciculus)
- **`video`** — Video in scraeno: codex fasciculi;seconds (fasciculum prius mitte; vacuum = ultimus fasciculus)
- **`clip`** — Fragmentum sonorum: codex fasciculi;seconds (fasciculum prius mitte; vacuum = ultimus fasciculus)
- **`caption`** — Subtitulum (in scraeno): textus, vel en=Hello|ro=Salut|fr=Bonjour (quodque telephonum suam linguam ostendit; {name} = nomen telephoni)
- **`dmx`** — Luces: Art‑Net/DMX (telephonum moderatoris): universum;canalis=valor,spatium=valor;evanescentia ms — exempli gratia 0;1=255,2-4=128;2000
- **`midi`** — MIDI exiens (telephonum moderatoris): note 60 127 [ch] · off 60 [ch] · cc 7 100 [ch] · pc 5 [ch] · mmc play|stop|record
- **`morse`** — Codex Morse per vibrationem: textus pulsandus (litterae et digiti; ~ 60 characteres)
- **`house`** — Luces domus (securitas: siste + scraenum album): (optionalis) nuntius in scraeno albo ostensus
- **Excitatores et actiones regularum** — Una regula per lineam: ‹quando› > ‹quis› | ‹genus signi› | ‹textus›. Quando: `zone 3 [once]`, `pollwin 0` (optio victrix, a 0), `meter noise|motion 70` (medium ≥ 70). Quis: all, staff, spectators, actors, self (qui excitavit), num:/id:/grp:. Genus signi `goto` ad gradum scripti nomine vel numero salit. Textus {name} uti potest. Etiam `solved` (arcanum divisum coniectum est).

## 17. Scraena et bullae (exacte ut in applicatione)

- **Voice** — `ANNOUNCEMENT to all the phones` · `TALK TO THE CREW ONLY`
- **Control** — `Number` · `Group` · `Couple 2` · `Uncouple` · `Auto pairs` · `Listen in` · `Mute` · `Forget` · `Log` · `Call` · `Era …` · `Neighbour listening: …` · `Click on lift: …` · `Messages between phones: …` · `Direct calls (P2P): …` · `Send cue` · `Measure noise (5 s)` · `Measure movement (5 s)` · `Voice effect for selected phones…` · `Send a file (image, video, audio) to the selected phones…` · `Show tools: chain, secret, tape, report`
- **Script** — `Add step` · `GO ▶` · `⏮ Start` · `Delete` · `Export` · `Import`
- **Settings (Aa menu)** — `TEXT SIZE` · `Keep the app alive (battery optimisation)` · `🔍 Find and join automatically` · `Find via Bluetooth` · `Find Wi‑Fi Direct` · `Make visible by Bluetooth (5 min)` · `Share invitation for spectators` · `Share invitation for actors` · `VoIP / SIP line…` · `Air links: light, sound, vibration` · `Zone beacon (this phone, speaker): …` · `OSC: lighting / sound desks, QLab…` · `Art‑Net / DMX output (lights)` · `Rules: zone, poll, crowd → cue` · `PA priority: other sounds duck while the control phone speaks` · `Hardware PTT key: on (headset button, volume up)` · `Say the secret phrase` · `Reset the hub's memory (numbers, couplings)` · `About CUPLAJ` · `Exit`
- Optiones Settings et Control etiam statum suum (accensum/exstinctum) ostendunt.

## 18. iPhone et iPad (iOS)

- Applicatio iOS cliens plenus est et spectaculum etiam hospitari (Moderator) potest. Eodem protocollo loquitur, itaque telephona Android et iOS libere miscentur.
- Aedificatio: `ios/` aperi (XcodeGen: `cd ios && xcodegen generate`), turmam subscriptionis in Xcode pone et curre. Nondum est aedificatio App Store vel TestFlight.
- Inclusa: vocationes et linea communis, signa, scriptum, suffragationes, regulae, mensura, media, adlocutio publica, Art‑Net, MIDI, OSC, sonus P2P directus, porta SIP, CUPLAJ‑AIR (lux, sonus, vibratio) et sonus in tergo.
- In iOS impossibilia (nulla API publica): Bluetooth RFCOMM, Wi‑Fi Direct, SMS silens et porta vocationum telephonicarum. Hotspot iPhone vel Wi‑Fi commune utere; signum *vocatio vera* discum aperit.
- Applicationem apertam cum scraeno accenso et telephonum moderatorem connexum tene. Adhuc solum aedificationes simulatoris et probationes automaticae cucurrerunt — **nondum in iPhones veris temptatum**.

---

[← README](../README.md)
