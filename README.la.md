# CUPLAJ

[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · **Latina**

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **Telephonia per lineam communem pro theatro immersivo**

_Versio: 1.10.0 · Ultima renovatio: 2026-11-26_

CUPLAJ classem telephonorum Android communium in centralem telephonicam privatam pro theatro immersivo convertit. Ordinatores et actores cum spectatoribus (et inter se) per Wi‑Fi locale loci colloquuntur — sine nube, sine rationibus, sine publicitate. Eius proprium est *cuplaj*: **linea communis (party line)** telephonorum fixorum ab annis octogesimis usque ad annum circiter 2006, ubi duo conductores unam lineam communicabant, cadentiis diversis sonabant et se invicem audire poterant.

**[APK obtine](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [Pro iPhone/iPad (.ipa) depone](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [Omnes editiones](https://github.com/chiuta/CUPLAJ/releases)**

## Facultates

- **Sex aetates telephonicae** — anni 1985 cum disco rotabili, anni 1995 cum tabula clavium, anni 2003 mobilis (SMS 160), anni 2025 telephonum callidum, anni 2045 vestibilia (vocationes susurratae, concussio ad respondendum), anni 2080 mens communis (sine tabula clavium). Imperium aetatem in vivo mutat, vel *iter per tempus* mittit, quod per omnes transit.
- **Linea communis (cuplaj)** — duo telephona unam lineam communicant; vocatio ad alterum utrumque sonare facit cadentia conductoris vocati; vicinus qui primus receptorium tollit vocationem accipit; receptorio sublato dum vicinus loquitur, audire licet, immo etiam interrumpere.
- **Sine infrastructura** — unum telephonum (imperium) est centrum (hub). Cetera per Wi‑Fi vel per punctum accessus (hotspot) centri coniunguntur; centra sponte inveniuntur; codex cubiculi et PIN ad libitum.
- **Vox** — vocationes verae (8 kHz), annuntiatio publica per push‑to‑talk ab imperio, canalis post scaenam pro manipulo.
- **Signa (cues)** — textus plena scaena, vibratio, sonitus, fulgur, megaphonum, mutatio aetatis, novus contactus, vox locuta (textus‑in‑locutionem localis), effectus sonori, scaena nigra, vocatio phantasmatica.
- **Scriptum** — index signorum cum GO et PLAY (tempore definito), reordinatio, importatio/exportatio ut JSON.
- **Instrumenta imperii** — numeri, greges, copulatio/disiunctio, paria automatica, monitor tacitus, silentium, oblivio, gradus accumulatorum, acta eventuum, status qui reinitia superat, limitatio frequentiae.
- **8 linguae et accessibilitas** — Anglica, Romanica, Francogallica, Italica, Hispanica, Lusitana, Germanica, Hungarica; magnitudo litterarum accommodabilis; responsio ex scaena clausa; in postico perseverat.
- **Interrete et data mobilia (1.1)** — coniunctio per `host` vel `host:port`; clavis retis AES‑128‑GCM ad libitum; compressio G.711 automatica extra rete locale; keepalive.
- **Vocationes P2P directae (1.1)** — sonus de telephono ad telephonum per UDP cum hole punching it, ad relayum centri recurrens; imperium potest id exstinguere, localiter tantum permittere (praeconfiguratum) vel ubique.
- **Porta VoIP / SIP (1.1)** — telephonum imperii apud praebitorem SIP vel PBX se inscribit; manipulus foras vocat numerum `0`+numerus pulsando, vocationes SIP ingredientes numerum internum sonare faciunt.
- **Rete mobilis (1.1)** — porta SMS per SIM telephoni imperii (mittere et accipere), signum *vocatio vera* quod numeratorem aperit, et index Wi‑Fi / mobilis.
- **Plures modi coniungendi (1.2)** — Bluetooth (sine router, circiter 7 telephona), Wi‑Fi Direct (telephonum imperii suam retem Wi‑Fi creat) et inventio mDNS, praeter Wi‑Fi, hotspot, USB tethering, Ethernet et data mobilia.
- **Coniunge et utere (1.3)** — telephonum imperii omnem nexum aptum sponte aperit; cetera telephona tangunt *Inveni et sponte coniungere*, vel tangunt nexum invitationis. Wi‑Fi Aware addit.
- **Munitum et a rete sectum (1.4)** — recognitio contra auditores hostiles cum correctionibus, et CUPLAJ‑AIR: tria protocolla originalia quae signa et invitationes sine ulla rete portant (lucerna → camera, megaphonum → microphonum, vibratio → accelerometrum).
- **Moderatio spectaculi (1.5)** — signa quae uno momento communi accenduntur, signum PANIC, signa colorum plena scaena, suffragationes auditorum, confirmatio traditionis et clavis PTT materialis. Cum Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio et Livecube comparatum in `docs/COMPARISON.md`.
- **Omnia ex comparatione quae in applicationem solum Android sine rete conveniunt (1.6)** — praelatio PA (ducking), OSC ingrediens et egrediens pro mensis luminum et sonorum, et signa imaginum, cinematographorum et fragmentorum sonorum per centrum missa.
- **Spectaculum callidum (1.7)** — zonae quae auditores per sonum sequuntur, regulae («cum quis zonam 3 intrat, mitte ei…»), mensor turbae, effectus vocis, subtituli, textus multilinguis et personalis, ramificatio fabulae.
- **Instrumenta scaenae (1.8)** — lumina Art‑Net/DMX, MIDI, undae signorum, ludus susurrationis, arcanum divisum, taenia phantasmatica, signum securitatis luminum aulae, Morse per vibrationem, relatio post spectaculum.
- **iPhone et iPad** — cliens et hospes (Control) plenus in Swift, idem protocollum atque Android, ut utrumque in uno spectaculo libere misceatur; ex fonte aedificatur per Xcode (`ios/`).

## Initium celere

1. APK ex tabula *Actions* (artefactum `CUPLAJ-apk`) vel ex pagina *Releases* obtine et in omni telephono installa.
2. In telephono imperii hotspot incipe (vel omnia telephona in eodem Wi‑Fi pone).
3. In telephono imperii elige **Control** → *Start the hub*. PIN pro actoribus nota et, si vis, codicem cubiculi.
4. In ceteris telephonis elige **Spectator** vel **Actor**, centrum ex indice elige (vel inscribe eius inscriptionem) et coniunge.
5. Omne telephonum numerum accipit (imperium 100, actores 201…, spectatores 6 digiti). Receptorium tolle et voca.

> Android de applicationibus extra Google Play installatis monere potest (Play Protect): tange More details, deinde Install anyway. Renovationes tantum inter aedificationes eadem clave subscriptas funguntur.

### Initium celere in iPhone et iPad

1. `CUPLAJ-<version>-ios-unsigned.ipa` e pagina *Releases* depone. Non est subscriptum, itaque iOS id directe non aperiet.
2. Id per **AltStore** vel **Sideloadly** installa Apple ID tua utens (ID gratuitum 7 dies durat et 3 applicationes permittit; cum exspiraverit, iterum installa), vel ipse aedifica: `ios/` in Xcode aperi (`xcodegen generate`), turmam tuam elige et curre.
3. In iOS 16 et recentiore *Settings → Privacy & Security → Developer Mode* accende et reinitia. Si iOS dicit developerem non esse fidum, ei fide in *Settings → General → VPN & Device Management*.
4. In primo initio permitte **Local Network** (ad centrum inveniendum), **Microphone** (vocationes) et **Notifications** (admonitiones vocationum ingredientium). Cameram tantum pro signis lucis permitte.
5. Eidem Wi‑Fi atque telephonum imperii coniungere, vel eius hotspot. iPhone quoque imperium esse potest: *Personal Hotspot* accende, elige **Control** → *Start the hub*, et alios ad illud hotspot coniungi sine.
6. Centrum ex indice elige (vel inscribe eius inscriptionem) et coniunge. Applicationem apertam cum scaena accensa serva (*Display & Brightness → Auto‑Lock → Never* pro spectaculo); telephonum imperii connexum ad electricitatem maneat.
7. In iOS non praesto sunt: nexus Bluetooth, Wi‑Fi Direct et porta tacita SMS/vocationum. Applicatio iPhone nondum in telephonis veris probata est.

## Sex aetates

- **1985 · discus rotabilis** — discus rotundus quem vere vertis; impulsus audiuntur; duo sonitus longi.
- **1995 · tabula clavium** — soni DTMF, libellus numerorum, nuntii paginatoris (pager).
- **2003 · mobilis** — nomina in indice contactuum, identificatio vocantis, SMS ad 160 characteres limitata.
- **2025 · telephonum callidum** — homines primum: contactum recentem tange ut voces; species moderna obscura; colloquium usque ad 500 characteres; sonitus mollis marimbae.
- **2045 · vestibilia** — sine tabula clavium, vocas nomen eligendo; sonitus est tictus susurratus vix audibilis; telephonum concute vel scaenam tange ut respondeas vel finias; nuntii susurrati usque ad 200 characteres.
- **2080 · mens communis** — sine receptorio: menti in ambitu te accommodas; pro sonitu tonus lente crescens; cogitationes ad summum 60 characterum.

## Quomodo linea communis operatur

<p align="center"><img src="docs/partyline.svg" width="620" alt="linea communis"></p>

1. Duo telephona ab imperio *copulantur* (vel sponte in paria). Lineam N, loca 1 et 2, communicant.
2. Vocatio ad conductorem 1 utrumque telephonum sonare facit; conductor 1 cadentiam sui numeri audit (unus sonitus longus), conductor 2 alteram (duo sonitus breves).
3. Qui respondet vocationem accipit; alterum telephonum sonare desinit.
4. Dum linea in usu est, vicinus qui receptorium tollit colloquium audit et leve crepitum partes audiunt.
5. Auditor potest *interrumpere* et loqui; vocatio ad telephonum copulatum cuius linea occupata est tonum occupationis accipit.
6. Imperium quamlibet lineam tacite monere potest (sine crepitu).

## Documenta

- [Manuale usoris](docs/GUIDE.md)
- [Protocollum](docs/PROTOCOL.md) *(Anglice)*
- [Recognitio adversaria](docs/AUDIT.md) *(Anglice)*
- [Acta mutationum](CHANGELOG.md) *(Anglice)*
- [Recensio sincera et comparatio](docs/REVIEW.md) *(Anglice)*
- [Pagina praesentationis](https://chiuta.github.io/CUPLAJ/)

## Status sincerus

Logica centri (vocationes, linea communis, permissiones, limites, persistentia) plus quam 250 probationibus automaticis tegitur, quae in JVM currunt. Interfacies usoris Android et via soni contra SDK Android 14 quoad typos probatae sunt, sed **nondum in machinis physicis probatae**; APK a GitHub Actions aedificatur. Cum paucis telephonis ante spectaculum proba. Commercium in rete locali non est cryptatum (PIN et codex cubiculi extraneos honestos arcent, cryptographia non sunt). Retia versionis 1.1 (cryptatio, P2P, SIP, SMS) probationibus centri contra servitorem SIP simulatum teguntur, sed **non** cum operatoribus, NAT vel cartis SIM veris probata sunt. Nexus Bluetooth, Wi‑Fi Direct et mDNS (1.2) eundem stratum transportationis communicant, in JVM cum canalibus simulatis probatum, sed **non** in machinis veris probati; mores inter fabricatores telephonorum differunt. Coniunge et utere (coniunctio automatica, invitationes, Wi‑Fi Aware, 1.3) **non** in machinis probatum est; forma invitationis probationibus JVM tegitur. Correctiones recognitionis 1.4 et codecs AIR probationibus JVM teguntur (strepitus simulatus, deviatio horologii, clavis falsa, interferentia); codex lucernae, camerae, microphoni, megaphoni, motoris et accelerometri **non** in telephonis veris probatus est, et ambitus et celeritas vera different. Facultates 1.5 probationibus JVM teguntur (aestimatio horologii, morae, regulae suffragationum, limites photosensibilitatis); superpositiones scaenae, tractatio clavis aurimorum et vera horologii accuratio in telephonis **non** in machinis probatae sunt. Facultates 1.6 probationibus JVM teguntur (curva ducking, fuzzing et inundatio analyzatoris OSC, integritas translationis fasciculorum et securitas viarum, relayum centri); imaginum, cinematographorum et fragmentorum lusio, selector fasciculorum et dialogi configurationum **non** in machinis probati sunt. Zonae, regulae, mensor, effectus vocis et linguae probationibus JVM teguntur (machina regularum, regulae centri, aggregatio mensoris, filtra vocis ex frequentia mensurata); signa sonora vera intra aedificia, mensurae microphoni et accelerometri et qualitas vocis in telephonis **non** in machinis probata sunt. Signum registratum semel per numerum sequentiae iterum reddi potest, itaque zonae pro atmosphaera sunt, non pro securitate. Fasciculi Art‑Net, evanescentiae DMX, nuntii MIDI, formae Morse, relatio et logica centri pro undis, ludo susurrationis, arcano diviso et relatione probationibus JVM teguntur; taenia phantasmatica, mensae luminum verae et instrumenta MIDI, et omnia in telephonis veris non probata sunt. **iOS:** nucleus Swift in macOS in CI probatur et applicatio pro simulatore aedificatur, sed **non in iPhone veris nec contra praebitorem SIP verum probata est**.

## Aedificatio

JDK 17 requirit. `./gradlew assembleRelease` `app/build/outputs/apk/release/app-release.apk` producit (clave debug subscriptum, directe installabile). Probationes unitatum: `./gradlew test`. Workflow in `.github/workflows` utrumque facit cum instrumentis Node ≥ 24 in Ubuntu 26.04.

## Secretum

Nullae analyticae, nulli servitores, nullae rationes. Sonus et nuntii tantum intra retem tuam localem iter faciunt, inter telephona et centrum. Centrum numeros, greges et copulationes in telephono imperii servat, ne reinitium eos amittat.

## Projectum adiuva

CUPLAJ gratuitum est et trade‑free. Si spectaculum tuum adiuvat, auctori capulum (cafeam) emere potes: <https://buymeacoffee.com/echo.of.the.strings>.

## Licentia

MIT © Alexandru‑Ionuț Chiuță (Alexio).
