# CUPLAJ

**English** · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md)

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **Party-line telephony for immersive theatre**

_Version: 1.14.1 · Last update: 2026-12-11_

CUPLAJ turns a fleet of ordinary Android phones into a private telephone exchange for immersive theatre. Organisers and actors talk to spectators (and to each other) over the venue's local Wi‑Fi — no cloud, no accounts, no ads. Its signature feature is the *cuplaj*: the shared **party line** of fixed telephones from the 1980s to about 2006, where two subscribers shared one line, rang with different cadences, and could overhear each other.

**[Get the APK](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [Download for iPhone/iPad (.ipa)](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [All releases](https://github.com/chiuta/CUPLAJ/releases)**

## Features

- **Six telephone eras** — 1985 rotary, 1995 keypad, 2003 mobile (SMS 160), 2025 smartphone, 2045 wearables (whispered calls, shake to answer), 2080 shared mind (no keypad). The control switches the era live, or sends a *time travel* that steps through them all.
- **Party line (cuplaj)** — two phones share one line; a call to one rings both with the called subscriber's cadence; the neighbour who picks up first takes the call; lifting the handset during a neighbour's call lets you listen in, and even break in.
- **No infrastructure** — one phone (the control) is the hub. Others join via Wi‑Fi or the hub's hotspot; hubs are found automatically; optional room code and PIN.
- **Voice** — real calls (8 kHz), push‑to‑talk public address from the control, backstage channel for the crew.
- **Cues** — full‑screen text, vibration, ring, flash, loudspeaker, era change, new contact, spoken voice (local text‑to‑speech), sound effects, black screen, phantom call.
- **Script** — a cue list with GO and PLAY (timed), reorder, import/export as JSON.
- **Control tools** — numbers, groups, couple/uncouple, automatic pairs, silent monitor, mute, forget, battery levels, event log, state that survives restarts, rate limiting.
- **8 languages and accessibility** — English, Romanian, French, Italian, Spanish, Portuguese, German, Hungarian; adjustable text size; answer from the lock screen; keeps running in the background.
- **Internet and mobile data (1.1)** — connect with `host` or `host:port`; optional AES‑128‑GCM network key; automatic G.711 compression off the local network; keepalive.
- **Direct P2P calls (1.1)** — audio goes phone‑to‑phone over UDP with hole punching, falling back to the hub relay; the control can set it off, local‑only (default) or anywhere.
- **VoIP / SIP gateway (1.1)** — the control phone registers with a SIP provider or PBX; the crew dials `0`+number to call out, incoming SIP calls ring an internal number.
- **Mobile network (1.1)** — SMS gateway through the control phone's SIM (send and receive), a *real call* cue that opens the dialler, and a Wi‑Fi / mobile indicator.
- **More ways to connect (1.2)** — Bluetooth (no router, about 7 phones), Wi‑Fi Direct (the control phone makes its own Wi‑Fi network) and mDNS discovery, in addition to Wi‑Fi, hotspot, USB tethering, Ethernet and mobile data.
- **Plug and play (1.3)** — the control phone opens every fitting link by itself; other phones tap *Find and join automatically*, or tap an invitation link. Adds Wi‑Fi Aware.
- **Hardened and cut off from the network (1.4)** — a hostile‑audience audit with fixes, and CUPLAJ‑AIR: three original protocols that carry cues and invitations with no network at all (torch → camera, speaker → microphone, vibration → accelerometer).
- **Show control (1.5)** — cues that fire at one shared instant, a PANIC cue, full‑screen colour cues, audience polls, delivery confirmation and a hardware PTT key. Compared with Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio and Livecube in `docs/COMPARISON.md`.
- **Everything from the comparison that fits an Android‑only, offline app (1.6)** — PA priority (ducking), OSC in and out for lighting and sound desks, and image, video and audio‑clip cues sent through the hub.
- **Smart show (1.7)** — zones that follow the audience by sound, rules ("when someone enters zone 3, send them…"), a crowd meter, voice effects, captions, multilingual and personalised text, story branching.
- **Stage tools (1.8)** — Art‑Net/DMX lights, MIDI, cue waves, whispering game, split secret, ghost tape, house‑lights safety cue, Morse by vibration, post‑show report.
- **iPhone and iPad** — a full client and host (Control) in Swift, same protocol as Android, so both mix freely in one show; build from source with Xcode (`ios/`).
- **Line tools (1.11)** — "all circuits busy", crackle on a line, a cut call, a faint click when the control listens in; the party-line neighbour can tap the hook to ask for the line; "wrong number" joins two strangers; at the end everyone gets a telephone bill, and can leave a message in a bottle for the next audience. Since 1.12: a coin telephone (calls cost tokens earned by voting and exploring), robot services on short numbers such as the speaking clock, crossed lines, and screens that follow the noise of the room. Since 1.13: a ring orchestra (a melody split across the phones) and calls across time (callers of different eras hear each other through line noise). Since 1.14: a 1935-style switchboard (an operator patches calls), telephone sockets (NFC tag or QR dials a number), a phantom audience of simulated phones for rehearsal, and messages read aloud.

## Quick start

1. Get the APK from the *Actions* tab (artifact `CUPLAJ-apk`) or the *Releases* page and install it on every phone.
2. On the control phone, start the hotspot (or put all phones on the same Wi‑Fi).
3. On the control phone choose **Control** → *Start the hub*. Note the PIN for actors and, optionally, a room code.
4. On the other phones choose **Spectator** or **Actor**, pick the hub from the list (or type its address), and connect.
5. Every phone gets a number (control 100, actors 201…, spectators 6 digits). Lift the handset and call.

> Android may warn about apps installed from outside Google Play (Play Protect): tap More details, then Install anyway. Updates keep working only between builds signed with the same key.

### Quick start on iPhone and iPad

1. Download `CUPLAJ-<version>-ios-unsigned.ipa` from the *Releases* page. It is unsigned, so iOS will not open it directly.
2. Install it with **AltStore** or **Sideloadly** using your Apple ID (a free ID lasts 7 days and allows 3 apps; reinstall when it expires), or build it yourself: open `ios/` in Xcode (`xcodegen generate`), choose your team and run.
3. On iOS 16 and later turn on *Settings → Privacy & Security → Developer Mode* and restart. If iOS says the developer is untrusted, trust it under *Settings → General → VPN & Device Management*.
4. On first launch allow **Local Network** (to find the hub), **Microphone** (calls) and **Notifications** (incoming‑call alerts). Allow the camera only for light cues.
5. Join the same Wi‑Fi as the control phone, or its hotspot. An iPhone can be the control too: turn on *Personal Hotspot*, choose **Control** → *Start the hub*, and let the others join that hotspot.
6. Pick the hub from the list (or type its address) and connect. Keep the app open with the screen on (*Display & Brightness → Auto‑Lock → Never* for the show); the control phone should stay plugged in.
7. Not available on iOS: Bluetooth link, Wi‑Fi Direct and the silent SMS/call gateway. The iPhone app has not yet been tried on real phones.

## The six eras

- **1985 · rotary** — a round dial you really turn; the pulses are audible; two long rings.
- **1995 · keypad** — DTMF tones, notebook of numbers, pager messages.
- **2003 · mobile** — names in the contact list, caller ID, SMS limited to 160 characters.
- **2025 · smartphone** — people first: tap a recent contact to call; modern dark look; chat up to 500 characters; a soft marimba ring.
- **2045 · wearables** — no keypad, you call by choosing a name; the ring is a barely audible whisper tick; shake the phone or tap the screen to answer or hang up; whisper messages up to 200 characters.
- **2080 · shared mind** — no handset: you tune in to a mind in range; a slow swelling tone instead of a ring; thoughts of at most 60 characters.

## How the party line works

<p align="center"><img src="docs/partyline.svg" width="620" alt="party line"></p>

1. Two phones are *coupled* by the control (or automatically in pairs). They share line N, slots 1 and 2.
2. A call to subscriber 1 rings both phones; subscriber 1 hears the cadence of their own number (one long ring), subscriber 2 hears the other (two short rings).
3. Whoever answers takes the call; the other phone stops ringing.
4. While the line is in use, the neighbour who lifts the handset hears the conversation and a faint click is heard by the parties.
5. A listener may *break in* and speak; a call to a coupled phone whose line is busy gets the busy tone.
6. The control can monitor any line silently (no click).

## Documentation

- [User guide](docs/GUIDE.md)
- [Protocol](docs/PROTOCOL.md) *(English)*
- [Adversarial audit](docs/AUDIT.md) *(English)*
- [Changelog](CHANGELOG.md) *(English)*
- [Honest review and comparison](docs/REVIEW.md) *(English)*
- [Presentation site](https://chiuta.github.io/CUPLAJ/)

## Honest status

The hub logic (calls, party line, permissions, limits, persistence) is covered by more than 250 automated checks that run on a JVM. The Android user interface and audio path have been type‑checked against the Android 14 SDK but **not yet tested on physical devices**; the APK is built by GitHub Actions. Test with a handful of phones before a show. Traffic on the local network is not encrypted (the PIN and room code keep honest strangers out, they are not cryptography). Version 1.1 networking (encryption, P2P, SIP, SMS) is covered by hub tests against a simulated SIP server, but has **not** been tried on real operators, NATs or SIM cards. Bluetooth, Wi‑Fi Direct and mDNS links (1.2) share the same transport layer, tested on the JVM with simulated channels, but have **not** been tried on real devices; behaviour differs between phone makers. Plug and play (auto‑join, invitations, Wi‑Fi Aware, 1.3) is **not** tested on devices; the invitation format is covered by JVM tests. The 1.4 audit fixes and the AIR codecs are covered by JVM tests (simulated noise, clock drift, wrong key, interference); the torch, camera, microphone, speaker, motor and accelerometer code is **not** tested on real phones, and real‑world range and speed will differ. The 1.5 features are covered by JVM tests (clock estimation, delays, poll rules, photosensitive limits); the screen overlays, headset‑button handling and real clock accuracy on phones are **not** tested on devices. The 1.6 features are covered by JVM tests (ducking curve, OSC parser fuzzing and flooding, file transfer integrity and path safety, hub relay); playing images, video and clips, the file picker and the settings dialogs are **not** tested on devices. Zones, rules, meter, voice effects and languages are covered by JVM tests (rule engine, hub rules, meter aggregation, voice filters measured by frequency); real sound beacons indoors, the microphone and accelerometer measurements and the voice quality on phones are **not** tested on devices. A recorded beacon can be replayed once per sequence number, so zones are for atmosphere, not for security. Art‑Net packets, DMX fades, MIDI messages, Morse patterns, the report and the hub logic for waves, whispering game, split secret and report are covered by JVM tests; the ghost tape, real lighting desks and MIDI devices, and everything on real phones are not tested. **iOS:** the Swift core is tested on macOS in CI and the app builds for the simulator, but it has **not been tried on real iPhones or against a real SIP provider**.

## Build

Requires JDK 17. `./gradlew assembleRelease` produces `app/build/outputs/apk/release/app-release.apk` (signed with the debug key, installable directly). Unit tests: `./gradlew test`. The workflow in `.github/workflows` does both with Node ≥ 24 tooling on Ubuntu 26.04.

## Privacy

No analytics, no servers, no accounts. Audio and messages travel only inside your local network, between the phones and the hub. The hub keeps numbers, groups and couplings on the control phone so a restart does not lose them.

## Permissions and what they are for

The default traffic stays on the local network (see Privacy). Android asks for permissions at run time; each one below is requested only when the feature needs it, except the first two, which are requested at start-up. Declining a permission disables only that feature. This list reflects what the code in `app/src/main/kotlin/ro/trom/cuplaj/` does.

| Permission | Used for | When requested | Data leaving the device |
|---|---|---|---|
| `RECORD_AUDIO` | Voice capture for calls; microphone-based sound beacons, meter and AIR sound receive | At start-up (runtime); again if you enable AIR sound receive | Voice is sent to the hub and other phones on your network (and over SIP/P2P if you configure them) |
| `POST_NOTIFICATIONS` | Foreground-service and call notifications (Android 13+) | At start-up (runtime) | None |
| `CAMERA` | Receiving AIR light/vibration signals through the camera (torch output uses the camera service but no permission prompt of its own is issued by the app) | Runtime, only when AIR light or vibration receive is enabled | None; images are analysed on the phone |
| `BLUETOOTH_CONNECT`, `BLUETOOTH_SCAN`, `BLUETOOTH_ADVERTISE` (Android 12+); `BLUETOOTH`, `BLUETOOTH_ADMIN` (Android 11 and older) | Optional Bluetooth link between phones | Runtime, when you use Bluetooth or Wi-Fi Direct links | Call and control data to the paired phone |
| `NEARBY_WIFI_DEVICES` (Android 13+) | Optional Wi-Fi Direct and Wi-Fi Aware links | Runtime, when you use those links | Call and control data to the nearby phone |
| `ACCESS_FINE_LOCATION` (declared up to Android 12L only) | Required by old Android versions for Bluetooth scanning and Wi-Fi Direct. The app does not read your location | Runtime, only on those Android versions | None |
| `SEND_SMS`, `RECEIVE_SMS` | Optional SMS gateway on the control phone ("Regie"): sends SMS ordered by the show, and forwards received SMS (sender number and text) to the team | Runtime, only when you switch the SMS gateway on in Settings | Sent SMS go through your mobile operator and **may cost money** under your plan; received SMS content is relayed to the other phones on your network |
| `INTERNET`, `ACCESS_NETWORK_STATE`, `ACCESS_WIFI_STATE`, `CHANGE_WIFI_STATE`, `CHANGE_WIFI_MULTICAST_STATE` | Sockets on the local Wi-Fi, device discovery, multicast. `INTERNET` is also what lets the optional SIP gateway register with the provider you enter, and P2P UDP links use addresses given by the hub | Install-time (normal permissions) | On the local network by default; to your SIP provider only if you configure SIP |
| `MODIFY_AUDIO_SETTINGS`, `VIBRATE`, `FLASHLIGHT`, `WAKE_LOCK`, `FOREGROUND_SERVICE` (+ `_MICROPHONE`, `_CONNECTED_DEVICE`), `USE_FULL_SCREEN_INTENT` | Call audio routing, ringing vibration and flash, keeping calls alive with the screen off, incoming-call screen | Install-time (normal permissions) | None |

The SMS gateway is off by default. Sending and receiving SMS requires a SIM; the app makes no use of the phone-call permission and opens the system dialler for real calls.

## Support the project

CUPLAJ is free and trade‑free. If it helps your show, you can buy the author a coffee: <https://buymeacoffee.com/echo.of.the.strings>.

## Licence

Apache-2.0 © Alexandru‑Ionuț Chiuță (Alexio).
