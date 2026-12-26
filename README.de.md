# CUPLAJ

[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · **Deutsch** · [Magyar](README.hu.md)

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **Gemeinschaftsanschluss-Telefonie für immersives Theater**

_Version: 1.15.0 · Letzte Aktualisierung: 2026-12-26_

CUPLAJ verwandelt eine Flotte gewöhnlicher Android-Telefone in eine private Telefonanlage für immersives Theater. Organisatoren und Schauspieler sprechen über das lokale WLAN des Veranstaltungsorts mit den Zuschauern (und untereinander) — ohne Cloud, ohne Konten, ohne Werbung. Das Kernmerkmal ist der *Cuplaj*: der **Gemeinschaftsanschluss** der Festnetztelefone von den 1980er-Jahren bis etwa 2006, bei dem sich zwei Teilnehmer eine Leitung teilten, mit unterschiedlichem Rhythmus klingelten und einander mithören konnten.

**[APK herunterladen](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [Für iPhone/iPad herunterladen (.ipa)](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [Alle Versionen](https://github.com/chiuta/CUPLAJ/releases)**

## Funktionen

- **Sechs Telefon‑Epochen** — 1985 Wählscheibe, 1995 Tasten, 2003 Handy (SMS 160), 2025 Smartphone, 2045 Wearables (Flüsteranrufe, Schütteln zum Abnehmen), 2080 geteilter Geist (ohne Tastatur). Die Regie wechselt die Epoche live oder startet eine *Zeitreise* durch alle.
- **Gemeinschaftsanschluss (Cuplaj)** — zwei Telefone teilen eine Leitung; ein Anruf bei einem lässt beide mit dem Rhythmus des gerufenen Teilnehmers klingeln; wer zuerst abhebt, nimmt das Gespräch an; wer während des Nachbargesprächs abhebt, hört mit und kann sogar eingreifen.
- **Keine Infrastruktur** — ein Telefon (die Regie) ist der Hub. Die anderen verbinden sich per WLAN oder über dessen Hotspot; Hubs werden automatisch gefunden; Raumcode und PIN optional.
- **Stimme** — echte Gespräche (8 kHz), Push-to-Talk-Durchsagen von der Regie, Backstage-Kanal für das Team.
- **Signale** — Vollbildtext, Vibration, Klingeln, Blitz, Lautsprecher, Epochenwechsel, neuer Kontakt, gesprochene Stimme (lokale Sprachsynthese), Klangeffekte, schwarzer Bildschirm, Geisteranruf.
- **Ablauf** — Signalliste mit GO und PLAY (zeitgesteuert), Umsortieren, JSON-Import/-Export.
- **Regie-Werkzeuge** — Nummern, Gruppen, Koppeln/Entkoppeln, automatische Paare, stilles Mithören, Stummschalten, Vergessen, Akkustände, Ereignisprotokoll, Zustand übersteht Neustarts, Ratenbegrenzung.
- **8 Sprachen und Barrierefreiheit** — Englisch, Rumänisch, Französisch, Italienisch, Spanisch, Portugiesisch, Deutsch, Ungarisch; einstellbare Textgröße; Annehmen vom Sperrbildschirm; läuft im Hintergrund.
- **Internet und Mobilfunk (1.1)** — Verbindung mit `Host` oder `Host:Port`; optionaler AES‑128‑GCM‑Netzwerkschlüssel; automatische G.711‑Kompression außerhalb des lokalen Netzes; Keepalive.
- **Direkte P2P‑Gespräche (1.1)** — Audio läuft per UDP mit Hole‑Punching direkt von Telefon zu Telefon, mit Rückfall auf das Hub‑Relay; die Regie kann es abschalten, auf das lokale Netz begrenzen (Standard) oder überall erlauben.
- **VoIP‑/SIP‑Gateway (1.1)** — das Regie‑Telefon registriert sich bei einem SIP‑Anbieter oder einer Telefonanlage; das Team wählt `0`+Nummer nach außen, eingehende SIP‑Anrufe klingeln an einer internen Nummer.
- **Mobilfunknetz (1.1)** — SMS‑Gateway über die SIM des Regie‑Telefons (Senden und Empfangen), Cue *echter Anruf*, der die Wähl‑App öffnet, und WLAN‑/Mobil‑Anzeige.
- **Weitere Verbindungsarten (1.2)** — Bluetooth (ohne Router, etwa 7 Telefone), Wi‑Fi Direct (das Regie‑Telefon baut ein eigenes WLAN auf) und mDNS‑Erkennung, zusätzlich zu WLAN, Hotspot, USB‑Tethering, Ethernet und Mobilfunk.
- **Plug and Play (1.3)** — das Regie‑Telefon öffnet alle passenden Verbindungen selbst; die anderen tippen auf *Automatisch finden und beitreten* oder auf einen Einladungslink. Neu: Wi‑Fi Aware.
- **Gehärtet und ohne Netz (1.4)** — Audit mit feindlichem Publikum samt Korrekturen, und CUPLAJ‑AIR: drei eigene Protokolle, die Cues und Einladungen ganz ohne Netz übertragen (Taschenlampe → Kamera, Lautsprecher → Mikrofon, Vibration → Beschleunigungssensor).
- **Show‑Steuerung (1.5)** — Cues, die im selben Augenblick auslösen, PANIK‑Cue, Vollbildfarbe, Publikumsumfragen, Zustellbestätigung und eine Hardware‑PTT‑Taste. Vergleich mit Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio und Livecube in `docs/COMPARISON.md`.
- **Alles aus dem Vergleich, was in eine Android‑only‑Offline‑App passt (1.6)** — PA‑Vorrang (Ducking), OSC‑Ein‑ und Ausgang für Licht‑ und Tonpulte sowie Bild‑, Video‑ und Audioclip‑Cues über den Hub.
- **Intelligente Show (1.7)** — Zonen, die dem Publikum per Schall folgen, Regeln („wenn jemand Zone 3 betritt, sende ihm…“), Publikumsmesser, Stimmeffekte, Untertitel, mehrsprachiger und personalisierter Text, Handlungsverzweigung.
- **Bühnenwerkzeuge (1.8)** — Art‑Net/DMX‑Licht, MIDI, Cue‑Welle, Stille Post, geteiltes Geheimnis, Geisterband, Sicherheits‑Cue (Saallicht), Morse per Vibration, Bericht nach der Vorstellung.
- **iPhone und iPad** — vollständiger Client und Host (Regie) in Swift, gleiches Protokoll wie Android: beide lassen sich in einer Vorstellung frei mischen; Build aus dem Quellcode mit Xcode (`ios/`).
- **Leitungswerkzeuge (1.11)** — „alle Leitungen belegt“, Knistern in der Leitung, getrenntes Gespräch, ein leises Klicken, wenn die Regie mithört; der Leitungsnachbar kann auf die Gabel klopfen und um die Leitung bitten; „falsch verbunden“ verbindet zwei Fremde; am Ende erhält jeder seine Telefonrechnung und kann dem nächsten Publikum eine Flaschenpost hinterlassen. Seit 1.12: Münztelefon (Gespräche kosten Münzen, die man durch Abstimmen und Erkunden verdient), Ansagedienste auf Kurznummern wie die Zeitansage, gekreuzte Leitungen und Bildschirme, die dem Geräusch im Saal folgen. Seit 1.13: Klingelorchester (eine Melodie, auf die Telefone verteilt) und Anrufe durch die Zeit (Teilnehmer verschiedener Epochen hören sich durch Leitungsrauschen). Seit 1.14: Vermittlung im Stil von 1935 (das Fräulein vom Amt stöpselt die Gespräche), Telefondosen (NFC-Tag oder QR wählt eine Nummer), Geistersaal aus simulierten Telefonen für Proben und vorgelesene Nachrichten.

## Schnellstart

1. Den APK im Tab *Actions* (Artefakt `CUPLAJ-apk`) oder auf der Seite *Releases* holen und auf jedem Telefon installieren.
2. Auf dem Regie-Telefon den Hotspot einschalten (oder alle Telefone in dasselbe WLAN bringen).
3. Auf dem Regie-Telefon **Regie** → *Hub starten* wählen. PIN für Schauspieler und optional einen Raumcode notieren.
4. Auf den anderen **Zuschauer** oder **Schauspieler** wählen, den Hub in der Liste auswählen (oder seine Adresse eingeben) und verbinden.
5. Jedes Telefon erhält eine Nummer (Regie 100, Schauspieler 201…, Zuschauer 6 Ziffern). Hörer abheben und anrufen.

> Android kann bei Apps außerhalb von Google Play warnen (Play Protect): auf Weitere Details tippen, dann Trotzdem installieren. Updates funktionieren nur zwischen Versionen mit demselben Signaturschlüssel.

### Schnellstart auf iPhone und iPad

1. Lade `CUPLAJ-<Version>-ios-unsigned.ipa` von der Seite *Releases* herunter. Sie ist nicht signiert, iOS öffnet sie daher nicht direkt.
2. Installiere sie mit **AltStore** oder **Sideloadly** über deine Apple‑ID (eine kostenlose gilt 7 Tage und erlaubt 3 Apps; bei Ablauf neu installieren) oder baue sie selbst: `ios/` in Xcode öffnen (`xcodegen generate`), Team wählen und starten.
3. Ab iOS 16 *Einstellungen → Datenschutz & Sicherheit → Entwicklermodus* aktivieren und neu starten. Meldet iOS einen nicht vertrauenswürdigen Entwickler, ihm unter *Einstellungen → Allgemein → VPN & Geräteverwaltung* vertrauen.
4. Beim ersten Start **Lokales Netzwerk** (um den Hub zu finden), **Mikrofon** (Gespräche) und **Mitteilungen** (Anrufhinweise) erlauben. Die Kamera nur für Licht‑Cues erlauben.
5. Tritt demselben WLAN wie das Regie‑Telefon bei oder seinem Hotspot. Auch ein iPhone kann die Regie sein: *Persönlicher Hotspot* einschalten, **Regie** → *Hub starten* wählen und die anderen beitreten lassen.
6. Hub aus der Liste wählen (oder Adresse eintippen) und verbinden. App geöffnet und Bildschirm an lassen (*Anzeige & Helligkeit → Automatische Sperre → Nie* während der Vorstellung); das Regie‑Telefon bleibt am Ladegerät.
7. Unter iOS nicht verfügbar: Bluetooth‑Verbindung, Wi‑Fi Direct und das stille SMS‑ und Anruf‑Gateway. Die iPhone‑App wurde noch nicht auf echten Telefonen ausprobiert.

## Die sechs Epochen

- **1985 · Wählscheibe** — eine echte Scheibe zum Drehen; die Impulse sind hörbar; zwei lange Klingeltöne.
- **1995 · Tasten** — DTMF-Töne, Notizbuch mit Nummern, Pager-Nachrichten.
- **2003 · Handy** — Namen im Adressbuch, Anruferkennung, SMS auf 160 Zeichen begrenzt.
- **2025 · Smartphone** — Menschen zuerst: ein letzter Kontakt antippen zum Anrufen; modernes dunkles Aussehen; Chat bis 500 Zeichen; ein sanfter Marimba‑Klingelton.
- **2045 · Wearables** — keine Tastatur, man ruft an, indem man einen Namen wählt; der Klingelton ist ein kaum hörbares Ticken; Telefon schütteln oder Bildschirm antippen zum Abnehmen und Auflegen; Flüsternachrichten bis 200 Zeichen.
- **2080 · geteilter Geist** — kein Hörer: man stimmt sich auf einen Geist in Reichweite ein; ein langsam anschwellender Ton statt Klingeln; Gedanken mit höchstens 60 Zeichen.

## So funktioniert der Gemeinschaftsanschluss

<p align="center"><img src="docs/partyline.svg" width="620" alt="party line"></p>

1. Zwei Telefone werden von der Regie *gekoppelt* (oder automatisch paarweise). Sie teilen Leitung N, Plätze 1 und 2.
2. Ein Anruf bei Teilnehmer 1 lässt beide klingeln; Teilnehmer 1 hört den Rhythmus seiner Nummer (ein langer Ton), Teilnehmer 2 den seinen (zwei kurze).
3. Wer annimmt, bekommt das Gespräch; das andere Telefon hört auf zu klingeln.
4. Solange die Leitung belegt ist, hört der Nachbar, der abhebt, das Gespräch mit, und die Gesprächspartner hören ein leises Klicken.
5. Ein Mithörer kann *eingreifen* und sprechen; ein Anruf zu einem gekoppelten Telefon mit belegter Leitung erhält den Besetztton.
6. Die Regie kann jede Leitung still überwachen (ohne Klicken).

## Dokumentation

- [Benutzerhandbuch](docs/GUIDE.de.md)
- [Protokoll](docs/PROTOCOL.md) *(English)*
- [Adversarielles Audit](docs/AUDIT.md) *(English)*
- [Änderungsprotokoll](CHANGELOG.md) *(English)*
- [Ehrliche Bewertung und Vergleich](docs/REVIEW.md) *(English)*
- [Präsentationsseite](https://chiuta.github.io/CUPLAJ/)

## Ehrlicher Stand

Die Hub-Logik (Gespräche, Gemeinschaftsanschluss, Berechtigungen, Limits, Persistenz) wird von mehr als 250 automatischen Prüfungen auf einer JVM abgedeckt. Die Android-Oberfläche und der Audiopfad haben die Typprüfung gegen das Android-14-SDK bestanden, wurden aber **noch nicht auf echten Geräten getestet**; der APK wird von GitHub Actions gebaut. Vor einer Vorstellung mit ein paar Telefonen testen. Der Verkehr im lokalen Netz ist nicht verschlüsselt (PIN und Raumcode halten gutgläubige Fremde fern, sie sind keine Kryptografie). Die Netzfunktionen der Version 1.1 (Verschlüsselung, P2P, SIP, SMS) sind durch Hub‑Tests gegen einen simulierten SIP‑Server abgedeckt, aber **nicht** an echten Anbietern, NATs oder SIM‑Karten erprobt. Die Verbindungen über Bluetooth, Wi‑Fi Direct und mDNS (1.2) nutzen dieselbe Transportschicht, auf der JVM mit simulierten Kanälen getestet, wurden aber **nicht** an echten Geräten erprobt; das Verhalten unterscheidet sich je nach Hersteller. Plug and Play (Auto‑Beitritt, Einladungen, Wi‑Fi Aware, 1.3) ist **nicht** an Geräten getestet; das Einladungsformat ist durch JVM‑Tests abgedeckt. Die Korrekturen des 1.4‑Audits und die AIR‑Codecs sind durch JVM‑Tests abgedeckt (simuliertes Rauschen, Taktdrift, falscher Schlüssel, Störungen); der Code für Taschenlampe, Kamera, Mikrofon, Lautsprecher, Motor und Beschleunigungssensor ist **nicht** auf echten Telefonen getestet, und echte Reichweite und Geschwindigkeit werden abweichen. Die 1.5‑Funktionen sind durch JVM‑Tests abgedeckt (Uhrschätzung, Verzögerungen, Umfrageregeln, Lichtempfindlichkeitsgrenzen); Bildschirm‑Overlays, Headset‑Taste und echte Uhrgenauigkeit auf Telefonen sind **nicht** auf Geräten getestet. Die 1.6‑Funktionen sind durch JVM‑Tests abgedeckt (Ducking‑Kurve, OSC‑Fuzzing und ‑Flut, Transferintegrität und Pfadsicherheit, Hub‑Relay); Wiedergabe von Bild, Video und Clip, Dateiauswahl und Einstellungsdialoge sind **nicht** auf Geräten getestet. Zonen, Regeln, Messer, Stimmeffekte und Sprachen sind durch JVM‑Tests abgedeckt (Regelmaschine, Hub‑Regeln, Messer‑Aggregation, Stimmfilter nach Frequenz gemessen); echte Schall‑Baken in Innenräumen, Mikrofon‑ und Beschleunigungsmessungen und die Stimmqualität auf Telefonen sind **nicht** auf Geräten getestet. Eine aufgezeichnete Bake kann einmal je Sequenznummer wiedergegeben werden: Zonen dienen der Stimmung, nicht der Sicherheit. Art‑Net‑Pakete, DMX‑Überblendungen, MIDI‑Nachrichten, Morsemuster, Bericht und Hub‑Logik (Welle, Stille Post, Geheimnis, Bericht) sind durch JVM‑Tests abgedeckt; Geisterband, echte Lichtpulte und MIDI‑Geräte und alles auf echten Telefonen sind nicht getestet. **iOS:** Der Swift‑Kern wird in der CI auf macOS getestet und die App baut für den Simulator, wurde aber **weder auf echten iPhones noch mit einem echten SIP‑Anbieter ausprobiert**.

## Bauen

Benötigt JDK 17. `./gradlew assembleRelease` erzeugt `app/build/outputs/apk/release/app-release.apk`. **Signatur:** Der Build signiert mit Ihrem eigenen Keystore, wenn die Variablen `CUPLAJ_KEYSTORE`, `CUPLAJ_KEYSTORE_PASSWORD`, `CUPLAJ_KEY_ALIAS` und `CUPLAJ_KEY_PASSWORD` gesetzt sind (der Release-Workflow liest sie aus den Repository-Secrets `CUPLAJ_KEYSTORE_BASE64` usw.). **Ohne sie fällt er auf den öffentlichen Android-Debug-Schlüssel zurück**: Die APK lässt sich installieren, aber Play Protect warnt, sie eignet sich nicht für Stores, und Updates funktionieren nicht zwischen mit verschiedenen Schlüsseln signierten Builds. Ob eine veröffentlichte APK mit dem Release- oder dem Debug-Schlüssel signiert wurde, ist **ungeprüft**; prüfen Sie mit `apksigner verify --print-certs`. Für korrektes Signieren erstellen Sie einen eigenen Keystore (`keytool -genkeypair`, privat und gesichert) oder nutzen das PECETE-Kit (https://github.com/chiuta/PECETE) und setzen die Secrets im Repository. Unit-Tests: `./gradlew test`. Der Workflow in `.github/workflows` erledigt beides, mit Node-≥-24-Werkzeugen auf Ubuntu 26.04.

## Datenschutz

Keine Analyse, keine Server, keine Konten. Ton und Nachrichten laufen nur in eurem lokalen Netz, zwischen den Telefonen und dem Hub. Der Hub speichert Nummern, Gruppen und Kopplungen auf dem Regie-Telefon, damit ein Neustart sie nicht verliert. Die Android-App kann auch nach einer neuen Version suchen, nur wenn ihr in „Über CUPLAJ“ auf die Taste tippt: Sie fragt bei api.github.com die Liste der Releases ab (GitHub sieht eure IP-Adresse) und lädt nichts herunter.

## Projekt unterstützen

CUPLAJ ist kostenlos und trade-free. Wenn es deiner Vorstellung hilft, kannst du dem Autor einen Kaffee spendieren: <https://buymeacoffee.com/echo.of.the.strings>.

## Lizenz

Apache-2.0 © Alexandru‑Ionuț Chiuță (Alexio).
