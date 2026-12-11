# CUPLAJ — recenzie comparativă exhaustivă și idei noi

11 decembrie 2026 · scrisă pentru versiunea 1.10.0; starea ideilor este ținută la zi mai jos.

## Verdict pe scurt

CUPLAJ 1.10.0 rămâne singurul produs găsit care transformă telefoanele publicului într-o centrală telefonică simulată, cu linii cuplate, condusă de un telefon de regie. Nicio aplicație comparată nu are șase epoci telefonice, zone prin sunet sau semnale fără rețea. Slăbiciunea principală este aceeași ca la 1.8: nimic nu a fost rulat pe o flotă de telefoane reale.

- **Unic:** telefonia de tip cuplaj, epocile 1985–2080, cue-urile prin lumină, sunet și vibrație (AIR), jocurile de public.
- **La nivel comparabil:** lista de cue-uri, OSC, sondaje, sincronizarea ceasului, prioritatea PA.
- **Mai slab:** instalarea (APK din afara magazinului, IPA nesemnat), un singur hub fără rezervă, lipsa unui editor vizual, zero probe pe teren.
- **Recenzia este o autoevaluare.** Am scris cea mai mare parte a codului, iar datele despre celelalte aplicații vin doar din paginile lor publice, citite în decembrie 2026.

Documentul propune 20 de idei noi. Niciuna nu este implementată; primele patru din ordinea recomandată repară slăbiciuni, restul adaugă lucruri pe care nu le-am găsit în descrierile celorlalte produse.

## Ce este CUPLAJ azi

CUPLAJ este o aplicație gratuită pentru Android (Kotlin) și iPhone/iPad (Swift), în 8 limbi, fără conturi și fără cloud. Un telefon de regie pornește hubul, iar actorii și spectatorii se conectează prin hotspot sau Wi‑Fi.

| Zonă | Ce există în 1.10.0 | Stare reală |
| --- | --- | --- |
| Telefonie | Numere, apel, sonerie, linii cuplate, ascultare și intervenție din regie, grupuri, PA cu prioritate | Testat doar în software |
| Epoci | 1985 disc, 1995 taste, 2003 mobil, 2025 smartphone, 2045 purtabile, 2080 minte comună; cue „călătorie în timp” | Neîncercat pe telefoane reale |
| Cue-uri | Peste 24 de tipuri: text, lumină, sunet, vibrație, imagine, video, subtitrări pe limbă, Morse, val, apel fals | Fișierele ajung doar la telefoanele conectate în acel moment |
| Fără rețea | Bluetooth, Wi‑Fi Direct, Wi‑Fi Aware (numai Android); AIR prin lanternă, sunet, vibrație | Depinde mult de modelul telefonului |
| Public | Sondaje, zone prin baliză aproape ultrasonică, reguli, contor de zgomot și mișcare, efecte de voce | Netestat cu public |
| Jocuri | Telefonul fără fir, secretul împărțit, banda‑fantomă, raport după spectacol | Cele mai expuse la erori |
| Scenă | OSC intrare și ieșire, Art‑Net/DMX și MIDI la ieșire | Fără pupitru sau aparat MIDI real |
| Punți | Gateway SIP, gateway SMS (Android) | Netestat pe rețele reale |
| Securitate | PIN, PBKDF2, AES‑128‑GCM, limite pe cadre | Neauditat independent |
| Distribuție | APK și IPA nesemnat în release 1.10.0 | Play Protect avertizează; iOS cere AltStore, Sideloadly sau Xcode |

Suita are peste 250 de verificări automate pe JVM și teste Swift pe macOS. Ele acoperă logica, nu latența audio, bateria sau comportamentul unui Wi‑Fi aglomerat.

## Aplicațiile similare și ideile înrudite

Cele comparate rezolvă probleme vecine, nu aceeași problemă. Coloana a treia arată ideea care apare și în CUPLAJ; produsele sunt cele din `docs/COMPARISON.md` și `docs/REVIEW.md`, plus cele găsite la această recenzie.

| Familie și exemple | Ce fac | Ideea regăsită în CUPLAJ | Ce face CUPLAJ diferit |
| --- | --- | --- | --- |
| Cue playere de operator: [QLab](https://en.wikipedia.org/wiki/QLab), [QLab Remote](https://apps.apple.com/us/app/qlab-remote/id642520727), Go Button, MiX16, SOLOstudio | Rulează cue-uri audio, video și lumini de pe aparatul operatorului; QLab 5 are 25 de tipuri de cue | Lista de cue-uri, GO, PANIC, întârzieri, OSC și MIDI | Cue-urile se execută pe telefoanele publicului, nu pe boxele operatorului |
| Telefonul ca decor: [Augmented Theatre](https://apps.apple.com/app/id1135946050), [LAIT](https://news.illinois.edu/dance-professor-uses-cellphone-app-to-bring-audience-into-theatrical-performances/), Theatre Engine | Lumină, sunet, video și text pe telefoane, comandate din cabină; LAIT a făcut telefoane să sune la comandă | Cue-uri de lumină, sunet, text, imagine, video | Hubul este un telefon, nu un Mac sau un server; există și telefonie între spectatori |
| Spectacole de lumini din public: [Concert FX](https://apps.apple.com/lb/app/concert-fx/id6466376631), [Zouk Sync](https://apps.apple.com/us/app/zouk-sync/id6761167668), [LightUp Crowd](https://apps.apple.com/app/id6745174049), Live Light, CrowdScreen | Ecrane și lanterne sincronizate; Concert FX se sincronizează prin sonorizarea sălii, Zouk prin ceas de tip NTP | Sincronizarea ceasului, cue-ul „val”, semnalul prin sunet (AIR SONUS) | Semnalele AIR sunt autentificate și funcționează fără nicio rețea |
| Intercom și push‑to‑talk: [Unity Intercom](https://www.similarweb.com/app/google/com.audivero.unity), Zello | Canale de voce pentru echipe; Unity are atenuare cu prioritate și tally | Grupuri de voce, PA cu prioritate, buton PTT extern | Vocea este materie de spectacol: efecte, ascultare, linii cuplate |
| Participarea publicului: Livecube, aplicații de vot | Publicul trimite răspunsuri prin Wi‑Fi local și o adresă web | Sondaje, reguli declanșate de rezultat | Rezultatul poate ramifica scenariul regiei |
| Spectacole pe telefonie reală: [After the Tone](https://www.twilio.com/en-us/blog/archive/2013/twilio-sms-in-the-theatre-after-the-tone-html), [Root Experience](https://customers.twilio.com/en-us/root-experience) | SMS-uri și apeluri reale către public, prin Twilio | Gateway SIP și SMS, apel fals | Rețeaua proprie nu cere numere de telefon, cost pe mesaj sau internet |
| Audio de asistență: Sennheiser MobileConnect | Un flux audio către telefoane | Canalul PA | Flux în ambele sensuri |

Listările Unity Intercom nu se potrivesc între ele: pagina Google Play citită acum indică 6 canale și cel mult 58 de utilizatori, iar comparația din noiembrie nota 128 de canale și 63 de utilizatori din App Store. Cifra depinde probabil de licența serverului.

## Comparație funcție cu funcție

CUPLAJ câștigă la originalitate și la lucrul fără infrastructură și pierde la maturitate, instalare și probe pe teren. „Nedeclarat” înseamnă că funcția lipsește din descrierea publică a produsului, nu că lipsește sigur din produs.

| Funcție | CUPLAJ 1.10.0 | Cel mai apropiat produs | Judecată |
| --- | --- | --- | --- |
| Rețea telefonică simulată, linii cuplate, ascultare din regie | Da, funcția centrală | Nedeclarat nicăieri | Unic |
| Epoci telefonice comutate în direct | Șase, cu sonerii, limite de mesaj și gesturi proprii | Nedeclarat nicăieri | Unic |
| Cue-uri pe telefoanele publicului | Peste 24 de tipuri | Augmented Theatre: lumină, sunet, video, text | Mai lat, mai puțin probat |
| Media sincronizată și pentru cei sosiți târziu | Nu; fișierul ajunge doar la cei conectați | Augmented Theatre livrează media din Dashboard | Mai slab |
| Sincronizare la același moment | Ceas comun și `@sec;` | Zouk Sync declară sincronizare sub o milisecundă | Nemăsurat la CUPLAJ |
| Semnal fără nicio rețea | Lanternă, sunet, vibrație, autentificate | Concert FX, prin sonorizarea sălii | Mai variat, netestat |
| Zone în spațiu fără GPS | Balize sonore și reguli | Nedeclarat nicăieri | Unic |
| Jocuri de public cu voce și mesaje | Patru jocuri | Concert FX: trivia și selfie | Original |
| Sondaje | Da, cu ramificare | Livecube, funcția lor centrală | Comparabil |
| Voce pe canale | Grupuri, PA cu prioritate | Unity Intercom: canale, tally, flux de program | Mai slab pentru echipe tehnice |
| Integrare cu pupitre | OSC, Art‑Net, MIDI, doar formate verificate | QLab, MiX16, SOLOstudio: ani de folosire | Mai slab |
| Editor de spectacol | Listă text și butoane | QLab: editor complet, previzualizare | Mult mai slab |
| Hub și rezervă | Un telefon, fără preluare automată | Servere desktop, de obicei dublate | Risc major |
| Instalare pentru public | APK din afara magazinului; IPA nesemnat | Aplicații din magazin sau o adresă web | Mult mai slab |
| Platforme | Android și iOS, cu limite pe iOS | Majoritatea doar iOS sau Mac | Mai larg pe hârtie |
| Cost și licență | Gratuit, sursă deschisă, fără cont | Gratuit cu achiziții sau server plătit | Mai bun |
| Documentație | 8 limbi, protocol scris, audit | Variabil | Mai bună, traduceri nerevizuite |

## Slăbiciuni și riscuri

Riscul cel mai mare nu este o funcție lipsă, ci lipsa oricărei dovezi pe aparate reale. Celelalte riscuri decurg din el sau din felul în care ajunge aplicația la public.

1. **Nicio probă pe teren.** Latența audio, bateria, soneriile noi, detectorul de scuturare, balizele sonore și comportamentul cu 30 de telefoane pe un hotspot sunt necunoscute.
2. **Instalarea oprește publicul la ușă.** Un spectator nu va instala un APK cu avertisment Play Protect și nici un IPA prin AltStore. Produsele din familia Livecube cer doar o adresă web.
3. **Un singur hub.** Dacă telefonul de regie se blochează sau rămâne fără baterie, spectacolul se oprește.
4. **Suprafață prea mare.** Șase epoci, peste 24 de cue-uri, patru jocuri, trei punți. Un regizor va folosi cinci dintre ele și trebuie să le găsească repede.
5. **Fără editor vizual și fără repetiție simulată.** Spectacolul se scrie ca text; nu există cronologie, previzualizare sau public virtual.
6. **iOS incomplet.** Fără Bluetooth, Wi‑Fi Direct și gateway SMS; aplicația nu a rulat pe un iPhone real.
7. **Semnarea.** Cheia stabilă există, dar secretele trebuie puse în GitHub pentru ca versiunile viitoare să se instaleze peste cele vechi.
8. **Autoevaluare.** Auditul și recenziile au același autor ca și codul. Traducerile nu au fost citite de vorbitori nativi.
9. **Viață privată.** Ascultarea din regie, banda‑fantomă și contorul de zgomot cer un anunț clar către public și un acord la intrare; aplicația nu impune încă acest pas.

## Idei noi propuse

Sunt 20 de propuneri, niciuna implementată. Primele patru repară slăbiciuni; celelalte 16 nu apar în descrierile publice ale produselor comparate, ceea ce nu dovedește că nu există nicăieri.

### Temelie: fără ele restul nu ajunge la public

| Nr. | Idee | Ce face | Pe ce se sprijină | Dificultate |
| --- | --- | --- | --- | --- |
| 1 | **Sala‑fantomă** | Un public virtual de 10–200 de telefoane simulate care sună, răspund, votează și se mișcă între zone, pentru repetiții și teste de încărcare fără aparate | Clientul existent, rulat fără interfață | Medie |
| 2 | **Hub‑umbră** | Un al doilea telefon primește continuu starea hubului și preia în câteva secunde dacă regia dispare; telefoanele se reconectează singure | Protocolul și descoperirea existente | Mare |
| 3 | **Spectator fără instalare** | Hubul servește o pagină web locală; spectatorul scanează un cod QR și primește cue-uri, mesaje și sondaje în browser. Vocea rămâne în aplicație într-o primă etapă | Server HTTP și WebSocket în hub | Mare |
| 4 | **Partitura** | Editor vizual pe cronologie, cu piste pe grupuri și previzualizare în sala‑fantomă; „modul simplu” arată doar cinci cue-uri alese | Lista de cue-uri și importul existent | Medie |

### Telefonia ca dramaturgie

| Nr. | Idee | Ce face | Pe ce se sprijină | Dificultate |
| --- | --- | --- | --- | --- |
| 5 | **Centrala cu fișe (epoca 1935)** | Un actor sau un spectator devine telefonista: vede apelurile ca beculețe și le leagă trăgând cabluri pe ecran; poate întârzia, asculta sau lega greșit | Rutarea hubului, o a șaptea epocă | Medie |
| 6 | **Fire încrucișate** | Regia stabilește ce linii „stau în același cablu”; în acele apeluri se aude slab, intermitent, o altă convorbire. Indiciile ajung la spectatori prin accident regizat | Mixerul audio al hubului | Medie |
| 7 | **Starea liniei** | Calitatea devine cue: pârâituri, ecou, ton de ocupat, „toate circuitele sunt ocupate”, legătură care cade la un cuvânt anume | Efectele de voce existente | Mică |
| 8 | **Servicii speciale** | Numere scurte cu roboți de epocă: ora exactă, informații, deranjamente, mesagerie vocală. Fiecare este un arbore de replici înregistrate, parcurs din taste | Banda‑fantomă, tastatura | Medie |
| 9 | **Vecinul de cuplaj** | Când linia e ocupată, vecinul poate bate în furcă, poate asculta (ceilalți aud un clic) sau poate ceda. Hubul ține o „reputație de vecin” folosită de reguli | Liniile cuplate, motorul de reguli | Mică |
| 10 | **Clicul din receptor** | Ascultarea din regie lasă un semn discret, reglabil; spectatorii atenți îl pot recunoaște și pot trece la vorbit în cod. Supravegherea devine joc, nu doar unealtă | Ascultarea existentă | Mică |
| 11 | **Telefonul public cu fise** | Apelurile costă fise virtuale, câștigate prin sarcini, sondaje sau zone. Raritatea obligă publicul să împrumute, să negocieze, să sune scurt | Reguli, zone, sondaje | Medie |
| 12 | **Greșeală de număr** | Hubul leagă intenționat doi necunoscuți aleși după zonă sau răspuns la sondaj, cu scuza unui număr greșit | Reguli, rutare | Mică |

### Timp și spațiu

| Nr. | Idee | Ce face | Pe ce se sprijină | Dificultate |
| --- | --- | --- | --- | --- |
| 13 | **Apel peste timp** | O convorbire între două epoci trece printr-o întârziere și un filtru: mesajul din 2080 ajunge în 1985 ca bandă veche, iar răspunsul pleacă înapoi abia la următorul cue | Epocile, banda‑fantomă | Medie |
| 14 | **Priza de telefon** | Etichete NFC lipite pe decor sunt prize: telefonul are ton doar cât stă pe priza lui, iar mutat pe alta primește alt număr și altă linie | NFC pe Android și iOS; de verificat pe aparate | Medie |
| 15 | **Orchestra de sonerii** | Fiecare telefon cântă o singură notă; hubul împarte un fișier MIDI pe telefoane după zonă, iar melodia se plimbă prin sală | Ceasul comun, zonele, soneriile | Medie |
| 16 | **Atingerea receptoarelor** | Două telefoane apropiate își trec un secret sau un număr prin sunet aproape ultrasonic, fără rețea | AIR existent | Mică |
| 17 | **Sala care respiră** | Contorul de zgomot și mișcare conduce continuu un parametru: luminozitatea ecranelor, ritmul soneriilor sau un canal DMX | Contorul, regulile, Art‑Net | Mică |

### Memorie și acces

| Nr. | Idee | Ce face | Pe ce se sprijină | Dificultate |
| --- | --- | --- | --- | --- |
| 18 | **Factura telefonică** | La final fiecare spectator primește pe telefon o factură în stilul epocii: cu cine a vorbit, cât, ce a ratat. Suvenir personal, generat local | Raportul după spectacol | Mică |
| 19 | **Mesaj în sticlă** | Un spectator lasă un mesaj vocal pentru publicul de mâine; hubul îl păstrează și îl livrează la reprezentația următoare | Banda‑fantomă, export | Mică |
| 20 | **Convorbirea citită** | Transcriere pe aparat a apelului pentru spectatorii surzi și, invers, text rostit pentru cei nevăzători; fără internet | Recunoașterea vorbirii din sistem, calitate de verificat în română | Mare |

Ideile 9, 10 și 13 cer cel mai puțin cod raportat la efectul scenic. Ideile 6, 10 și 19 ating viața privată și trebuie legate de un ecran de acord la intrarea în spectacol.

## Ordinea recomandată de implementare

Întâi dovada că aplicația merge, apoi accesul publicului, apoi ideile scenice ieftine. O repetiție cu 10–20 de telefoane reale valorează mai mult decât oricare dintre cele 20 de idei și nu poate fi înlocuită de cod.

1. **Sala‑fantomă (1)**, apoi o repetiție reală pe un hotspot și pe un router, cu latența, pierderile și bateria notate.
2. **Pachetul mic de telefonie: Vecinul de cuplaj (9), Clicul din receptor (10), Starea liniei (7), Greșeală de număr (12).** Puțin cod, efect scenic imediat, ușor de testat în sala‑fantomă.
3. **Hub‑umbră (2).** Înlătură riscul care poate opri un spectacol.
4. **Spectator fără instalare (3)**, întâi doar cue-uri, text și sondaje.
5. **Partitura (4)** cu modul simplu, arătată unui regizor tehnic real.
6. **Epoca 1935 cu centrala cu fișe (5), Servicii speciale (8), Apel peste timp (13).** Duc mai departe ceea ce face CUPLAJ unic.
7. **Factura telefonică (18), Mesaj în sticlă (19), Sala care respiră (17), Atingerea receptoarelor (16).**
8. **Fire încrucișate (6), Telefonul cu fise (11), Orchestra de sonerii (15), Priza de telefon (14), Convorbirea citită (20).** Cer probe pe aparate înainte de a fi promise.

Înaintea pasului 2 trebuie adăugat un ecran de acord care spune publicului că regia poate asculta și înregistra.

## Starea ideilor (la versiunea 1.14.0)

| Nr. | Idee | Stare |
| --- | --- | --- |
| 7 | Starea liniei | Făcut în 1.11.0: circuite ocupate, zgomot pe linie, tăierea convorbirii |
| 9 | Vecinul de cuplaj | Făcut în 1.11.0: bătaie în furcă, cedarea liniei, reputație, reguli `knock` și `listen` |
| 10 | Clicul din receptor | Făcut în 1.11.0: urmă de ascultare reglabilă 0–3 |
| 12 | Greșeală de număr | Făcut în 1.11.0: aleator, aceeași zonă, zone diferite, două telefoane alese |
| 18 | Factura telefonică | Făcut în 1.11.0 |
| 19 | Mesaj în sticlă | Făcut în 1.11.0 ca text; varianta vocală rămâne de făcut |
| 6 | Fire încrucișate | Făcut în 1.12.0; încrucișarea a două telefoane alese doar din regia Android |
| 8 | Servicii speciale | Făcut în 1.12.0 ca text rostit de vocea sistemului; fără meniuri din taste |
| 11 | Telefonul public cu fise | Făcut în 1.12.0 |
| 17 | Sala care respiră | Făcut în 1.12.0 pentru lumina ecranelor; fără ieșire DMX |
| 15 | Orchestra de sonerii | Făcut în 1.13.0: melodie împărțită pe telefoane, cu sincronizare prin rețea, nu prin ceas comun |
| 13 | Apel peste timp | Făcut parțial în 1.13.0: zgomot și mesajul „peste N ani”; fără întârziere și filtru de voce |
| 5 | Centrala cu fișe | Făcut în 1.14.0: operator care leagă sau refuză; fără epoca 1935 separată și fără panou grafic cu fișe |
| 14 | Priza de telefon | Făcut în 1.14.0 prin link `cuplaj://socket/id` (etichetă NFC sau QR), cu confirmare; fără citire NFC proprie |
| 1 | Sala-fantomă | Făcut în 1.14.0 pe regia Android: 10, 25 sau 50 de telefoane simulate |
| 20 | Convorbirea citită | Făcut doar pentru mesaje citite cu voce; transcrierea convorbirilor în direct nu e făcută |
| 2, 3, 4, 16 | Celelalte | Nefăcute |

Toate cele de mai sus sunt verificate doar prin teste automate, nu pe telefoane reale.

## Surse

Datele despre celelalte produse provin din aceste pagini publice, citite la 11 decembrie 2026, și din `docs/COMPARISON.md` și `docs/REVIEW.md` din depozitul CUPLAJ.

- [QLab, Wikipedia](https://en.wikipedia.org/wiki/QLab)
- [QLab Remote, App Store](https://apps.apple.com/us/app/qlab-remote/id642520727)
- [Augmented Theatre, App Store](https://apps.apple.com/app/id1135946050)
- [LAIT, Universitatea din Illinois](https://news.illinois.edu/dance-professor-uses-cellphone-app-to-bring-audience-into-theatrical-performances/)
- [Theatre Engine, articol din 2014](https://www.emerald.com/insight/content/doi/10.1108/IJPCC-01-2014-0013/full/html)
- [Concert FX, App Store](https://apps.apple.com/lb/app/concert-fx/id6466376631)
- [Zouk Sync, App Store](https://apps.apple.com/us/app/zouk-sync/id6761167668)
- [LightUp Crowd, App Store](https://apps.apple.com/app/id6745174049)
- [Unity Intercom, Similarweb după Google Play](https://www.similarweb.com/app/google/com.audivero.unity)
- [After the Tone, blogul Twilio](https://www.twilio.com/en-us/blog/archive/2013/twilio-sms-in-the-theatre-after-the-tone-html)
- [Root Experience, Twilio](https://customers.twilio.com/en-us/root-experience)
- [Livecube în spectacolul Blank!, Daily Dot](https://dailydot.com/?p=78201)
