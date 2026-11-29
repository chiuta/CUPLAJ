# CUPLAJ — Kit teatro: lista di controllo Wi‑Fi e batteria

[English](KIT.md) · [Română](KIT.ro.md) · [Français](KIT.fr.md) · [Italiano](KIT.it.md) · [Español](KIT.es.md) · [Português](KIT.pt.md) · [Deutsch](KIT.de.md) · [Magyar](KIT.hu.md)

_Version: 1.10.0 · 2026-11-29_

Una lista di controllo stampabile per usare CUPLAJ in uno spettacolo. Ripete solo ciò che documentano l'app e la sua guida. CUPLAJ **non è ancora stato provato su dispositivi fisici** (vedi il README): prova con i tuoi telefoni prima del pubblico.

## Settimane prima

- [ ] Prova con telefoni reali. La recensione consiglia un primo test con 10–20 telefoni su un hotspot, poi su un router, annotando latenza, chiamate perse e batteria (`docs/REVIEW.md`).
- [ ] Stabilisci i ruoli: un telefono **Regia** (numero 100), **attori** (201 in su, serve il PIN) e **spettatori** (numeri a sei cifre).
- [ ] Costruisci il copione (lista di cue) ed esportalo in JSON come copia di sicurezza.
- [ ] Scegli il piccolo insieme di cue che userai davvero.

## Wi‑Fi e collegamenti

- [ ] Usa una sola rete Wi‑Fi per tutti i telefoni, oppure l'hotspot del telefono di regia.
- [ ] Su un router disattiva l'*isolamento dei client*, altrimenti i telefoni non si vedono.
- [ ] Collegamento Bluetooth: breve portata e circa 7 telefoni per hub. Per di più usa Wi‑Fi o hotspot.
- [ ] Imposta un PIN (e, se vuoi, un codice stanza) sull'hub. Tengono fuori gli estranei onesti; non sono crittografia.
- [ ] iPhone come regia: attiva *Hotspot personale*; Bluetooth, Wi‑Fi Direct e il gateway silenzioso SMS/chiamate non esistono su iOS.

## Telefoni e batteria

- [ ] Carica ogni telefono. La regia mostra i livelli di batteria e avvisa sotto il 20 %; tieni il telefono di regia in carica.
- [ ] Android: installa l'APK, concedi i permessi per microfono e notifiche e nel menu **Aa** scegli *Mantieni l'app attiva* (ottimizzazione batteria).
- [ ] Android può avvisare per le app installate fuori da Google Play (Play Protect): *Altri dettagli*, poi *Installa comunque*.
- [ ] iPhone/iPad: consenti Rete locale, Microfono e Notifiche; tieni l'app aperta con lo schermo acceso (*Blocco automatico: Mai*); su iOS 16+ attiva la Modalità sviluppatore.

## Prima dell'apertura delle porte

- [ ] Sul telefono di regia scegli **Regia**, poi *Avvia l'hub*; annota il PIN.
- [ ] Collega ogni telefono (*Trova e unisciti automaticamente* o un link d'invito) e verifica che compaia in regia con numero e livello di batteria.
- [ ] Invia una chiamata di prova e un cue di prova a ogni gruppo (per esempio *balconata*, *cantina*).
- [ ] Prova una volta il cue PANIC e il cue di sicurezza per le luci di sala, così la squadra sa cosa fanno.

## Dopo lo spettacolo

- [ ] *Strumenti dello spettacolo → Rapporto* salva un file Markdown con totali, chiamate, messaggi, ingressi nelle zone e batteria per telefono, più la cronologia.
- [ ] Per lo spettacolo successivo usa *Azzera la memoria dell'hub* nel menu **Aa** se numeri e accoppiamenti devono ripartire da zero.

Documentato nella [guida all'uso](GUIDE.it.md); i limiti delle prove sono dichiarati nel README.
