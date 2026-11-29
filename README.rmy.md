# CUPLAJ

[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · **Romani čhib** · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **Telefonia pe jekh linia le duje abonentenqiri (party line) vaś o teatro imersivo**

_Versia: 1.10.0 · Ułtimo nevipe: 26 noemvri 2026_

CUPLAJ kerel jekh grupa sasti Android telefonurença jekh privato telefonikani centrala vaś o teatro imersivo. O organizatorura thaj o aktorura vorbin le dikhnençar (thaj maškar pende) pe o lokalno Wi‑Fi le thaneskero — bi cloud, bi kontura, bi reklame. E bari lakri specialitate si o *cuplaj*: e **jekhutni linia** le stabile telefonengiri anda e 1980 dži-k-o 2006, kana duje abonentura ćhidenas jekh linia, bućhardenas pe aver ritmosa thaj šunenas jekh avere.

**[Lele o APK](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [Telećhare vaś iPhone/iPad (.ipa)](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [Sa o releases](https://github.com/chiuta/CUPLAJ/releases)**

## Funkcie

- **Šov telefonikane epoce** — 1985 rotativo, 1995 klaviatura, 2003 mobilo (SMS 160), 2025 smartphone, 2045 wearables (vorbi ćhipotune, ćhin o telefon te lel o telefon), 2080 jekhutni gindo (bi klaviatura). O control ćhinel e epoca ando uso kana kamel, vaj bićhalel jekh *phirimos ando vaxt* so phirel prekal sa.
- **Jekhutni linia (cuplaj)** — duje telefonura ćhidel jekh linia; jekh telefonoskero vićhipe bućhardel e dujen le ritmosa le vićhime abonentoskere; o paśutno so lela pe leskero telefon angluno lel o vićhipe; te ućharesa o telefon dok o paśutno vorbil, šunes thaj šaj ćhines ande.
- **Bi infrastruktura** — jekh telefon (o control) si o hub. Averen ćhidin pe Wi‑Fi vaj pe o hotspot le hubesko; e hubura si arakhle korkoro; opcionalo kodo le odajaqiro thaj PIN.
- **Glaso** — čačipnaske vićhipe (8 kHz), push‑to‑talk publiko sikavipe katar o control, kanalo palal e kulise vaš e ekipa.
- **Cues** — tekst pe sasto ekrano, vibracia, zvonin, blic, zvučniko, ćhimbipe le epocako, neva kontakt, vorbime glasosa (lokalno text‑to‑speech), efekturi zvukosqere, kalo ekrano, vićhipe‑ćhajip (phantom).
- **Script** — lista cues le GO thaj PLAY (le vaxteskero), nevo rendo, import/export ando JSON.
- **Instrumenturi le controlosqe** — numere, grupe, ćhidipe/ćhidipe-na, automatike perechi, ćhipotuni monitorizacia, mute, bistrarel, nivelurĩ le baterijake, jurnalo le eventoskero, stare so ačhol pal o restart, limitarea le ritmosqiri.
- **8 čhiba thaj accesibilitate** — Anglikani, Romanikani (rumunjika), Franćuzikani, Italianikani, Spanjolikani, Portugalikani, Nimćeskani, Ungrikani; bari-ćhoti tekstosqiri; ćhal o vićhipe katar o ćhindo ekrano; bućhal ando fundo.
- **Internet thaj mobilo date (1.1)** — ćhidin pe `host` vaj `host:port`; opcionalo AES‑128‑GCM kheli le rețeaqiri; automatiko G.711 kompresia avri katar e lokalno rețea; keepalive.
- **Direkto P2P vićhipe (1.1)** — o zvuko phirel telefon‑ko‑telefon pe UDP le hole punching, thaj ažutil pale le hub relay; o control šaj ćhivel les avri, numaj‑lokal (anglunipe) vaj sajekh.
- **VoIP / SIP gateway (1.1)** — o telefon control registrinel pe jekh SIP provider vaj PBX; e ekipa ćhinel `0`+numero te vićhil avri, e SIP vićhipe so aven bućhardin jekh internoo numero.
- **Mobilo rețea (1.1)** — SMS gateway prekal e SIM le controlosqiri (bićhalipe thaj lipe), jekh cue *čačuno vićhipe* so putrel o dialer, thaj jekh Wi‑Fi / mobilo indikatoro.
- **Buteder droma te ćhidel pe (1.2)** — Bluetooth (bi router, pashe 7 telefonura), Wi‑Fi Direct (o control telefon kerel peskiri Wi‑Fi rețea) thaj mDNS arakhipe, uso Wi‑Fi, hotspot, USB tethering, Ethernet thaj mobilo date.
- **Plug and play (1.3)** — o control telefon putrel korkoro sa o kolaj droma; averen telefonura ćhinen *Arakh thaj ćhid pe korkoro*, vaj ćhinen jekh invitacia‑link. Del Wi‑Fi Aware.
- **Zorale kerde thaj avri katar e rețea (1.4)** — jekh audit pe o dušmano publiko le zorale kerimasa, thaj CUPLAJ‑AIR: trin originalno protokoli so len cues thaj invitacie bi rețea (lampa → kamera, zvučniko → mikrofono, vibracia → akcelerometro).
- **Show control (1.5)** — cues so kerel pe ando jekh sajekh momento, jekh PANIC cue, cues le ranguristar pe sasto ekrano, sondaje le publikoske, dovada la bićhalipeski thaj jekh hardware PTT klidi. Sar‑kerde le Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio thaj Livecube ando `docs/COMPARISON.md`.
- **Sa katar o sar‑kerdo so lel pe jekh app numaj‑Android, bi internet (1.6)** — PA priorite (ducking), OSC ando thaj avri vaš e mese le luminakere thaj zvukoskere, thaj cues le fotografiensqe, videosqe thaj audio‑klipurenqe bićhalde prekal o hub.
- **Zuralo show (1.7)** — zone so džan palal o publiko le zvukosa, regule («kana jekh avel ande zona 3, bićhal les…»), jekh meter le gomilaqiro, glaso efekturi, subtitrurĩ, buti‑čhibako thaj personalizimo tekst, ćhinipe le istoriake.
- **Instrumenturi pe scena (1.8)** — Art‑Net/DMX lumina, MIDI, valuri le cues, ćhipotuno vaćhipe, ćhido‑ćhipo sikavipe, benda‑stafa (ghost tape), cue le siguranċaqiro le kheresqere luminenqiro, Morse prekal vibracia, raporto palal o show.
- **iPhone thaj iPad** — jekh sasto client thaj host (Control) ando Swift, o ićhi protokolo sar pe Android, ašči duj šaj ćhivde ando jekh show; kerdo katar o source le Xcode ('ios/').

## Sigurno startosi (Quick start)

1. Lel o APK katar o tab *Actions* (artifact `CUPLAJ-apk`) vaj katar e pajina *Releases* thaj instalin les pe sa o telefonura.
2. Pe o control telefon puter o hotspot (vaj ćhiv sa o telefonura pe jekh Wi‑Fi).
3. Pe o control telefon alosar **Control** → *Start the hub*. Ćhin o PIN vaš e aktorura thaj, opcionalo, jekh kodo le odajaqiro.
4. Pe averen telefonura alosar **Spectator** vaj **Actor**, alosar o hub katar e lista (vaj ćhin leskiri adresa), thaj ćhid pe.
5. Sa telefon lel jekh numero (control 100, aktorura 201…, dikhne 6 cifre). Ućhar o telefon thaj vićhil.

> Android šaj te phenel dukh vaš e aplikacie instalime avri katar Google Play (Play Protect): ćhin pe More details, pale Install anyway. O nevipe bućhal numaj maškar builds ćhindine le ićhi klidesa.

### Sigurno startosi pe iPhone thaj iPad

1. Telećhar `CUPLAJ-<version>-ios-unsigned.ipa` katar e pajina *Releases*. Si bi ćhindo, ašči iOS na putrel les direkto.
2. Instalin les le **AltStore** vaj **Sideloadly** le Apple ID‑osa (jekh bi‑love ID ačhol 7 dive thaj ćhal 3 aplikacie; instalin pale kana nakhel), vaj ćhin les korkoro: putar `ios/` ando Xcode (`xcodegen generate`), alosar tiro team thaj starti.
3. Pe iOS 16 thaj nevo ćhiv *Settings → Privacy & Security → Developer Mode* thaj restartin. Te phenel o iOS kaj o developeri na si pačivalo, pačiv les ando *Settings → General → VPN & Device Management*.
4. Pe o angluno starti muk **Local Network** (te arakhel o hub), **Microphone** (vićhipe) thaj **Notifications** (alarme le avale vićhipenqe). Muk e kamera numaj vaš e cues le luminake.
5. Ćhid pe ando ićhi Wi‑Fi sar o control telefon, vaj pe leskoro hotspot. Jekh iPhone šaj te avel sa control: ćhiv *Personal Hotspot*, alosar **Control** → *Start the hub*, thaj ćhuv averen te ćhiden pe ando kova hotspot.
6. Alosar o hub katar e lista (vaj ćhin leskiri adresa) thaj ćhid pe. Ćhuv e app putardi le ekranosa ućharde (*Display & Brightness → Auto‑Lock → Never* vaš o show); o control telefon trobul te avel ćhidino ande kurenta.
7. Na si pe iOS: Bluetooth ćhidipe, Wi‑Fi Direct thaj o ćhipotuno SMS/vićhipe gateway. E iPhone app na sas probime ćhoti pe čačipnaske telefonura.

## E šov epoce

- **1985 · rotativo** — jekh kruglo dial so čačes ćhines; o pulsure si šunde; duj lunge zvonipe.
- **1995 · klaviatura** — DTMF tonuri, notebook le numerenqiro, mesajura le pagerosqere.
- **2003 · mobilo** — nava ando kontakt‑lista, caller ID, SMS ćhido pe 160 semne.
- **2025 · smartphone** — o manuśa angluno: ćhin pe jekh nevo kontakt te vićhil; moderno kalo dikhipe; chat dži‑k‑o 500 semne; jekh nežno marimba zvonipe.
- **2045 · wearables** — bi klaviatura, vićhis alosarindoi jekh nav; o zvonipe si jekh pačal šundino ćhipotuno tik; ćhin o telefon vaj ćhin pe o ekrano te ćhal vaj te mukhel; ćhipotune mesajura dži‑k‑o 200 semne.
- **2080 · jekhutni gindo** — bi telefon: ćhidesa pe jekh gindo andi dur; jekh zuralo‑bajo ćhinipe pal o zvonipe; gindura dži‑k‑o 60 semne maksimum.

## Sar bućhal e jekhutni linia

<p align="center"><img src="docs/partyline.svg" width="620" alt="jekhutni linia"></p>

1. Duje telefonura si *ćhidine* katar o control (vaj korkoro ando perechi). Ćhiden e linia N, slotura 1 thaj 2.
2. Jekh vićhipe le abonentoske 1 bućhardel e dujen telefonuren; o abonento 1 šunel o ritmo peskere numeroskero (jekh lungo zvonipe), o abonento 2 šunel o aver (duj ćhote zvonipe).
3. Kon ćhal lel o vićhipe; o aver telefon ačhel te zvonil.
4. Sar e linia si ande bućhi, o paśutno so ućharel o telefon šunel e vorba thaj e perechi šunen jekh nežno klik.
5. Jekh šunutno šaj te *ćhinel ande* thaj te vorbil; jekh vićhipe pe jekh ćhidino telefon le zaposlime linia lel o zaposlimo tonu.
6. O control šaj te dikhel sa linia ćhipotune (bi klik).

## Dokumentacia

- [Ghid le userosqiro](docs/GUIDE.md)
- [Protokolo](docs/PROTOCOL.md) *(ando anglikani)*
- [Adversariko audit](docs/AUDIT.md) *(ando anglikani)*
- [Changelog](CHANGELOG.md) *(ando anglikani)*
- [Čačuno dikhipe thaj sar‑kerdo](docs/REVIEW.md) *(ando anglikani)*
- [Sajto le prezentaciaqiro](https://chiuta.github.io/CUPLAJ/)

## Čačuno status

E logika le hubesqiri (vićhipe, jekhutni linia, permisie, limitura, ćhidipe) si pokrime katar buteder sar 250 automatike kontrole so bućhan pe JVM. O Android interfejso thaj o audio drom sas kontrolime le tipurenqe ka Android 14 SDK, ali **ćhi probime pe fizike aparaturi**; o APK si kerdo katar GitHub Actions. Probin le jekh ćhoti numera telefonurença angle jekh show. O trafiko pe e lokalno rețea na si šifrimo (o PIN thaj o kodo le odajaqiro ćhinen avri e čačune strainura, na si kriptografia). E version 1.1 rețea (šifrimo, P2P, SIP, SMS) si pokrimi katar hub teste kontra jekh simulimo SIP server, ali **na** sas probime pe čačune operatorura, NAT‑ura vaj SIM kartiji. O Bluetooth, Wi‑Fi Direct thaj mDNS ćhidipe (1.2) ćhiden o ićhi transport nivelo, probime pe JVM le simulime kanalosa, ali **na** pe čačune aparaturi; o ćhipo ćhal ćhinel katar o kerno le telefonosqiro. Plug and play (auto‑join, invitacie, Wi‑Fi Aware, 1.3) **na** si probimo pe aparaturi; o formato le invitaciaqiro si pokrimo katar JVM teste. O 1.4 audit korekcie thaj o AIR codec‑ura si pokrime katar JVM teste (simulimo zvuko, drift le kasoskero, falš kheli, interferenca); o kodo le lampake, kamerake, mikrofonosko, zvučniko, motoreskero thaj akcelerometrosko **na** si probimo pe čačune telefonura, thaj e čačuni dur thaj sigo ka ovel aver. O 1.5 funkcie si pokrime katar JVM teste (estimacia le kasoskeri, ćhidipe, regule le sondajenqiri, limitura vaš e fotosensibilno); e ekranoskere overlay‑ura, o headset‑klidi thaj e čačuni akurateća le kasoskeri pe telefonura **na** si probime pe aparaturi. O 1.6 funkcie si pokrime katar JVM teste (ducking kriva, OSC parser fuzzing thaj flooding, integriteta le file transferoskiri thaj siguranċa le dromenqiri, hub relay); o ćhelipe le fotografiengo, videoske thaj klipurenqo, o file picker thaj o dialogura le setarimasqe **na** si probime pe aparaturi. Zone, regule, meter, glaso efekturi thaj čhibi si pokrime katar JVM teste (rule engine, hub regule, meter agregacia, glaso filtreni merime le frekvencasa); e čačune zvučne beacon andar o kher, o mikrofono thaj akcelerometro merimata thaj e kvalitata le glasosqiri pe telefonura **na** si probime pe aparaturi. Jekh zapisimo beacon šaj te ćhelel pale jekh drom pe sekvenca numero, ašči e zone si vaš e atmosfera, na vaš siguranċa. Art‑Net pakete, DMX fade‑ura, MIDI mesajura, Morse ćhipura, o raporto thaj e hub logika vaš valuri, ćhipotuno vaćhipe, ćhido‑ćhipo sikavipe thaj raporto si pokrime katar JVM teste; e benda‑stafa, čačune luminake mese thaj MIDI aparaturi, thaj sa pe čačune telefonura na si probime. **iOS:** o Swift core si probimo pe macOS ando CI thaj e app kerdel pe simulatoro, ali **na sas probime pe čačune iPhone‑ura vaj kontra jekh čačuno SIP provider**.

## Build

Trubul JDK 17. `./gradlew assembleRelease` kerel `app/build/outputs/apk/release/app-release.apk` (ćhindo le debug klidesa, instalimo direkto). Unit teste: `./gradlew test`. O workflow ando `.github/workflows` kerel sa duj le Node ≥ 24 tooling pe Ubuntu 26.04.

## Privatnost

Bi analitika, bi serveri, bi kontura. O zvuko thaj e mesajura phiren numaj andi tiri lokalno rețea, maškar o telefonura thaj o hub. O hub ćhal e numera, grupe thaj ćhidipe pe o control telefon, ašči jekh restart na nasulil len.

## Ćhid o projekto

CUPLAJ si bi‑love thaj trade‑free. Te ažutil ćhiro show, šaj kines e autoroske jekh kafa: <https://buymeacoffee.com/echo.of.the.strings>.

## Licenca

MIT © Alexandru‑Ionuț Chiuță (Alexio).
