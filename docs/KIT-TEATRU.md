# Theatre kit: venue checklist for CUPLAJ

A checklist for theatre companies who want to run CUPLAJ in a real venue. It is written from what the app does according to this repository (README, GUIDE, PROTOCOL). It is **not** the result of field trials: the Android interface and audio path have not been tried in a full production, and the iPhone app has not been tried on real phones. Treat the first rehearsal as the test.

Everything stays on your own network. No accounts, no cloud.

## 1. A week before

- [ ] Decide the roles: one **Control** phone (the hub), the rest **Actor** or **Spectator**.
- [ ] List the phones that will take part, their Android or iOS version, and who owns them (company phones or the audience's own).
- [ ] Install the same CUPLAJ build on every phone. Mixed Android and iPhone is supported (same protocol), but test the exact combination you will use.
- [ ] Android shows a Play Protect warning for apps installed from outside Google Play: tap More details, then Install anyway. Updates work only between builds signed with the same key; do not mix builds from different sources.
- [ ] iPhone: the `.ipa` is unsigned and needs AltStore or Sideloadly. A free Apple ID lasts 7 days, so do not sideload on the day of the show.
- [ ] Write the script as a cue list (GO / PLAY) and export it as JSON; keep a copy off the phone.

## 2. Wi-Fi and network

- [ ] Choose one way to connect and write it down: venue Wi-Fi, the control phone's hotspot, USB tethering or Ethernet. Bluetooth (no router, about 7 phones) and Wi-Fi Direct are also offered in the app.
- [ ] If you use venue Wi-Fi: check that **client isolation** (AP isolation) is off, otherwise phones cannot see the hub. Guest networks often have it on.
- [ ] Check that the router does not block multicast/mDNS; otherwise type the hub's address by hand.
- [ ] Walk the whole performance space with a phone in a call to the control. Note dead spots and keep scenes out of them.
- [ ] Set a room code and PIN so that a stranger's phone cannot join.
- [ ] If the audience may use mobile data instead of Wi-Fi, decide in advance whether you accept internet mode (see the guide); local-only is the default.
- [ ] Have a plan B: a second phone you can promote to Control, and a printed list of the numbers.

## 3. Battery and phone settings

- [ ] The Control phone stays **plugged in** for the whole show.
- [ ] All other phones start the show with a full charge. Check the battery levels shown on the Control screen before doors open.
- [ ] Turn off battery optimisation for CUPLAJ so the app keeps running in the background and the lock-screen answer works.
- [ ] Turn off automatic screen lock for the show (iPhone: Auto-Lock to Never).
- [ ] Turn on Do Not Disturb for everything except CUPLAJ, so that a private message does not ring over a scene.
- [ ] Allow Microphone, Notifications, Local Network (iPhone) and, only if you use light cues, Camera.
- [ ] Set the text size where actors need it.

## 4. Rehearsal test

- [ ] Every phone gets a number (Control 100, actors 201 and up, spectators 6 digits). Print them.
- [ ] Couple two phones into a party line and check the two ring cadences, the busy tone, listening in and breaking in.
- [ ] Fire each cue type you will use: text, vibration, ring, flash, voice, black screen, panic cue.
- [ ] Run the whole script once with the real number of phones and look at the event log for dropped or late cues.
- [ ] Kill the hub app once and restart it: state should survive the restart. Confirm that yourself before relying on it.
- [ ] Practise the PANIC cue and the house-lights safety cue.

## 5. Before doors open

- [ ] Control phone plugged in, hub started, PIN noted.
- [ ] Battery levels checked, any phone under your threshold swapped out.
- [ ] One test call from Control to every actor phone.
- [ ] Spectator phones handed out or joined; the numbers match your list.
- [ ] Someone on the crew has the printed plan B.

## 6. Safety and consent

- [ ] Tell the audience that phone audio is routed through the control phone and that the Control can monitor a line silently.
- [ ] Do not use the flash or vibration cues on people who have told you they should not (photosensitivity, for example). The app does not screen for this.
- [ ] Do not rely on CUPLAJ as the only way to reach emergency services or to call an evacuation.

## 7. What is not known

- Maximum number of phones: not measured here. Test your own figure in rehearsal.
- Audio delay over your Wi-Fi: depends on the network; measure it.
- The Wi-Fi Direct, Bluetooth and CUPLAJ-AIR links depend on phone models and have not been tested across a wide range of devices.

Found a problem in a real venue? Open an issue with the phone models and the network type; that is the most useful report.
