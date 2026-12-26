# Changelog

Documentation: this changelog, PROTOCOL, AUDIT, COMPARISON and REVIEW are English only; README, the user guide and the presentation page are in 8 languages.

## 1.15.0 — 2026‑12‑26

* **Nou (Android)**: buton „Caută versiune nouă” în „Despre CUPLAJ”. Doar la apăsare cere de la `api.github.com` lista de lansări (inclusiv prerelease); GitHub vede adresa IP. Spune că aveți cea mai nouă versiune, că există o versiune nouă (cu adresa paginii) sau de ce nu a reușit; un al doilea buton deschide pagina. Nu descarcă și nu instalează nimic.
* 8 șiruri noi în 8 limbi; secțiunea de confidențialitate din README și din pagină spune acest lucru; teste `UpdateTest` (date fixe, fără rețea).
* iPhone nu are încă butonul.

## 1.14.1 — 2026‑12‑11

Adversarial audit of the new code (hub, protocol, clients):

* **Fixed**: a switchboard request nobody answers now closes with *busy* after 60 s instead of leaving the caller on ringback for ever (e.g. when the only staff phone drops).
* **Fixed**: simulated phones that left stayed in the subscriber list; the hub now removes them 15 s after they disconnect. Stopping and starting the phantom audience quickly could leave old simulated phones running; each start now has its own generation.
* **Fixed**: the ring orchestra and its clients trusted the numbers in `orch`; a hub sending huge durations could have exhausted memory. Clients now clamp frequency (50–4000 Hz), length (20–2000 ms), delay (70 s) and note count (32).
* **Fixed**: a message in a bottle marked the sender as having sent one even when the 200-bottle limit rejected it.
* **Added**: a one-time notice on a spectator's or actor's first connection that the team can listen to calls, may record them and may play sounds into the receiver (8 languages, Android and iPhone).
* Checked, no change needed: every new control message is staff-only or harmless for a spectator (`myera`, `socket`); per-peer flood limits already cover them (40 JSON messages and 90 audio frames per second); the `cuplaj://socket/` link asks for confirmation.
* Still open: bottle texts are shown to other spectators unmoderated (the control can clear them before release); the notice is shown once per install, not once per show.

## 1.14.0 — 2026‑12‑11

Fourth batch of ideas from the December review:

* **Switchboard (1935)**: when the control turns it on, a spectator's call is not connected at once; the caller hears ringback while every staff phone gets a request (`opreq`) and an operator patches it or refuses it (*busy*). A request whose caller hangs up disappears. Android control and iPhone control.
* **Telephone sockets**: the control maps socket ids to numbers (`bar; 101`); an NFC tag or QR code holding `cuplaj://socket/bar` makes the phone ask *Call from socket bar?* and dial the number after a tap on OK. The confirmation is deliberate: a web page can open the same link. Android reads the link; iPhone has the hub side only.
* **Phantom audience (Android control)**: 10, 25 or 50 simulated spectators join the hub on the control phone, call each other, answer, hang up, vote in polls, change zone and send silent audio, for rehearsals and load tests. They are real connections, so they count in the peer list and in the show log.
* **Messages read aloud (Android)**: a button on the phone tab; received texts are spoken by the system voice, for blind and low-vision spectators. It is not live captioning of calls; that needs a speech-recognition engine and is not done.
* 15 new strings in 8 languages; tests: Kotlin `runOp` (also starts 8 phantoms), Swift `testSwitchboardAndSockets`.
* Not done yet: 2 hot standby hub, 3 browser client without installation, 4 timeline editor, 16 ultrasound handover, live captions, voice version of the message in a bottle.

## 1.13.0 — 2026‑12‑11

Third batch of ideas from the December review, on Android and iPhone:

* **Ring orchestra**: the control types a melody (`C4 E4 G4 - C5`, `-` is a rest, octaves 2–7, at most 32 notes); the hub deals the notes out to the spectator and actor phones in number order, and each phone plays only its own notes at the right moment, so the tune exists only when the room is together.
* **Calls across time**: phones report their era; when the control turns this on and two callers belong to different kinds of era (rotary, keypad, mobile, smartphone, wearable, shared mind), the line gets noise level 2 for the length of the call and each side is told how many years apart the other is. Noise goes back to its previous level at hangup.
* 5 new strings in 8 languages; tests: Kotlin `runOrch`, Swift `testOrchestraAndTimeGap`.
* Not done yet from the review: ultrasound handover between two phones (16), call delay and voice filter between eras (13 only adds noise), and ideas 1–5, 14, 20.
* Not tested on real devices: how tightly the phones keep time in the orchestra (it relies on the network delay being small and equal).

## 1.12.0 — 2026‑12‑11

Second batch of ideas from the December review, on Android and iPhone:

* **Coin telephone**: when the control turns it on, every spectator starts with a few tokens; a call that connects costs the caller one, a refused call shows *no tokens left*; a first vote in a poll and each newly entered zone earn one (20 at most); the control can give or take tokens. Staff call for free.
* **Special services**: short numbers (2–5 digits) answered by a robot, defined by the control as `number; name; spoken text`, with `{time}`, `{name}` and `{number}`; the caller's phone speaks the text with the system voice. Example: `958; Speaking clock; The time is {time}.` Kept in the hub's saved state.
* **Crossed lines**: the control crosses two phones; while both are in separate calls, each call is heard faintly (22 % volume) and on and off (3 s in every 7) inside the other. Calls of crossed phones are routed through the hub (no direct P2P). On iPhone the control can only untangle; crossing two chosen phones is in the Android control only.
* **Breathing room**: the control phone measures the room's noise or movement every 8 s and sets the spectators' screen colour brightness from the average.
* 19 new strings in 8 languages; tests: Kotlin `runCoins`, Swift `testCoinsServicesCrossedLines`.
* Not tested on real devices: in particular how crossed lines and the spoken services sound, and whether an 8 s rhythm feels right for the breathing room.

## 1.11.0 — 2026‑12‑11

First batch of ideas from the December review (`docs/RECENZIE.ro.md`, in Romanian), on Android and iPhone:

* **State of the line**: the control sets *all circuits busy* (0–100 % of spectator calls get a busy tone and a notice), **crackle** on chosen phones (levels 0–3) and can **cut** a call (`ended` with `why: dropped`).
* **Party‑line neighbour**: while the neighbour talks, a phone on the same line can **tap the hook** (the callers hear two clicks and see the request, at most once per 3 s); the caller can **give up the line**. The hub counts listening, knocking and yielding per phone (shown to the control) and two new rule triggers, `knock` and `listen`, react to them.
* **Eavesdropping trace**: the control's discreet listening can leave a click of adjustable strength (0 = none, as before; 1–3).
* **Wrong number**: the control joins two free spectators (any two, same zone, different zones, or two selected ones); both phones ring and the call connects when both have answered.
* **Telephone bill**: on request every phone receives its own list of calls (made, received, missed, listened in), total talk time and neighbour statistics, as shareable text.
* **Message in a bottle** (text, 200 characters, one per spectator per performance): the control asks for messages, *seals* the performance, and at a later performance delivers the old messages to the new audience. They are kept in the hub's saved state.
* iPhone: translated strings with positional placeholders (`%1$s`, `%2$d`) were shown unformatted; the formatter now handles them. Found while porting, never seen on a device because the iPhone app has not run on one.
* 39 new strings in 8 languages; new protocol messages in `docs/PROTOCOL.md`; new tests (Kotlin `runLine`, Swift `testLineFeatures`); the era tests now also run under JUnit.
* Not tested on real devices. Not done from the review: phantom audience, shadow hub, browser client, timeline editor, switchboard era, crossed lines, special services, coin phone, calls across time, NFC sockets, ringtone orchestra, handset touch, breathing room, captions; the voice version of the bottle.

## 1.10.0 — 2026‑11‑26

* **Three new telephone eras on Android and iPhone**, picked on the start screen or switched live by the control:
  * **2025 · smartphone**: contacts first (tap to call), modern dark look, chat up to 500 characters, soft marimba ring.
  * **2045 · wearables**: no keypad, call by choosing a name; the ring is a barely audible whisper tick; **shake the phone or tap the screen** to answer or hang up (accelerometer); whisper messages up to 200 characters.
  * **2080 · shared mind**: no keypad, "tune in" to a contact; a slow swelling tone instead of a ring; thoughts of at most 60 characters.
* **Time travel** cue: era text `1985,1995,2003,2025,2045,2080;4000` steps every phone through the listed eras (up to 12, 1.5–30 s step, default 4 s). A button in the control's cue tab sends the full sweep.
* New `Era` logic (Kotlin `Era.kt`, Swift `Era.swift`) with unit tests; 14 new translated strings; the era cue hint now lists all six eras.
* Not tested on real devices: the new screens, ringtones and the shake detector. Shake is a plain accelerometer jolt, not nod detection.
* The presentation page and READMEs (8 languages) now describe six real eras; the status matrix has a row for them.

## 1.9.1 — 2026‑11‑26

* Release **v1.9.1** carries the APK and an **unsigned iOS .ipa** (workflow *iOS unsigned IPA*, for AltStore/Sideloadly). The code inside still reports 1.9.0.
* The release build can be signed with a stable key from repository secrets (`CUPLAJ_KEYSTORE_BASE64`, `CUPLAJ_KEYSTORE_PASSWORD`, `CUPLAJ_KEY_ALIAS`, `CUPLAJ_KEY_PASSWORD`); without them it falls back to the debug key, which Play Protect flags.
* Presentation page and READMEs (8 languages): download buttons for APK and iOS (device‑aware), Play Protect note, responsive layout for phone, tablet and desktop, section menu, screens and feature demo clips (illustrations, not device captures), a screenshot on every feature and era, two status diagrams, the review link, and three eras beyond the app's three: 2025 (concept), 2045 and 2080 (imagined). No app behaviour changed.
* `tools/scenes.html` + `tools/make_media.py` regenerate `docs/media`.

## 1.9.0 — 2026‑11‑25

- iOS client + Hub (Swift core, SwiftUI app, macOS CI) with direct P2P audio, SIP gateway, CUPLAJ-AIR and background audio session; see `ios/README.md` for what cannot be ported (Bluetooth RFCOMM, Wi-Fi Direct, silent SMS/calls) and that it is untested on real devices.
- `docs/REVIEW.md`: honest comparison with similar apps.
- README, user guide and presentation page (8 languages) describe iOS, the honest limits and the review; new `ios_note` string. CI: the iOS workflow now fails when tests fail (an earlier `| tail` hid the exit code), with step timeouts.
- Found while porting: the iOS `safeNumber` test expectation was wrong (the Kotlin behaviour is kept), and AES‑GCM open now copies `Data` slices first.
- Android behaviour is unchanged; the version is raised so both platforms report 1.9.0.

## 1.8.0 — 2026‑11‑24

* **Art‑Net / DMX out** (cue kind *dmx*, `universe;1=255,2-4=128;fadeMs`, linear fades, 25 Hz while fading, 1 Hz otherwise) and **MIDI out** (cue kind *midi*: note, off, cc, pc, MMC; Android MidiManager, first USB/Bluetooth device). Both run on the control phone only and do not pass through the hub.
* **Cue wave**: text starting `~150;` makes the hub send the cue to phones one after another in number order.
* **Whispering game** (`chain`): a message passes through chosen phones, each may alter it; the control phone receives the original and every version.
* **Split secret** (`secret`/`guess`): a phrase is split word by word over the phones; the first correct guess (case, accents and punctuation ignored, 20 tries per phone) is reported and fires rule trigger `solved`.
* **Ghost tape** (`tape`): the hub records up to 60 s of one phone's audio (6 MB cap) and replays it to a group on reserved source 253.
* **House‑lights cue** (*house*: PANIC + white screen + message + vibration) and **Morse cue** (*morse*, text → vibration pattern, 60 characters).
* **Post‑show report** (`report`): Markdown with totals, per‑phone calls, messages, zone entries, battery, and the timeline; shared through the system share sheet.
* Adversarial audit of 1.8: ghost‑tape playback was sent as JSON frames instead of audio (fixed, test added, one playback at a time); Art‑Net no longer sends all‑zero frames when switched on (it waits for the first *dmx* cue, up to 8 universes); waves capped at 20 s and 4 at once; whispering‑game holders that do not answer in 90 s are skipped; split secrets need ≥ 4 Latin letters/digits; Morse capped at 45 s; *dmx*/*midi* rejected as rule actions; MIDI message queued until the device is open; report building tolerates concurrent log writes.
* CI: the *Pages* workflow runs only by hand (the site is already published from `docs/` by GitHub's own *pages-build-deployment*; the duplicate deployment raced with it and failed); actions bumped to checkout/setup-java/setup-node/upload-artifact v5.
* New presentation page (docs/index.html, 8 languages): theatre‑curtain hero, key figures, and six audience tabs — spectators, actors, host/admin, technical crew, organisers & venues, developers — each with a phone mock‑up, a four‑step night and what you get. Texts are in `tools/site_roles.py`; the figures are computed from the code.
* Not tested: ghost tape, real lighting desks, MIDI devices, everything on real phones. Not done: iOS, field test on real phones, program feed.

## 1.7.0 — 2026‑11‑24

* **Show zones**: a phone left in a room plays an authenticated near‑ultrasonic beacon (AIR type 3); audience phones that hear it report the zone to the hub; the control phone sees 📍zone next to each name. No GPS, Bluetooth or Wi‑Fi scan needed.
* **Rules engine** on the hub: `zone 3 once > self | text | Bun venit, {name}`, `pollwin 0 > …`, `meter noise 70 > …`; targets include *self* (the person who triggered). Action `goto` jumps the control phone's script to a step (story branching by poll result).
* **Crowd meter**: noise or movement over 5 s; phones send only a number 0–100 (never audio); average, peak and answer count shown to the control phone and usable in rules.
* **Voice effects** assigned by the control phone to a phone: robot, old radio, echo, deep, high, lo‑fi; applied on the speaker's phone before sending, so every listener hears it.
* **Captions** (cue kind *caption*) and multilingual text: `en=Hello|ro=Salut` shows each phone its own language (also for text, say, blackout, fake call); `{name}` and `{number}` personalise a cue per phone.

## 1.6.0 — 2026‑11‑24

* PA priority (ducking): PA announcements travel on a reserved audio source; other sounds drop to 30 % while it plays and return smoothly (setting).
* OSC out: every cue is also sent as `/cuplaj/cue to kind text` over UDP; OSC in: `/cuplaj/<hub PIN>/go|panic|stop|cue` with the PIN in the address, 20 messages per second at most.
* Media cues: image, video and audio‑clip files (≤ 8 MB) sent through the hub in checked pieces (size, SHA‑256, order, path‑safe names), at most 3 transfers at a time, cache trimmed to 48 MB; new cue kinds *image*, *video*, *clip*.
* Not done: iOS, MIDI, program feed, more channels than groups.

## 1.5.0 — 2026‑11‑24

* Comparison with Unity Intercom, Zello, Augmented Theatre, QLab Remote / SOLOstudio / MiX16 and Livecube: `docs/COMPARISON.md`.
* Shared clock: phones estimate the hub's clock (lowest round trip of the last 8 samples); a cue text starting `@3.5;` fires 3.5 s later on every phone at once; cues more than 10 s late are dropped.
* PANIC cue: stops ringing, vibration, speech, sound effects, black and colour screens, fake calls and pending timed cues; also accepted over AIR.
* Full‑screen colour cue (`#RRGGBB;seconds;pulses per second`), pulses capped at 2 Hz, long press closes it.
* Audience polls (2–6 options, one changeable vote per phone, result to the control phone); poll and end‑poll are cue kinds, so they work in scripts.
* Delivery confirmation after each cue (sent to N of M online phones).
* Optional hardware PTT key: headset button and volume‑up.

## 1.4.0 — 2026‑11‑24

* Adversarial audit with fixes: random 6‑digit hub PIN; per‑connection session key (HMAC of both nonces) and 100 000 PBKDF2 iterations; plain `denied bad_key` / `no_key`; frame limits (2 KB before login, 32 KB after); pre‑login and per‑origin connection caps; lockout after repeated bad PINs; constant‑time secret comparison; eviction of offline spectators when full; loopback no longer trusted; P2P candidates limited to private addresses; dialled numbers stripped of USSD characters; invitation links need confirmation.
* CUPLAJ‑AIR, three original no‑network protocols: **LUMEN** (torch → camera, Manchester slots with Barker sync), **SONUS** (8‑FSK, near‑ultrasonic or audible, Goertzel detection), **TACTUS** (vibration pulse lengths → accelerometer). Shared authenticated packet (HMAC tag, replay guard). Carry cues and a hub invitation.
* New permission: camera (receive LUMEN). Settings → *Air links*.

## 1.3.0 — 2026‑11‑24

* Plug and play: *Plug & play* mode on the control phone opens every fitting link on its own (Wi‑Fi/hotspot, mDNS, Bluetooth, Wi‑Fi Aware, and a Wi‑Fi Direct group when there is no Wi‑Fi); one permission prompt.
* *Find and join automatically* on other phones: searches every link at once and connects to the best hub (local network, mDNS, Wi‑Fi Direct, Wi‑Fi Aware, Bluetooth, in that order).
* Invitation links (`cuplaj://join?…`) configure address, key, PIN and room in one tap; they can only create spectators or actors.
* Wi‑Fi Aware (NAN) transport for phones that support it.
* Bluetooth scan lists only phones that actually run a CUPLAJ hub (SDP check); Wi‑Fi Direct scan lists only phones.

## 1.2.0 — 2026‑11‑24

* Generic transport layer: the hub accepts any byte channel, not only TCP (`Chan`, `StreamChan`, `Hub.adopt`); covered by JVM tests with simulated channels, including mixed TCP and channel calls.
* Bluetooth (classic RFCOMM, no pairing required): control phone listens, other phones scan and connect; audio is compressed automatically.
* Wi‑Fi Direct: the control phone creates a group, other phones find and join it; the hub is then found as on any local network.
* mDNS/DNS‑SD announcement and discovery (`_cuplaj._tcp`) alongside the UDP beacon.
* New permissions: Bluetooth (connect, scan, advertise), nearby Wi‑Fi devices, location on Android 12 and below (required by Android for scanning).

## 1.1.0 — 2026‑11‑24

* Internet and mobile data: `host:port` addressing, optional AES‑128‑GCM network key, G.711 μ‑law compression off the LAN, keepalive and idle timeout.
* Direct P2P audio over UDP with hole punching and relay fallback; control option off / local / anywhere.
* VoIP: SIP gateway on the control phone (digest auth, PCMU RTP, inbound and outbound, staff‑only outbound, call length limit).
* Mobile network: SMS gateway (send and receive), *real call* cue (dialler), Wi‑Fi / mobile indicator.
* Protocol v1.1 (backward compatible: plain clients still work on unencrypted hubs). 8‑language UI, README and guide updated.

## 1.0.0 — 2026‑11‑24

First public release; a rewrite of the 0.x prototype after an adversarial audit (see `docs/AUDIT.md`).

* Hub hardened: PIN, room code, session tokens, role enforcement, rate limits, bounded queues, device cap, ring timeout, persistence.
* Party line rules completed (neighbour listening, intervening, busy handling, silent monitor, click, rejection and no‑answer endings).
* New: groups, mute, forget, automatic pairs, battery levels, event log, hub memory reset.
* New cues: spoken voice (local TTS), sound effects, black screen, phantom call.
* New: script (GO / PLAY with delays, JSON import/export).
* New: answer/reject from the notification and lock screen.
* New: user interface, README and user guide in 8 languages (EN, RO, FR, IT, ES, PT, DE, HU); text size control.
* New: presentation site with an interactive party‑line demo; protocol and audit documents.
* CI: build APK and run hub tests on Ubuntu 26.04; GitHub Pages; manual release workflow (draft pre‑release).

## 0.x — prototype

Initial single‑hub prototype with three telephone eras and basic coupling.
