# CUPLAJ — Theater-Kit: Checkliste für WLAN und Akku

[English](KIT.md) · [Română](KIT.ro.md) · [Français](KIT.fr.md) · [Italiano](KIT.it.md) · [Español](KIT.es.md) · [Português](KIT.pt.md) · [Deutsch](KIT.de.md) · [Magyar](KIT.hu.md)

_Version: 1.10.0 · 2026-11-29_

Eine druckbare Checkliste für den Einsatz von CUPLAJ in einer Aufführung. Sie wiederholt nur, was die App und ihr Leitfaden dokumentieren. CUPLAJ wurde **noch nicht auf echten Geräten getestet** (siehe README): Proben Sie mit Ihren eigenen Handys vor Publikum.

## Wochen vorher

- [ ] Proben Sie mit echten Handys. Die Bewertung empfiehlt einen ersten Test mit 10–20 Handys an einem Hotspot, dann an einem Router, mit Notizen zu Latenz, abgebrochenen Anrufen und Akku (`docs/REVIEW.md`).
- [ ] Legen Sie die Rollen fest: ein **Regie**-Handy (Nummer 100), **Schauspieler** (ab 201, sie brauchen die PIN) und **Zuschauer** (sechsstellige Nummern).
- [ ] Bauen Sie das Skript (Cue-Liste) und exportieren Sie es als JSON zur Sicherung.
- [ ] Wählen Sie die kleine Menge an Cues, die Sie wirklich nutzen.

## WLAN und Verbindungen

- [ ] Nutzen Sie ein einziges WLAN für alle Handys oder den Hotspot des Regie-Handys.
- [ ] Schalten Sie am Router die *Client-Isolation* aus, sonst sehen sich die Handys nicht.
- [ ] Bluetooth-Verbindung: kurze Reichweite und etwa 7 Handys pro Hub. Für mehr WLAN oder Hotspot nutzen.
- [ ] Setzen Sie am Hub eine PIN (und, wenn Sie möchten, einen Raumcode). Sie halten ehrliche Fremde fern; sie sind keine Kryptografie.
- [ ] iPhone als Regie: *Persönlichen Hotspot* einschalten; Bluetooth, Wi‑Fi Direct und das stille SMS-/Anruf-Gateway gibt es unter iOS nicht.

## Handys und Akku

- [ ] Laden Sie jedes Handy. Die Regie zeigt Akkustände und warnt unter 20 %; lassen Sie das Regie-Handy am Strom.
- [ ] Android: APK installieren, Mikrofon- und Benachrichtigungsrechte erteilen und im **Aa**-Menü *App am Leben halten* (Akkuoptimierung) wählen.
- [ ] Android kann vor Apps warnen, die außerhalb von Google Play installiert wurden (Play Protect): *Weitere Details*, dann *Trotzdem installieren*.
- [ ] iPhone/iPad: Lokales Netzwerk, Mikrofon und Mitteilungen erlauben; App mit eingeschaltetem Bildschirm geöffnet lassen (*Automatische Sperre: Nie*); ab iOS 16 den Entwicklermodus einschalten.

## Bevor die Türen öffnen

- [ ] Am Regie-Handy **Regie** wählen, dann *Hub starten*; die PIN notieren.
- [ ] Jedes Handy verbinden (*Automatisch finden und beitreten* oder Einladungslink) und prüfen, dass es in der Regie mit Nummer und Akkustand erscheint.
- [ ] Einen Testanruf und einen Test-Cue an jede Gruppe senden (zum Beispiel *Balkon*, *Keller*).
- [ ] Den PANIC-Cue und den Sicherheits-Cue für das Saallicht einmal ausprobieren, damit das Team weiß, was sie tun.

## Nach der Aufführung

- [ ] *Show-Werkzeuge → Bericht* speichert eine Markdown-Datei mit Summen, Anrufen, Nachrichten, Zonen-Eintritten und Akku je Handy sowie der Zeitleiste.
- [ ] Für die nächste Aufführung im **Aa**-Menü *Gedächtnis des Hubs zurücksetzen*, wenn Nummern und Kopplungen neu beginnen sollen.

Dokumentiert im [Benutzerhandbuch](GUIDE.de.md); die Grenzen der Belege stehen im README.
