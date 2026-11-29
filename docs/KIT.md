# CUPLAJ — Theatre kit: Wi‑Fi and battery checklist

**English** · [Română](KIT.ro.md) · [Français](KIT.fr.md) · [Italiano](KIT.it.md) · [Español](KIT.es.md) · [Português](KIT.pt.md) · [Deutsch](KIT.de.md) · [Magyar](KIT.hu.md)

_Version: 1.10.0 · 2026-11-29_

A printable checklist for running CUPLAJ in a show. It only repeats what the app and its guide document. CUPLAJ has **not yet been tested on physical devices** (see the README), so rehearse with your own phones before an audience.

## Weeks before

- [ ] Rehearse with real phones. The review recommends a first test with 10–20 phones on one hotspot, then on a router, noting latency, dropped calls and battery (`docs/REVIEW.md`).
- [ ] Decide the roles: one **Control** phone (number 100), **actors** (201 and up, they need the PIN) and **spectators** (six‑digit numbers).
- [ ] Build the script (cue list) and export it as JSON as a backup copy.
- [ ] Pick the small set of cues you will really use.

## Wi‑Fi and links

- [ ] Use one Wi‑Fi network for all phones, or the hotspot of the control phone.
- [ ] On a router, switch off *client isolation*, otherwise phones cannot see each other.
- [ ] Bluetooth link: short range and about 7 phones per hub. For more phones use Wi‑Fi or the hotspot.
- [ ] Set a PIN (and, if you want, a room code) on the hub. They keep honest strangers out; they are not cryptography.
- [ ] iPhone as control: turn on *Personal Hotspot*; Bluetooth, Wi‑Fi Direct and the silent SMS/call gateway do not exist on iOS.

## Phones and battery

- [ ] Charge every phone. The control shows battery levels and warns under 20 %; keep the control phone plugged in.
- [ ] Android: install the APK, grant microphone and notification permissions, and in the **Aa** menu choose *Keep the app alive* (battery optimisation).
- [ ] Android may warn about apps installed outside Google Play (Play Protect): *More details*, then *Install anyway*.
- [ ] iPhone/iPad: allow Local Network, Microphone and Notifications; keep the app open with the screen on (*Auto‑Lock: Never*); on iOS 16+ turn on Developer Mode.

## Before the doors open

- [ ] On the control phone choose **Control**, then *Start the hub*; note the PIN.
- [ ] Join every phone (*Find and join automatically*, or an invitation link) and check that each one appears on the control with a number and a battery level.
- [ ] Send one test call and one test cue to each group (for example *balcony*, *cellar*).
- [ ] Try the PANIC cue and the house‑lights safety cue once, so the crew knows what they do.

## After the show

- [ ] *Show tools → Report* saves a Markdown file with totals, per‑phone calls, messages, zone entries, battery and the timeline.
- [ ] For the next show, use *Reset the hub's memory* in the **Aa** menu if numbers and couplings must start clean.

Documented in the [user guide](GUIDE.md); the limits of the evidence are stated in the README.
