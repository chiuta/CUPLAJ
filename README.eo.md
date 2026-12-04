# CUPLAJ

[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · **Esperanto** · [Latina](README.la.md)

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **Telefonado per komuna linio por mergiga teatro**

_Versio: 1.10.0 · Lasta ĝisdatigo: 2026-11-26_

CUPLAJ ŝanĝas aron de ordinaraj Android-telefonoj en privatan telefonan centralon por mergiga teatro. Organizantoj kaj aktoroj parolas kun spektantoj (kaj inter si) per la loka Wi‑Fi de la loko — sen nubo, sen kontoj, sen reklamoj. Ĝia karakteriza trajto estas la *cuplaj*: la komuna **linio (party line)** de fiksaj telefonoj de la 1980-aj jaroj ĝis proksimume 2006, kie du abonantoj dividis unu linion, sonoris per malsamaj ritmoj kaj povis aŭskulti unu la alian.

**[Akiru la APK](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [Elŝutu por iPhone/iPad (.ipa)](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [Ĉiuj eldonoj](https://github.com/chiuta/CUPLAJ/releases)**

## Trajtoj

- **Ses telefonaj epokoj** — 1985 diskhava, 1995 klavara, 2003 poŝtelefona (SMS 160), 2025 saĝtelefona, 2045 portebla (flustritaj vokoj, skuo por respondi), 2080 komuna menso (sen klavaro). La kontrolo ŝanĝas la epokon rekte, aŭ sendas *tempvojaĝon*, kiu trairas ilin ĉiujn.
- **Komuna linio (cuplaj)** — du telefonoj dividas unu linion; voko al unu sonorigas ambaŭ per la ritmo de la vokata abonanto; la najbaro, kiu unue levas la aŭskultilon, prenas la vokon; levi la aŭskultilon dum voko de najbaro ebligas aŭskulti kaj eĉ interrompi.
- **Sen infrastrukturo** — unu telefono (la kontrolo) estas la nabo (hub). La aliaj aliĝas per Wi‑Fi aŭ per la retpunkto (hotspot) de la nabo; naboj troviĝas aŭtomate; nedevigaj ĉambra kodo kaj PIN.
- **Voĉo** — veraj vokoj (8 kHz), publika anonco per push‑to‑talk el la kontrolo, malantaŭscena kanalo por la teamo.
- **Signaloj (cues)** — plenekrana teksto, vibrado, sonorado, fulmo, laŭtparolilo, epoka ŝanĝo, nova kontakto, parolata voĉo (loka teksto‑al‑parolo), sonefektoj, nigra ekrano, fantoma voko.
- **Scenaro** — signal-listo kun GO kaj PLAY (tempigita), reordigo, importo/eksporto kiel JSON.
- **Kontrolaj iloj** — numeroj, grupoj, kunligo/malkunligo, aŭtomataj paroj, silenta monitorado, silentigo, forgeso, bateriaj niveloj, okazaĵ-protokolo, stato postvivanta restartojn, rapidlimigo.
- **8 lingvoj kaj alirebleco** — angla, rumana, franca, itala, hispana, portugala, germana, hungara; alĝustigebla tekstogrando; respondo el la ŝlosita ekrano; daŭre funkcias en la fono.
- **Interreto kaj poŝtelefona datumtrafiko (1.1)** — konekto per `host` aŭ `host:port`; nedevigita AES‑128‑GCM reta ŝlosilo; aŭtomata G.711-kunpremo ekster la loka reto; keepalive.
- **Rektaj P2P-vokoj (1.1)** — sono iras de telefono al telefono per UDP kun hole punching, kun retiro al la relajso de la nabo; la kontrolo povas malŝalti ĝin, limigi al loka (apriore) aŭ permesi ĉie.
- **VoIP / SIP-kluzo (1.1)** — la kontrola telefono registriĝas ĉe SIP-provizanto aŭ PBX; la teamo vokas eksteren per `0`+numero, envenantaj SIP-vokoj sonorigas internan numeron.
- **Poŝtelefona reto (1.1)** — SMS-kluzo tra la SIM de la kontrola telefono (sendi kaj ricevi), signalo *vera voko*, kiu malfermas la numerumilon, kaj indikilo Wi‑Fi / poŝtelefona.
- **Pli da konekt-manieroj (1.2)** — Bluetooth (sen enkursigilo, ĉirkaŭ 7 telefonoj), Wi‑Fi Direct (la kontrola telefono kreas propran Wi‑Fi-reton) kaj mDNS-malkovro, aldone al Wi‑Fi, retpunkto, USB-tethering, Ethernet kaj poŝtelefona datumtrafiko.
- **Konekti kaj uzi (1.3)** — la kontrola telefono mem malfermas ĉiun taŭgan ligon; la aliaj telefonoj tuŝas *Trovi kaj aliĝi aŭtomate*, aŭ tuŝas invitan ligilon. Aldonas Wi‑Fi Aware.
- **Firmigita kaj apartigita de la reto (1.4)** — revizio kun malamika publiko kun korektoj, kaj CUPLAJ‑AIR: tri originalaj protokoloj, kiuj portas signalojn kaj invitojn sen ia reto (poŝlampo → kamerao, laŭtparolilo → mikrofono, vibrado → akcelometro).
- **Spektakla kontrolo (1.5)** — signaloj, kiuj ekfunkcias en unu komuna momento, signalo PANIC, plenekranaj kolorsignaloj, publikaj enketoj, liverkonfirmo kaj aparata PTT-klavo. Komparita kun Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio kaj Livecube en `docs/COMPARISON.md`.
- **Ĉio el la komparo, kio taŭgas por sole-Android senreta apo (1.6)** — PA-prioritato (ducking), OSC enen kaj eksteren por lumaj kaj sonaj pupitroj, kaj bildaj, videaj kaj sonklipaj signaloj senditaj tra la nabo.
- **Saĝa spektaklo (1.7)** — zonoj, kiuj sekvas la publikon per sono, reguloj («kiam iu envenas en zonon 3, sendu al ŝi/li…»), amasmezurilo, voĉefektoj, subtekstoj, plurlingva kaj personecigita teksto, rakonta disbranĉiĝo.
- **Scenejaj iloj (1.8)** — Art‑Net/DMX-lumoj, MIDI, signal-ondoj, flustra ludo, dividita sekreto, fantoma bendo, sekureca signalo de salonlumoj, Morso per vibrado, postspektakla raporto.
- **iPhone kaj iPad** — plena kliento kaj gastiganto (Control) en Swift, sama protokolo kiel Android, tiel ke ambaŭ miksiĝas libere en unu spektaklo; konstruebla el fontkodo per Xcode (`ios/`).

## Rapida komenco

1. Akiru la APK el la langeto *Actions* (artefakto `CUPLAJ-apk`) aŭ el la paĝo *Releases* kaj instalu ĝin sur ĉiu telefono.
2. Sur la kontrola telefono, startigu la retpunkton (aŭ metu ĉiujn telefonojn sur la saman Wi‑Fi).
3. Sur la kontrola telefono elektu **Control** → *Start the hub*. Notu la PIN por la aktoroj kaj, laŭvole, ĉambran kodon.
4. Sur la aliaj telefonoj elektu **Spectator** aŭ **Actor**, elektu la nabon el la listo (aŭ tajpu ĝian adreson) kaj konektiĝu.
5. Ĉiu telefono ricevas numeron (kontrolo 100, aktoroj 201…, spektantoj 6 ciferoj). Levu la aŭskultilon kaj vokiu.

> Android povas averti pri aplikaĵoj instalitaj ekster Google Play (Play Protect): tuŝu More details, poste Install anyway. Ĝisdatigoj funkcias nur inter konstruoj subskribitaj per la sama ŝlosilo.

### Rapida komenco sur iPhone kaj iPad

1. Elŝutu `CUPLAJ-<version>-ios-unsigned.ipa` el la paĝo *Releases*. Ĝi estas nesubskribita, do iOS ne malfermos ĝin rekte.
2. Instalu ĝin per **AltStore** aŭ **Sideloadly** uzante vian Apple ID (senpaga ID daŭras 7 tagojn kaj permesas 3 aplikaĵojn; reinstalu kiam ĝi eksvalidiĝas), aŭ konstruu mem: malfermu `ios/` en Xcode (`xcodegen generate`), elektu vian teamon kaj lanĉu.
3. Sur iOS 16 kaj pli nova ŝaltu *Settings → Privacy & Security → Developer Mode* kaj restartu. Se iOS diras, ke la programisto ne estas fidata, fidu ĝin en *Settings → General → VPN & Device Management*.
4. Ĉe la unua lanĉo permesu **Local Network** (por trovi la nabon), **Microphone** (vokoj) kaj **Notifications** (alarmoj pri envenantaj vokoj). Permesu la kameraon nur por lumsignaloj.
5. Aliĝu al la sama Wi‑Fi kiel la kontrola telefono, aŭ al ĝia retpunkto. iPhone ankaŭ povas esti la kontrolo: ŝaltu *Personal Hotspot*, elektu **Control** → *Start the hub*, kaj lasu la aliajn aliĝi al tiu retpunkto.
6. Elektu la nabon el la listo (aŭ tajpu ĝian adreson) kaj konektiĝu. Tenu la aplikaĵon malfermita kun ŝaltita ekrano (*Display & Brightness → Auto‑Lock → Never* por la spektaklo); la kontrola telefono restu ŝargata.
7. Ne haveblaj sur iOS: Bluetooth-ligo, Wi‑Fi Direct kaj la silenta SMS/voka kluzo. La iPhone-apo ankoraŭ ne estis provita sur realaj telefonoj.

## La ses epokoj

- **1985 · diskhava** — ronda disko, kiun vi vere turnas; la pulsoj estas aŭdeblaj; du longaj sonoroj.
- **1995 · klavara** — DTMF-tonoj, numera kajero, vokilaj mesaĝoj.
- **2003 · poŝtelefona** — nomoj en la kontaktlisto, vokanto-identigo, SMS limigita al 160 signoj.
- **2025 · saĝtelefona** — homoj unue: tuŝu lastatempan kontakton por voki; moderna malhela aspekto; babilo ĝis 500 signoj; milda marimba-sonoro.
- **2045 · portebla** — sen klavaro, vi vokas elektante nomon; la sonoro estas apenaŭ aŭdebla flustra tiko; skuu la telefonon aŭ tuŝu la ekranon por respondi aŭ fini; flustraj mesaĝoj ĝis 200 signoj.
- **2080 · komuna menso** — sen aŭskultilo: vi agordiĝas al menso en atingo; malrapide kreskanta tono anstataŭ sonoro; pensoj de maksimume 60 signoj.

## Kiel funkcias la komuna linio

<p align="center"><img src="docs/partyline.svg" width="620" alt="komuna linio"></p>

1. Du telefonoj estas *kunligitaj* de la kontrolo (aŭ aŭtomate en paroj). Ili dividas linion N, lokojn 1 kaj 2.
2. Voko al abonanto 1 sonorigas ambaŭ telefonojn; abonanto 1 aŭdas la ritmon de sia propra numero (unu longa sonoro), abonanto 2 aŭdas la alian (du mallongaj sonoroj).
3. Kiu respondas, prenas la vokon; la alia telefono ĉesas sonori.
4. Dum la linio estas uzata, la najbaro, kiu levas la aŭskultilon, aŭdas la konversacion kaj malforta klako aŭdiĝas al la partioj.
5. Aŭskultanto povas *interrompi* kaj paroli; voko al kunligita telefono, kies linio estas okupita, ricevas la okupitan tonon.
6. La kontrolo povas silente monitori ajnan linion (sen klako).

## Dokumentaro

- [Uzantogvidilo](docs/GUIDE.md)
- [Protokolo](docs/PROTOCOL.md) *(angle)*
- [Malamika revizio](docs/AUDIT.md) *(angle)*
- [Ŝanĝprotokolo](CHANGELOG.md) *(angle)*
- [Honesta recenzo kaj komparo](docs/REVIEW.md) *(angle)*
- [Prezenta retejo](https://chiuta.github.io/CUPLAJ/)

## Honesta stato

La logiko de la nabo (vokoj, komuna linio, permesoj, limoj, daŭrigo) estas kovrita de pli ol 250 aŭtomataj kontroloj, kiuj funkcias sur JVM. La Android-uzantinterfaco kaj la sonvojo estis tip-kontrolitaj kontraŭ la Android 14 SDK, sed **ankoraŭ ne testitaj sur fizikaj aparatoj**; la APK estas konstruata de GitHub Actions. Testu per kelkaj telefonoj antaŭ spektaklo. Trafiko en la loka reto ne estas ĉifrita (la PIN kaj la ĉambra kodo ekstere tenas honestajn fremdulojn, ili ne estas kriptografio). La retaj trajtoj de versio 1.1 (ĉifrado, P2P, SIP, SMS) estas kovritaj de naboj-testoj kontraŭ simulita SIP-servilo, sed **ne** estis provitaj kun realaj operatoroj, NAT-oj aŭ SIM-kartoj. La ligoj Bluetooth, Wi‑Fi Direct kaj mDNS (1.2) uzas la saman transportan tavolon, testitan sur JVM per simulitaj kanaloj, sed **ne** estis provitaj sur realaj aparatoj; la konduto diferencas inter telefonfabrikantoj. Konekti kaj uzi (aŭtomata aliĝo, invitoj, Wi‑Fi Aware, 1.3) **ne** estas testita sur aparatoj; la invita formato estas kovrita de JVM-testoj. La revizio-korektoj de 1.4 kaj la AIR-kodekoj estas kovritaj de JVM-testoj (simulita bruo, horloĝa drifto, malĝusta ŝlosilo, interfero); la kodo pri poŝlampo, kamerao, mikrofono, laŭtparolilo, motoro kaj akcelometro **ne** estas testita sur realaj telefonoj, kaj reala atingo kaj rapido diferencos. La trajtoj de 1.5 estas kovritaj de JVM-testoj (horloĝa taksado, prokrastoj, reguloj de enketoj, fotosentemaj limoj); la ekranaj surmetoj, la mastrumado de kapaŭskultila butono kaj la reala horloĝa precizeco sur telefonoj **ne** estas testitaj sur aparatoj. La trajtoj de 1.6 estas kovritaj de JVM-testoj (ducking-kurbo, fuzzing kaj inundado de la OSC-analizilo, integreco de dosiertransigo kaj vojsekureco, nabo-relajso); ludado de bildoj, videoj kaj klipoj, la dosierelektilo kaj la agordaj dialogoj **ne** estas testitaj sur aparatoj. Zonoj, reguloj, mezurilo, voĉefektoj kaj lingvoj estas kovritaj de JVM-testoj (regul-motoro, nabo-reguloj, mezurila agregado, voĉfiltriloj mezuritaj laŭ frekvenco); realaj sonbalizoj endome, la mezuradoj de mikrofono kaj akcelometro kaj la voĉa kvalito sur telefonoj **ne** estas testitaj sur aparatoj. Registrita balizo povas esti reludata unufoje por ĉiu sinsekva numero, do zonoj servas por etoso, ne por sekureco. Art‑Net-pakaĵoj, DMX-paliĝoj, MIDI-mesaĝoj, Morso-ŝablonoj, la raporto kaj la logiko de la nabo pri ondoj, flustra ludo, dividita sekreto kaj raporto estas kovritaj de JVM-testoj; la fantoma bendo, realaj lumpupitroj kaj MIDI-aparatoj, kaj ĉio sur realaj telefonoj ne estas testitaj. **iOS:** la Swift-kerno estas testita sur macOS en CI kaj la apo konstruiĝas por la simulilo, sed ĝi **ne estis provita sur realaj iPhone-oj nek kontraŭ reala SIP-provizanto**.

## Konstruo

Postulas JDK 17. `./gradlew assembleRelease` produktas `app/build/outputs/apk/release/app-release.apk` (subskribita per la debug-ŝlosilo, rekte instalebla). Unuotestoj: `./gradlew test`. La workflow en `.github/workflows` faras ambaŭ per iloj de Node ≥ 24 sur Ubuntu 26.04.

## Privateco

Neniu analizado, neniuj serviloj, neniuj kontoj. Sono kaj mesaĝoj vojaĝas nur ene de via loka reto, inter la telefonoj kaj la nabo. La nabo konservas numerojn, grupojn kaj kunligojn sur la kontrola telefono, por ke restarto ne perdu ilin.

## Subtenu la projekton

CUPLAJ estas senpaga kaj trade‑free. Se ĝi helpas vian spektaklon, vi povas aĉeti kafon al la aŭtoro: <https://buymeacoffee.com/echo.of.the.strings>.

## Licenco

MIT © Alexandru‑Ionuț Chiuță (Alexio).
