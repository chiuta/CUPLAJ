# CUPLAJ — Korisnički priručnik

[English](GUIDE.md) · [Română](GUIDE.ro.md) · [Français](GUIDE.fr.md) · [Italiano](GUIDE.it.md) · [Español](GUIDE.es.md) · [Português](GUIDE.pt.md) · [Deutsch](GUIDE.de.md) · [Magyar](GUIDE.hu.md) · [Українська](GUIDE.uk.md) · [Romani čhib](GUIDE.rmy.md) · [Türkçe](GUIDE.tr.md) · [Qırımtatarca](GUIDE.crh.md) · [Русский](GUIDE.ru.md) · [Српски](GUIDE.sr.md) · [Slovenčina](GUIDE.sk.md) · [Български](GUIDE.bg.md) · **Hrvatski** · [Ελληνικά](GUIDE.el.md) · [ייִדיש](GUIDE.yi.md) · [Čeština](GUIDE.cs.md) · [Polski](GUIDE.pl.md) · [Հայերեն](GUIDE.hy.md) · [Русиньскый язык](GUIDE.rue.md) · [Shqip](GUIDE.sq.md) · [Македонски](GUIDE.mk.md) · [Esperanto](GUIDE.eo.md) · [Latina](GUIDE.la.md)

_Verzija: 1.10.0 · Zadnje ažuriranje: 2026-11-26_

## 1. Prije predstave

- Koristite jednu Wi‑Fi mrežu za sve telefone ili hotspot kontrolnog telefona. Na usmjerivačima isključite *client isolation*.
- Instalirajte APK, dodijelite dopuštenja za mikrofon i obavijesti te u izborniku **Aa** u aplikaciji odaberite *Keep the app alive* kako sustav ne bi uspavao aplikaciju.
- Napunite sve telefone; Kontrola prikazuje razine baterije i upozorava ispod 20 %.

## 2. Uloge i brojevi

- **Kontrola** — središte (hub); vidi sve, šalje cueove, spaja telefone. Broj 100.
- **Glumac** — treba PIN; može emitirati ekipi i nazvati bilo koga. Brojevi od 201 nadalje.
- **Gledatelj** — prima pozive, poruke i cueove; može govoriti samo ekipi. Šesteroznamenkasti brojevi.
- Kontrola može promijeniti bilo koji broj i dodijeliti skupine (na primjer *balkon*, *podrum*).

## 3. Korištenje telefona

- **1985** — podignite slušalicu (tipka), pričekajte ton, okrenite brojčanik; broj se sam bira nakon kratke stanke.
- **1995** — podignite, zatim koristite tipkovnicu; bilježnica navodi brojeve koje je dodala Kontrola.
- **2003** — utipkajte broj i pritisnite *Call*; poruke su ograničene na 160 znakova.
- Telefon koji zvoni može se javiti iz obavijesti, čak i na zaključanom zaslonu.

## 4. Zajednička linija u praksi

- Odaberite dva uređaja na kartici Control i pritisnite *Couple 2*, ili pritisnite *Auto pairs* za uparivanje svih slobodnih telefona.
- Koristite *Listen in* na Kontroli za nadzor linije bez da vas se čuje.
- Opcije omogućuju isključivanje slušanja susjeda, klika ili poruka između telefona.

## 5. Cueovi

- Odaberite cilj (svi, gledatelji, glumci, odabrani uređaji, skupina, jedan broj), vrstu i tekst, zatim *Send cue*.
- Primjeri: `Mother;204455` dodaje kontakt; `1;It is nearly midnight` zacrnjuje zaslon uz blijedi tekst; `Dr. Voss;204455;Come to the cellar` pravi fantomski poziv koji govori kad se javi.

## 6. Scenarij

- Izgradite predstavu kao korake s ciljem, vrstom, tekstom i odgodom. **GO** šalje sljedeći korak; **PLAY** automatski izvodi ostatak od odabranog koraka.
- Izvezite scenarij kao JSON i uvezite ga na drugom kontrolnom telefonu.

## 7. Rješavanje problema

- *No hubs found* — provjerite je li mreža ista, isključite client isolation ili upišite adresu huba.
- *Wrong PIN / room code* — Kontrola prikazuje oboje na početnom zaslonu.
- *Port busy* — zatvorite svaku drugu aplikaciju koja koristi port 8470.
- *Silent calls* — provjerite dopuštenje za mikrofon i prekidač zvučnika na kartici Voice.

## 8. Internet, VoIP i mobilna mreža (1.1)

- **Mrežni ključ** — na početnom zaslonu uključite *Encrypted link*; Kontrola prikazuje ključ (xxxx‑xxxx‑xxxx‑xxxx). Upišite ga u polje *Network key* na svakom drugom telefonu. Bez ispravnog ključa hub odbija vezu. Koristite ga kad god promet izlazi iz vaše lokalne mreže.
- **S interneta** — na usmjerivaču proslijedite TCP 8470 i UDP 8472 na kontrolni telefon i upišite javnu adresu (`host` ili `host:port`) u polje *Hub address*. Na mobilnim podacima ne treba ništa drugo.
- **P2P** — na kartici Control opcija *Direct calls* kruži između isključeno / samo lokalna mreža / bilo gdje. *Anywhere* omogućuje dvama telefonima da saznaju javni IP jedan drugoga; Kontrola ne može nadzirati, utišati ni prekinuti poziv dok je izravan (automatski se vraća na relej kad je to potrebno).
- **SIP linija** — Settings → *VoIP / SIP line…*: poslužitelj, korisnik, lozinka, neobvezna domena i interni broj za dolazne pozive (zadano 100). Za primjenu ponovno pokrenite hub. Osoblje bira `0` + vanjski broj; gledatelji ne mogu upućivati vanjske pozive. Svaki poziv ograničen je na 15 minuta. SIP i RTP nisu šifrirani.
- **SMS** — Settings → *SMS gateway* (potrebna je SIM kartica i SMS dopuštenja). Osoblje na kartici Messages bira *SMS to a real phone number*; dolazni SMS-ovi pojavljuju se osoblju kao poruke od *SMS*. Ograničenje: 20 u minuti. Primjenjuju se naknade operatera.
- **Pravi poziv** — cue *real phone call* otvara birač telefona s brojem. Android ne dopušta aplikaciji da usmjeri mobilni poziv u zajedničku liniju, pa se zvuk GSM poziva ne može premostiti; za to koristite SIP liniju.

## 9. Povezivanje bez usmjerivača (1.2)

- **Isti hub, bilo koja veza** — pozivi, zajednička linija, cueovi, šifriranje i PIN rade jednako preko svake veze; mijenja se samo način na koji telefon dolazi do huba.
- **Hotspot, USB tethering, Ethernet** — svaka veza koja telefonima daje IP mrežu radi bez postavljanja; koristite adresu ili pustite da se hub pronađe.
- **Bluetooth** — na kontrolnom telefonu pokrenite hub s *Bluetooth link: ON* i pritisnite *Make visible by Bluetooth*. Na ostalim telefonima pritisnite *Find via Bluetooth* i odaberite kontrolni telefon (🔵). Domet je kratak i na jedan hub stane oko 7 telefona; glas se automatski komprimira. Uparivanje nije potrebno; pristup i dalje štite PIN, kôd sobe i mrežni ključ.
- **Wi‑Fi Direct** — na kontrolnom telefonu pokrenite hub s *Wi‑Fi Direct group: ON*. Na ostalim telefonima pritisnite *Find Wi‑Fi Direct* i odaberite kontrolni telefon (📡); kontrolni telefon može tražiti da prihvatite svaki telefon. Nakon pridruživanja hub se pojavljuje na popisu. Telefoni obično ne mogu ostati na svojoj uobičajenoj Wi‑Fi mreži dok su u Wi‑Fi Direct skupini, a neki modeli ne podržavaju da kontrolni telefon bude i jedno i drugo.
- **mDNS** — hub se također najavljuje putem mDNS/DNS‑SD (🌐), što ga pronalazi na mrežama koje blokiraju uobičajeno emitiranje (broadcast).
- **Nije uključeno** — Wi‑Fi Aware (malo telefona ga podržava) i Googleov Nearby Connections (treba Google Play Services, što se ova trade‑free aplikacija izbjegava). Bluetooth Low Energy prespor je za glas.

## 10. Plug and play (1.3)

- **Kontrolni telefon** — odaberite *Control*, zatim *Start the hub*. Uz uključen *Plug & play* (zadano) CUPLAJ otvara Wi‑Fi / hotspot, mDNS, Bluetooth i Wi‑Fi Aware te stvara Wi‑Fi Direct skupinu kad nema Wi‑Fi mreže. Prihvatite jedini zahtjev za dopuštenje. Settings prikazuje aktivne veze.
- **Ostali telefoni, najlakše** — na kontrolnom telefonu Settings → *Share invitation for spectators* (ili *actors*); pošaljite poveznicu bilo kojom aplikacijom. Tko god je dodirne s instaliranim CUPLAJ-om, bit će konfiguriran (adresa, ključ, PIN, soba) i spojen.
- **Ostali telefoni, bez poveznice** — odaberite ulogu i dodirnite *Find and join automatically*. CUPLAJ istodobno pretražuje svaku vezu (Wi‑Fi, mDNS, Bluetooth, Wi‑Fi Direct, Wi‑Fi Aware) i spaja se na najbolji hub koji nađe: prvo lokalna mreža, Bluetooth zadnji.
- **Wi‑Fi Aware** — telefoni koji ga podržavaju pronalaze jedni druge bez usmjerivača i bez postavljanja. Mnogi telefoni ga ne podržavaju; ništa se ne kvari ako ga vaš nema.
- **Sigurnost** — pozivnica može napraviti samo gledatelja ili glumca, nikad kontrolni telefon. Poveznice sadrže ključ i PIN, zato ih šaljite samo ljudima koje pozivate.

## 11. Ojačano + AIR (1.4)

- **Sigurniji hub** — nasumični 6‑znamenkasti PIN, svježi ključ za svaku vezu, ograničenja za neautentificirane veze i veličinu poruke, zaključavanje nakon ponovljenih pogrešnih PIN‑ova te potvrda prije primjene bilo koje poveznice pozivnice.
- **LUMEN (svjetlo)** — kontrolni telefon bljeska svjetiljkom; drugi telefon promatra stražnjom kamerom. Zatamnite prostoriju, 1–3 m, usmjerite svjetiljku prema kameri. Sporo (nekoliko sekundi), ali radi kroz svaki zid šuma.
- **SONUS (zvuk)** — zvučnik svira tonski kôd, gotovo ultrazvučan (nečujan većini odraslih) ili čujan; drugi telefon sluša mikrofonom. Prenosi cueove i pozivnicu za hub (adresa i PIN).
- **TACTUS (vibracija)** — vibracijski motor šalje kratke i duge impulse; drugi telefon koji leži na istoj površini osjeti ih akcelerometrom. Radi u tišini i mraku, prenosi kratke cueove.
- **Korištenje** — Settings → *Air links*: uključite slušatelje koje želite (kamera / mikrofon / akcelerometar; telefon traži dopuštenje), zatim na kontrolnom telefonu pritisnite tipku za slanje. Paketi nose kratku autentifikacijsku oznaku izvedenu iz mrežnog ključa i ne mogu se ponovno reproducirati.

## 12. Upravljanje predstavom (1.5)

- **Zajednički trenutak** — počnite tekst cuea s `@3.5;` da se aktivira za 3,5 s od sada na svim telefonima odjednom. Telefoni usklađuju sat s hubom pri spajanju i svake minute; cue koji kasni više od 10 s odbacuje se umjesto da se aktivira zastarjel.
- **PANIC** — vrsta cuea *PANIC: stop everything* utišava zvonjenje, vibraciju, govor, zvučne efekte, crne i obojene zaslone, lažne pozive i cueove na čekanju. Radi i preko AIR‑a.
- **Boja** — `#RRGGBB;seconds;pulses per second` ispunjava zaslon. Impulsi su ograničeni na 2 u sekundi radi gledatelja osjetljivih na svjetlo; dugi pritisak na zaslon zatvara ga.
- **Anketa** — `question;option 1;option 2;…` pita gledatelje i glumce; svaki telefon dobiva jedan glas (promjenjiv). *End poll* prikazuje rezultat kontrolnom telefonu. Ankete mogu biti koraci u scenariju.
- **Isporuka** — nakon svakog cuea kontrolni telefon prikazuje *sent to N of M phones online*. **Hardverski PTT** — Settings → *Hardware PTT key* pretvara tipku slušalica i pojačavanje glasnoće u tipku „pritisni i govori” dok je aplikacija u prvom planu.

## 13. Mediji, OSC, prioritet (1.6)

- **PA prioritet** — dok kontrolni telefon (ili glumac) govori svima, svaki drugi zvuk na telefonima pada na 30 % i glatko se vraća. Settings → *PA priority* ga isključuje.
- **Medijski cueovi** — na kontrolnom telefonu, kartica Cue → *Send a file…* bira sliku, video ili audio datoteku (do 8 MB) i šalje je u dijelovima odabranim telefonima; svaki telefon provjerava veličinu i kontrolni zbroj te zanemaruje oštećenu datoteku. Zatim koristite vrste cuea *Image on screen*, *Video on screen* ili *Audio clip* (ostavite tekst praznim za zadnju datoteku, ili `code;seconds`). Dugi pritisak zatvara sliku ili video. Telefoni koji se pridruže kasnije nemaju datoteku: pošaljite je ponovno.
- **OSC izlaz** — Settings → *OSC*: svaki cue šalje se i kao `/cuplaj/cue <to> <kind> <text>` preko UDP‑a na rasvjetni ili zvučni pult, QLab ili Companion.
- **OSC ulaz** — pult može slati `/cuplaj/<hub PIN>/go`, `/panic`, `/stop` ili `/cue <to> <kind> <text>` na kontrolni telefon (zadani port 8473). PIN u adresi jedina je zaštita: održavajte mrežu predstave privatnom. Prihvaća se najviše 20 poruka u sekundi.
- **Nije uključeno** — iOS (samo Android), programski feed i više od postojećih skupnih kanala.

## 14. Pametna predstava (1.7)

- **Zone** — stavite telefon u prostoriju (ili ga držite u džepu lika), Settings → *Air links* → *Zone beacon* i dodirujte dok ne prikaže broj zone 1–9: svakih 7 s svira gotovo ultrazvučni kôd nečujan većini. Telefoni publike s uključenim *Listen: SONUS* javljaju koju zonu čuju; kontrolni telefon prikazuje 📍 pokraj njihova imena. Tišina od 30 s znači da su otišli.
- **Pravila** — kontrolni telefon, Settings → *Rules*, jedno po retku: `zone 3 once > self | text | Welcome, {name}`, `pollwin 1 > all | color | #00ff00;3`, `meter noise 70 > all | blackout | 1;`, `pollwin 2 > all | goto | Ending B`. *self* je osoba koja je aktivirala pravilo; `goto` skače u scenariju na korak po imenu ili broju, pa anketa može birati priču.
- **Mjerač mase** — na kartici cue: *Measure noise* ili *movement* 5 s na odabranim telefonima. Svaki telefon šalje samo broj 0–100, nikad zvuk. Vidite prosjek, vrh i koliko ih je odgovorilo, a pravila mogu reagirati.
- **Glasovni efekti** — odaberite telefone na popisu Kontrole, *Voice effect…*: robot, stari radio, jeka, dubok, visok, lo‑fi. Efekt se primjenjuje na tom telefonu prije slanja, pa svatko tko ga čuje dobiva isti glas.
- **Titlovi i jezici** — vrsta cuea *Caption* prikazuje velike titlove; svaki tekstualni cue može nositi `en=Hello|ro=Salut|fr=Bonjour` i svaki telefon koristi svoj jezik (zatim engleski, zatim prvi). `{name}` i `{number}` postaju ime i broj telefona koji prima.

## 15. Scenski alati (1.8)

- **Svjetla i glazba** — vrste cuea *dmx* (`0;1=255,2-4=128;2000` = univerzum 0, kanal 1 na punom, kanali 2–4 na pola, prijelaz 2 s) i *midi* (`note 60 127`, `cc 7 100`, `pc 5`, `mmc play`) izvode se na kontrolnom telefonu: Settings → *Art‑Net / DMX output* šalje Art‑Net (UDP 6454) čvoru ili pultu na istoj Wi‑Fi mreži; MIDI ide na prvi pronađeni USB/Bluetooth MIDI uređaj.
- **Val** — počnite tekst cuea s `~150;` (nakon eventualnog `@3;`) i hub ga šalje telefonima jedan za drugim po redoslijedu brojeva, u razmaku od 150 ms: mreškanje kroz prostoriju.
- **Igra šapatom** — *Show tools → Whispering game*: upišite poruku i brojeve telefona redom; svaka osoba vidi što je prethodna proslijedila, može to promijeniti i proslijediti dalje. Kontrolni telefon dobiva original i svako izobličenje.
- **Podijeljena tajna** — fraza se dijeli riječ po riječ među telefonima; tko prvi izgovori cijelu frazu (Settings → *Say the secret phrase*) rješava je; kontrolni telefon dobiva obavijest tko, a okidač pravila `solved` može aktivirati cue (npr. otvaraju se vrata).
- **Duhovna vrpca** — snimite do 60 s mikrofona jednog telefona na hubu i kasnije je reproducirajte bilo kojoj skupini, kao glas niotkuda (rezervirani izvor 253).
- **Svjetla dvorane** — vrsta cuea *house*: zaustavlja sve (kao PANIC), vibrira, prikazuje bijeli zaslon i smirenu poruku. **Morse** — vrsta cuea *morse* vibrira tekst morseovom abecedom.
- **Izvješće** — *Show tools → Report*: Markdown datoteka s ukupnim zbrojevima, pozivima/porukama/ulascima u zone/baterijom po telefonu i cjelovitom vremenskom crtom, dijeli se s bilo kojom aplikacijom.
- **Ograničenja i sigurnost (1.8)** — val nikad ne traje dulje od 20 s (korak se smanjuje za velike prostorije; najviše 4 vala odjednom); telefon u igri šapatom koji ne odgovori u 90 s preskače se; podijeljena tajna traži frazu od najmanje 2 riječi i 4 latinična slova ili znamenke (provjera pogotka zanemaruje velika/mala slova, dijakritike i interpunkciju); jedna reprodukcija duhovne vrpce odjednom; Morse se prekida na 45 s; Art‑Net ne šalje ništa do prvog *dmx* cuea (tako da uključivanje ne može zamračiti opremu) i drži do 8 univerzuma; *dmx* i *midi* rade samo na kontrolnom telefonu (cueovi i scenariji tamo), ne kao radnje pravila.

## 16. Referenca cueova (sve vrste)

- **Prefiksi** — `@3.5;` aktivira cue nakon 3,5 s na svim telefonima odjednom; `~150;` (nakon `@…;`) šalje ga telefonima jedan za drugim, u razmaku od 150 ms; `en=Hello|ro=Salut` bira jezik svakog telefona; `{name}` i `{number}` zamjenjuju se na svakom telefonu.
- **`text`** — Tekst na zaslonu: tekst prikazan preko cijelog zaslona
- **`vibrate`** — Vibracija: trajanje u ms (npr. 800)
- **`ring`** — Zvonjenje: (tekst nije potreban)
- **`flash`** — Bljesak: trajanje u ms (npr. 1500)
- **`speaker`** — Zvučnik: 1 = uključen, 0 = isključen
- **`contact`** — Dodaj kontakt: Ime;broj (npr. Mother;204455)
- **`era`** — Promijeni eru: 1985, 1995, 2003, 2025, 2045 ili 2080 (ili popis: 1985,2080;4000)
- **`say`** — Izgovoreni glas: tekst koji treba izgovoriti
- **`sound`** — Zvučni efekt: bell, siren, knock, static
- **`blackout`** — Crni zaslon: 1;tekst ili 0
- **`fakecall`** — Fantomski poziv: Ime;broj;izgovorene riječi
- **`realcall`** — Pravi telefonski poziv (otvara birač): broj za biranje, npr. +40721000111
- **`panic`** — PANIC: zaustavi sve: (bez teksta)
- **`color`** — Boja preko cijelog zaslona: #RRGGBB;sekunde;impulsa u sekundi (najviše 2)
- **`poll`** — Anketa (glasanje publike): pitanje;opcija 1;opcija 2;… (2–6 opcija)
- **`pollend`** — Završi anketu i prikaži rezultat: (bez teksta)
- **`image`** — Slika na zaslonu: kôd datoteke;sekunde (prvo pošaljite datoteku; prazno = zadnja datoteka)
- **`video`** — Video na zaslonu: kôd datoteke;sekunde (prvo pošaljite datoteku; prazno = zadnja datoteka)
- **`clip`** — Audio isječak: kôd datoteke;sekunde (prvo pošaljite datoteku; prazno = zadnja datoteka)
- **`caption`** — Titl (podnapis na zaslonu): tekst, ili en=Hello|ro=Salut|fr=Bonjour (svaki telefon prikazuje svoj jezik; {name} = ime telefona)
- **`dmx`** — Svjetla: Art‑Net/DMX (telefon Regie): univerzum;kanal=vrijednost,raspon=vrijednost;prijelaz u ms — npr. 0;1=255,2-4=128;2000
- **`midi`** — MIDI izlaz (telefon Regie): note 60 127 [ch] · off 60 [ch] · cc 7 100 [ch] · pc 5 [ch] · mmc play|stop|record
- **`morse`** — Morseov kôd vibracijom: tekst za otkucavanje (slova i znamenke; ~ 60 znakova)
- **`house`** — Svjetla dvorane (sigurnost: zaustavi + bijeli zaslon): (neobvezna) poruka prikazana na bijelom zaslonu
- **Okidači i radnje pravila** — Jedno pravilo po retku: ‹kada› > ‹tko› | ‹vrsta cuea› | ‹tekst›. Kada: `zone 3 [once]`, `pollwin 0` (pobjednička opcija, od 0), `meter noise|motion 70` (prosjek ≥ 70). Tko: all, staff, spectators, actors, self (onaj koji je aktivirao), num:/id:/grp:. Vrsta cuea `goto` skače na korak scenarija po imenu ili broju. Tekst može koristiti {name}. Također `solved` (podijeljena tajna je pogođena).

## 17. Zasloni i tipke (točno kao u aplikaciji)

- **Voice** — `ANNOUNCEMENT to all the phones` · `TALK TO THE CREW ONLY`
- **Control** — `Number` · `Group` · `Couple 2` · `Uncouple` · `Auto pairs` · `Listen in` · `Mute` · `Forget` · `Log` · `Call` · `Era …` · `Neighbour listening: …` · `Click on lift: …` · `Messages between phones: …` · `Direct calls (P2P): …` · `Send cue` · `Measure noise (5 s)` · `Measure movement (5 s)` · `Voice effect for selected phones…` · `Send a file (image, video, audio) to the selected phones…` · `Show tools: chain, secret, tape, report`
- **Script** — `Add step` · `GO ▶` · `⏮ Start` · `Delete` · `Export` · `Import`
- **Settings (izbornik Aa)** — `TEXT SIZE` · `Keep the app alive (battery optimisation)` · `🔍 Find and join automatically` · `Find via Bluetooth` · `Find Wi‑Fi Direct` · `Make visible by Bluetooth (5 min)` · `Share invitation for spectators` · `Share invitation for actors` · `VoIP / SIP line…` · `Air links: light, sound, vibration` · `Zone beacon (this phone, speaker): …` · `OSC: lighting / sound desks, QLab…` · `Art‑Net / DMX output (lights)` · `Rules: zone, poll, crowd → cue` · `PA priority: other sounds duck while the control phone speaks` · `Hardware PTT key: on (headset button, volume up)` · `Say the secret phrase` · `Reset the hub's memory (numbers, couplings)` · `About CUPLAJ` · `Exit`
- Opcije u Settings i Control prikazuju i svoje stanje (uključeno/isključeno).

## 18. iPhone i iPad (iOS)

- iOS aplikacija je potpuni klijent i može također voditi predstavu (Control). Govori isti protokol, pa se Android i iOS telefoni slobodno miješaju.
- Izgradnja: otvorite `ios/` (XcodeGen: `cd ios && xcodegen generate`), postavite svoj tim za potpisivanje u Xcodeu i pokrenite. Još ne postoji izdanje za App Store ni TestFlight.
- Uključeno: pozivi i zajednička linija, cueovi, scenarij, ankete, pravila, mjerač, mediji, razglas, Art‑Net, MIDI, OSC, izravni P2P zvuk, SIP pristupnik, CUPLAJ‑AIR (svjetlo, zvuk, vibracija) i zvuk u pozadini.
- Nemoguće na iOS‑u (nema javnog API‑ja): Bluetooth RFCOMM, Wi‑Fi Direct, tihi SMS i pristupnik telefonskih poziva. Koristite hotspot iPhonea ili zajedničku Wi‑Fi mrežu; cue *real call* otvara birač.
- Držite aplikaciju otvorenom s uključenim zaslonom, a kontrolni telefon priključen na punjenje. Dosad su pokrenute samo izgradnje za simulator i automatizirani testovi — **još nije isprobano na pravim iPhoneima**.

---

[← README](../README.md)
