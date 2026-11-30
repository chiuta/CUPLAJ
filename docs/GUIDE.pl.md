# CUPLAJ — Instrukcja obsługi

[English](GUIDE.md) · [Română](GUIDE.ro.md) · [Français](GUIDE.fr.md) · [Italiano](GUIDE.it.md) · [Español](GUIDE.es.md) · [Português](GUIDE.pt.md) · [Deutsch](GUIDE.de.md) · [Magyar](GUIDE.hu.md) · [Українська](GUIDE.uk.md) · [Romani čhib](GUIDE.rmy.md) · [Türkçe](GUIDE.tr.md) · [Qırımtatarca](GUIDE.crh.md) · [Русский](GUIDE.ru.md) · [Српски](GUIDE.sr.md) · [Slovenčina](GUIDE.sk.md) · [Български](GUIDE.bg.md) · [Hrvatski](GUIDE.hr.md) · [Ελληνικά](GUIDE.el.md) · [ייִדיש](GUIDE.yi.md) · [Čeština](GUIDE.cs.md) · **Polski** · [Հայերեն](GUIDE.hy.md) · [Русиньскый язык](GUIDE.rue.md) · [Shqip](GUIDE.sq.md) · [Македонски](GUIDE.mk.md) · [Esperanto](GUIDE.eo.md) · [Latina](GUIDE.la.md)

_Wersja: 1.10.0 · Ostatnia aktualizacja: 2026-11-26_

## 1. Przed spektaklem

- Użyj jednej sieci Wi‑Fi dla wszystkich telefonów albo hotspotu telefonu sterującego. Wyłącz *izolację klientów* na routerach.
- Zainstaluj APK, przyznaj uprawnienia do mikrofonu i powiadomień, a w menu **Aa** aplikacji wybierz *Utrzymuj aplikację aktywną*, aby system nie usypiał jej.
- Naładuj wszystkie telefony; sterownia pokazuje poziomy baterii i ostrzega poniżej 20 %.

## 2. Role i numery

- **Sterownia** — centrum; widzi wszystko, wysyła cue, łączy telefony w pary. Numer 100.
- **Aktor** — potrzebuje PIN‑u; może nadawać do ekipy i dzwonić do każdego. Numery od 201 wzwyż.
- **Widz** — odbiera połączenia, wiadomości i cue; może mówić tylko do ekipy. Numery sześciocyfrowe.
- Sterownia może zmienić dowolny numer i przypisywać grupy (na przykład *balkon*, *piwnica*).

## 3. Korzystanie z telefonu

- **1985** — podnieś słuchawkę (przycisk), poczekaj na sygnał, zakręć tarczą; numer wybiera się sam po krótkiej przerwie.
- **1995** — podnieś, a potem użyj klawiatury; notes zawiera numery dodane przez sterownię.
- **2003** — wpisz numer i naciśnij *Zadzwoń*; wiadomości są ograniczone do 160 znaków.
- Dzwoniący telefon można odebrać z powiadomienia, nawet na ekranie blokady.

## 4. Linia wspólna w praktyce

- Zaznacz dwa urządzenia w karcie Sterownia i naciśnij *Połącz 2*, albo naciśnij *Pary automatyczne*, aby połączyć w pary wszystkie wolne telefony.
- Użyj *Podsłuchu* na sterowni, aby monitorować linię, nie będąc słyszanym.
- Opcje pozwalają wyłączyć podsłuch sąsiada, kliknięcie lub wiadomości między telefonami.

## 5. Cue

- Wybierz cel (wszyscy, widzowie, aktorzy, wybrane urządzenia, grupa, jeden numer), rodzaj i tekst, a następnie *Wyślij cue*.
- Przykłady: `Mother;204455` dodaje kontakt; `1;It is nearly midnight` zaciemnia ekran z ledwie widocznym tekstem; `Dr. Voss;204455;Come to the cellar` wykonuje widmowe połączenie, które mówi po odebraniu.

## 6. Scenariusz

- Zbuduj spektakl jako kroki z celem, rodzajem, tekstem i opóźnieniem. **GO** wysyła następny krok; **PLAY** uruchamia resztę automatycznie od wybranego kroku.
- Wyeksportuj scenariusz jako JSON i zaimportuj go na innym telefonie sterującym.

## 7. Rozwiązywanie problemów

- *Nie znaleziono centrów* — sprawdź, czy to ta sama sieć, wyłącz izolację klientów albo wpisz adres centrum.
- *Zły PIN / kod pokoju* — sterownia pokazuje oba na ekranie startowym.
- *Port zajęty* — zamknij każdą inną aplikację używającą portu 8470.
- *Ciche połączenia* — sprawdź uprawnienie do mikrofonu i przełącznik głośnika w karcie Głos.

## 8. Internet, VoIP i sieć komórkowa (1.1)

- **Klucz sieci** — na ekranie startowym włącz *Szyfrowane łącze*; sterownia pokazuje klucz (xxxx‑xxxx‑xxxx‑xxxx). Wpisz go w polu *Klucz sieci* na każdym innym telefonie. Bez właściwego klucza centrum odrzuca połączenie. Używaj go zawsze, gdy ruch wychodzi poza Twoją sieć lokalną.
- **Z internetu** — przekieruj na routerze TCP 8470 i UDP 8472 do telefonu sterującego i podaj adres publiczny (`host` lub `host:port`) w polu *Adres centrum*. Przy danych komórkowych nic więcej nie jest potrzebne.
- **P2P** — w karcie Sterownia opcja *Połączenia bezpośrednie* przełącza kolejno: wyłączone / tylko sieć lokalna / wszędzie. *Wszędzie* pozwala dwóm telefonom poznać nawzajem swoje publiczne IP; sterownia nie może monitorować, wyciszać ani wejść w połączenie, gdy jest bezpośrednie (automatycznie wraca do przekaźnika, gdy tego potrzebuje).
- **Linia SIP** — Ustawienia → *Linia VoIP / SIP…*: serwer, użytkownik, hasło, opcjonalna domena oraz numer wewnętrzny dla połączeń przychodzących (domyślnie 100). Aby zastosować, uruchom centrum ponownie. Personel wybiera `0` + numer zewnętrzny; widzowie nie mogą wykonywać połączeń zewnętrznych. Każde połączenie jest ograniczone do 15 minut. SIP i RTP nie są szyfrowane.
- **SMS** — Ustawienia → *Bramka SMS* (wymaga karty SIM i uprawnień SMS). Personel wybiera *SMS na prawdziwy numer telefonu* w karcie Wiadomości; przychodzące SMS‑y pojawiają się u personelu jako wiadomości od *SMS*. Limit: 20 na minutę. Obowiązują opłaty operatora.
- **Prawdziwe połączenie** — cue *prawdziwe połączenie telefoniczne* otwiera dialer telefonu z numerem. Android nie pozwala aplikacji kierować połączenia komórkowego do linii wspólnej, więc dźwięku połączenia GSM nie można połączyć; użyj do tego linii SIP.

## 9. Łączenie bez routera (1.2)

- **To samo centrum, dowolne łącze** — połączenia, linia wspólna, cue, szyfrowanie i PIN działają identycznie przez każde łącze; zmienia się tylko sposób, w jaki telefon dociera do centrum.
- **Hotspot, tethering USB, Ethernet** — każde łącze dające telefonom sieć IP działa bez konfiguracji; użyj adresu albo pozwól centrum się odnaleźć.
- **Bluetooth** — na telefonie sterującym uruchom centrum z *Łącze Bluetooth: WŁ.* i naciśnij *Uwidocznij przez Bluetooth*. Na pozostałych telefonach naciśnij *Znajdź przez Bluetooth* i wybierz telefon sterujący (🔵). Zasięg jest krótki, a do jednego centrum mieści się około 7 telefonów; głos jest kompresowany automatycznie. Parowanie nie jest wymagane; dostęp nadal chronią PIN, kod pokoju i klucz sieci.
- **Wi‑Fi Direct** — na telefonie sterującym uruchom centrum z *Grupa Wi‑Fi Direct: WŁ.* Na pozostałych telefonach naciśnij *Znajdź Wi‑Fi Direct* i wybierz telefon sterujący (📡); telefon sterujący może poprosić o akceptację każdego telefonu. Po dołączeniu centrum pojawia się na liście. Telefony zwykle nie mogą pozostać w swojej zwykłej sieci Wi‑Fi, gdy są w grupie Wi‑Fi Direct, a niektóre modele nie obsługują tego, aby telefon sterujący był jednocześnie w obu.
- **mDNS** — centrum ogłasza się też przez mDNS/DNS‑SD (🌐), co pozwala je znaleźć w sieciach blokujących zwykłą transmisję rozgłoszeniową.
- **Nieuwzględnione** — Wi‑Fi Aware (obsługuje je niewiele telefonów) i Nearby Connections Google (wymaga Usług Google Play, których ta aplikacja trade‑free unika). Bluetooth Low Energy jest zbyt wolny dla głosu.

## 10. Plug and play (1.3)

- **Telefon sterujący** — wybierz *Sterownia*, a potem *Uruchom centrum*. Przy włączonym *Plug & play* (domyślnie) CUPLAJ otwiera Wi‑Fi / hotspot, mDNS, Bluetooth i Wi‑Fi Aware oraz tworzy grupę Wi‑Fi Direct, gdy nie ma sieci Wi‑Fi. Zaakceptuj pojedynczy monit o uprawnienia. Ustawienia pokazują aktywne łącza.
- **Pozostałe telefony, najłatwiej** — na telefonie sterującym Ustawienia → *Udostępnij zaproszenie dla widzów* (lub *aktorów*); wyślij link dowolną aplikacją. Każdy, kto go dotknie, mając zainstalowane CUPLAJ, zostanie skonfigurowany (adres, klucz, PIN, pokój) i połączony.
- **Pozostałe telefony, bez linku** — wybierz rolę i dotknij *Znajdź i dołącz automatycznie*. CUPLAJ przeszukuje wszystkie łącza naraz (Wi‑Fi, mDNS, Bluetooth, Wi‑Fi Direct, Wi‑Fi Aware) i łączy się z najlepszym znalezionym centrum: najpierw sieć lokalna, na końcu Bluetooth.
- **Wi‑Fi Aware** — telefony, które to obsługują, znajdują się nawzajem bez routera i konfiguracji. Wiele telefonów tego nie obsługuje; nic się nie psuje, jeśli Twój nie obsługuje.
- **Bezpieczeństwo** — zaproszenie może utworzyć tylko widza lub aktora, nigdy telefonu sterującego. Linki zawierają klucz i PIN, więc wysyłaj je tylko osobom, które zapraszasz.

## 11. Utwardzenie + AIR (1.4)

- **Bezpieczniejsze centrum** — 6‑cyfrowy losowy PIN, świeży klucz dla każdego połączenia, limity połączeń nieuwierzytelnionych i rozmiaru wiadomości, blokada po powtarzających się błędnych PIN‑ach oraz potwierdzenie przed zastosowaniem jakiegokolwiek linku zaproszenia.
- **LUMEN (światło)** — telefon sterujący miga latarką; inny telefon obserwuje to tylną kamerą. Przyciemnij salę, 1–3 m, skieruj latarkę na kamerę. Wolne (kilka sekund), ale działa przez każdą ścianę zakłóceń.
- **SONUS (dźwięk)** — głośnik odtwarza kod tonowy, bliski ultradźwiękom (niesłyszalny dla większości dorosłych) lub słyszalny; drugi telefon słucha mikrofonem. Przenosi cue i zaproszenie do centrum (adres i PIN).
- **TACTUS (wibracja)** — silnik wibracji wysyła krótkie i długie impulsy; inny telefon leżący na tej samej powierzchni odczuwa je akcelerometrem. Działa w ciszy i ciemności, przenosi krótkie cue.
- **Użycie** — Ustawienia → *Łącza powietrzne*: włącz potrzebne nasłuchy (kamera / mikrofon / akcelerometr; telefon poprosi o uprawnienie), potem na telefonie sterującym naciśnij przycisk wysyłania. Pakiety niosą krótki znacznik uwierzytelnienia z klucza sieci i nie mogą być odtworzone ponownie.

## 12. Sterowanie spektaklem (1.5)

- **Wspólny moment** — zacznij tekst cue od `@3.5;`, aby wyzwolić go za 3,5 s na wszystkich telefonach jednocześnie. Telefony synchronizują zegar z centrum przy połączeniu i co minutę; cue spóźnione o ponad 10 s jest odrzucane zamiast wyzwolenia w nieaktualnym momencie.
- **PANIC** — rodzaj cue *PANIC: zatrzymaj wszystko* wycisza dzwonienie, wibrację, mowę, efekty dźwiękowe, czarne i kolorowe ekrany, fałszywe połączenia i oczekujące cue czasowe. Działa także przez AIR.
- **Kolor** — `#RRGGBB;seconds;pulses per second` wypełnia ekran. Impulsy są ograniczone do 2 na sekundę ze względu na widzów światłoczułych; długie naciśnięcie ekranu go zamyka.
- **Ankieta** — `question;option 1;option 2;…` pyta widzów i aktorów; każdy telefon ma jeden głos (zmienialny). *Zakończ ankietę* pokazuje wynik na telefonie sterującym. Ankiety mogą być krokami scenariusza.
- **Dostarczenie** — po każdym cue telefon sterujący pokazuje *wysłano do N z M telefonów online*. **Sprzętowy PTT** — Ustawienia → *Sprzętowy klawisz PTT* zamienia przycisk zestawu słuchawkowego i głośność+ w push‑to‑talk, gdy aplikacja jest na wierzchu.

## 13. Media, OSC, priorytet (1.6)

- **Priorytet PA** — gdy telefon sterujący (lub aktor) mówi do wszystkich, każdy inny dźwięk na telefonach spada do 30 % i płynnie wraca. Ustawienia → *Priorytet PA* wyłącza to.
- **Cue medialne** — na telefonie sterującym karta Cue → *Wyślij plik…* wybiera obraz, wideo lub plik audio (do 8 MB) i wysyła go kawałkami na wybrane telefony; każdy telefon sprawdza rozmiar i sumę kontrolną i ignoruje uszkodzony plik. Następnie użyj rodzajów cue *Obraz na ekranie*, *Wideo na ekranie* lub *Klip audio* (zostaw tekst pusty, aby użyć ostatniego pliku, albo `code;seconds`). Długie naciśnięcie zamyka obraz lub wideo. Telefony, które dołączą później, nie mają pliku: wyślij go ponownie.
- **OSC wyjście** — Ustawienia → *OSC*: każde cue jest też wysyłane jako `/cuplaj/cue <to> <kind> <text>` przez UDP do pulpitu świetlnego lub dźwiękowego, QLab lub Companion.
- **OSC wejście** — pulpit może wysyłać do telefonu sterującego `/cuplaj/<hub PIN>/go`, `/panic`, `/stop` lub `/cue <to> <kind> <text>` (domyślny port 8473). PIN w adresie jest jedyną ochroną: utrzymuj sieć spektaklu jako prywatną. Przyjmowanych jest co najwyżej 20 wiadomości na sekundę.
- **Nieuwzględnione** — iOS (tylko Android), kanał programu oraz więcej niż istniejące kanały grupowe.

## 14. Inteligentny spektakl (1.7)

- **Strefy** — umieść telefon w pomieszczeniu (lub trzymaj go w kieszeni postaci), Ustawienia → *Łącza powietrzne* → *Latarnia strefy* i dotykaj, aż pokaże numer strefy 1–9: co 7 s odtwarza kod bliski ultradźwiękom, niesłyszalny dla większości. Telefony widzów z włączonym *Nasłuch: SONUS* zgłaszają, którą strefę słyszą; telefon sterujący pokazuje 📍 obok ich nazwy. Cisza przez 30 s oznacza, że wyszli.
- **Reguły** — telefon sterujący, Ustawienia → *Reguły*, jedna na wiersz: `zone 3 once > self | text | Welcome, {name}`, `pollwin 1 > all | color | #00ff00;3`, `meter noise 70 > all | blackout | 1;`, `pollwin 2 > all | goto | Ending B`. *self* to osoba, która wyzwoliła regułę; `goto` przeskakuje w scenariuszu do kroku według nazwy lub numeru, więc ankieta może wybrać fabułę.
- **Miernik tłumu** — w karcie cue: *Zmierz hałas* lub *ruch* przez 5 s na wybranych telefonach. Każdy telefon wysyła tylko liczbę 0–100, nigdy dźwięk. Widzisz średnią, szczyt i ile telefonów odpowiedziało, a reguły mogą na to reagować.
- **Efekty głosu** — zaznacz telefony na liście sterowni, *Efekt głosu…*: robot, stare radio, echo, niski, wysoki, lo‑fi. Efekt jest stosowany na tym telefonie przed wysłaniem, więc każdy, kto go słyszy, dostaje ten sam głos.
- **Napisy i języki** — rodzaj cue *Napis* pokazuje duże napisy; każde cue tekstowe może zawierać `en=Hello|ro=Salut|fr=Bonjour`, a każdy telefon używa swojego języka (potem angielskiego, potem pierwszego). `{name}` i `{number}` zamieniają się na własną nazwę i numer telefonu odbierającego.

## 15. Narzędzia sceniczne (1.8)

- **Światła i muzyka** — rodzaje cue *dmx* (`0;1=255,2-4=128;2000` = uniwersum 0, kanał 1 na maksimum, kanały 2–4 na połowę, 2 s przenikania) i *midi* (`note 60 127`, `cc 7 100`, `pc 5`, `mmc play`) działają na telefonie sterującym: Ustawienia → *Wyjście Art‑Net / DMX* wysyła Art‑Net (UDP 6454) do węzła lub pulpitu w tej samej sieci Wi‑Fi; MIDI trafia do pierwszego znalezionego urządzenia MIDI USB/Bluetooth.
- **Fala** — zacznij tekst cue od `~150;` (po ewentualnym `@3;`), a centrum wyśle go do telefonów jeden po drugim w kolejności numerów, co 150 ms: fala przetaczająca się przez salę.
- **Głuchy telefon** — *Narzędzia spektaklu → Głuchy telefon*: wpisz wiadomość i numery telefonów po kolei; każda osoba widzi to, co przekazała poprzednia, może to zmienić i przekazuje dalej. Telefon sterujący otrzymuje oryginał i każde zniekształcenie.
- **Podzielony sekret** — fraza jest dzielona słowo po słowie między telefony; kto pierwszy wypowie całą frazę (Ustawienia → *Powiedz frazę sekretu*), ten ją rozwiązuje; telefon sterujący dowiaduje się kto, a wyzwalacz reguły `solved` może uruchomić cue (np. otwarcie drzwi).
- **Taśma ducha** — nagraj do 60 s z mikrofonu jednego telefonu na centrum i odtwórz później dowolnej grupie, jako głos znikąd (zarezerwowane źródło 253).
- **Światła widowni** — rodzaj cue *house*: zatrzymuje wszystko (jak PANIC), wibruje, pokazuje biały ekran i spokojny komunikat. **Morse** — rodzaj cue *morse* wibruje tekstem alfabetem Morse'a.
- **Raport** — *Narzędzia spektaklu → Raport*: plik Markdown z sumami, połączeniami/wiadomościami/wejściami do stref/baterią na telefon oraz pełną osią czasu, udostępniany dowolną aplikacją.
- **Limity i bezpieczeństwo (1.8)** — fala nigdy nie trwa dłużej niż 20 s (krok kurczy się dla dużych sal; co najwyżej 4 fale naraz); telefon w głuchym telefonie, który nie odpowie w ciągu 90 s, jest pomijany; podzielony sekret wymaga frazy z co najmniej 2 słów i 4 łacińskich liter lub cyfr (sprawdzanie zgadywania ignoruje wielkość liter, akcenty i interpunkcję); jedno odtwarzanie taśmy ducha naraz; Morse jest ucinany po 45 s; Art‑Net nie wysyła niczego do pierwszego cue *dmx* (więc włączenie nie może zgasić świateł) i obsługuje do 8 uniwersów; *dmx* i *midi* działają tylko na telefonie sterującym (tam cue i scenariusze), nie jako akcje reguł.

## 16. Opis cue (wszystkie rodzaje)

- **Prefiksy** — `@3.5;` wyzwala cue po 3,5 s na wszystkich telefonach jednocześnie; `~150;` (po `@…;`) wysyła je do telefonów jeden po drugim, co 150 ms; `en=Hello|ro=Salut` wybiera język każdego telefonu; `{name}` i `{number}` są zastępowane na każdym telefonie.
- **`text`** — Tekst na ekranie: Tekst wyświetlany na pełnym ekranie
- **`vibrate`** — Wibracja: Czas trwania w ms (np. 800)
- **`ring`** — Dzwonienie: (tekst niepotrzebny)
- **`flash`** — Błysk: Czas trwania w ms (np. 1500)
- **`speaker`** — Głośnik: 1 = wł., 0 = wył.
- **`contact`** — Dodaj kontakt: Imię;numer (np. Mother;204455)
- **`era`** — Zmień epokę: 1985, 1995, 2003, 2025, 2045 lub 2080 (albo lista: 1985,2080;4000)
- **`say`** — Głos mówiony: Tekst do wypowiedzenia
- **`sound`** — Efekt dźwiękowy: bell, siren, knock, static
- **`blackout`** — Czarny ekran: 1;tekst lub 0
- **`fakecall`** — Połączenie widmo: Imię;numer;wypowiadane słowa
- **`realcall`** — Prawdziwe połączenie telefoniczne (otwiera dialer): Numer do wybrania, np. +40721000111
- **`panic`** — PANIC: zatrzymaj wszystko: (bez tekstu)
- **`color`** — Kolor pełnoekranowy: #RRGGBB;sekundy;impulsy na sekundę (maks. 2)
- **`poll`** — Ankieta (głosowanie widowni): pytanie;opcja 1;opcja 2;… (2–6 opcji)
- **`pollend`** — Zakończ ankietę i pokaż wynik: (bez tekstu)
- **`image`** — Obraz na ekranie: kod pliku;sekundy (najpierw wyślij plik; puste = ostatni plik)
- **`video`** — Wideo na ekranie: kod pliku;sekundy (najpierw wyślij plik; puste = ostatni plik)
- **`clip`** — Klip audio: kod pliku;sekundy (najpierw wyślij plik; puste = ostatni plik)
- **`caption`** — Napis (podtytuł na ekranie): tekst albo en=Hello|ro=Salut|fr=Bonjour (każdy telefon pokazuje swój język; {name} = nazwa telefonu)
- **`dmx`** — Światła: Art‑Net/DMX (telefon Regie): uniwersum;kanał=wartość,zakres=wartość;przenikanie ms — np. 0;1=255,2-4=128;2000
- **`midi`** — Wyjście MIDI (telefon Regie): note 60 127 [ch] · off 60 [ch] · cc 7 100 [ch] · pc 5 [ch] · mmc play|stop|record
- **`morse`** — Alfabet Morse'a wibracją: tekst do wystukania (litery i cyfry; ~ 60 znaków)
- **`house`** — Światła widowni (bezpieczeństwo: stop + biały ekran): (opcjonalny) komunikat pokazywany na białym ekranie
- **Wyzwalacze i akcje reguł** — Jedna reguła na wiersz: ‹kiedy› > ‹kto› | ‹rodzaj cue› | ‹tekst›. Kiedy: `zone 3 [once]`, `pollwin 0` (wygrywająca opcja, od 0), `meter noise|motion 70` (średnia ≥ 70). Kto: all, staff, spectators, actors, self (ten, kto wyzwolił), num:/id:/grp:. Rodzaj cue `goto` przeskakuje do kroku scenariusza według nazwy lub numeru. Tekst może używać {name}. Także `solved` (podzielony sekret został odgadnięty).

## 17. Ekrany i przyciski (dokładnie jak w aplikacji)

- **Głos** — `ANNOUNCEMENT to all the phones` · `TALK TO THE CREW ONLY`
- **Sterownia** — `Number` · `Group` · `Couple 2` · `Uncouple` · `Auto pairs` · `Listen in` · `Mute` · `Forget` · `Log` · `Call` · `Era …` · `Neighbour listening: …` · `Click on lift: …` · `Messages between phones: …` · `Direct calls (P2P): …` · `Send cue` · `Measure noise (5 s)` · `Measure movement (5 s)` · `Voice effect for selected phones…` · `Send a file (image, video, audio) to the selected phones…` · `Show tools: chain, secret, tape, report`
- **Scenariusz** — `Add step` · `GO ▶` · `⏮ Start` · `Delete` · `Export` · `Import`
- **Ustawienia (menu Aa)** — `TEXT SIZE` · `Keep the app alive (battery optimisation)` · `🔍 Find and join automatically` · `Find via Bluetooth` · `Find Wi‑Fi Direct` · `Make visible by Bluetooth (5 min)` · `Share invitation for spectators` · `Share invitation for actors` · `VoIP / SIP line…` · `Air links: light, sound, vibration` · `Zone beacon (this phone, speaker): …` · `OSC: lighting / sound desks, QLab…` · `Art‑Net / DMX output (lights)` · `Rules: zone, poll, crowd → cue` · `PA priority: other sounds duck while the control phone speaks` · `Hardware PTT key: on (headset button, volume up)` · `Say the secret phrase` · `Reset the hub's memory (numbers, couplings)` · `About CUPLAJ` · `Exit`
- Opcje Ustawień i Sterowni pokazują też swój stan (wł./wył.).

## 18. iPhone i iPad (iOS)

- Aplikacja iOS jest pełnym klientem i może też prowadzić spektakl (Sterownia). Używa tego samego protokołu, więc telefony z Androidem i iOS mogą być swobodnie mieszane.
- Budowanie: otwórz `ios/` (XcodeGen: `cd ios && xcodegen generate`), ustaw swój zespół podpisujący w Xcode i uruchom. Na razie nie ma wersji w App Store ani TestFlight.
- Uwzględnione: połączenia i linia wspólna, cue, scenariusz, ankiety, reguły, miernik, media, nagłośnienie, Art‑Net, MIDI, OSC, bezpośrednie audio P2P, bramka SIP, CUPLAJ‑AIR (światło, dźwięk, wibracja) i dźwięk w tle.
- Niemożliwe na iOS (brak publicznego API): Bluetooth RFCOMM, Wi‑Fi Direct, ciche SMS‑y i bramka połączeń telefonicznych. Użyj hotspotu iPhone'a lub wspólnej sieci Wi‑Fi; cue *prawdziwe połączenie* otwiera dialer.
- Trzymaj aplikację otwartą z włączonym ekranem, a telefon sterujący podłączony do zasilania. Dotąd uruchamiano tylko kompilacje na symulatorze i testy automatyczne — **jeszcze nie próbowano na prawdziwych iPhone'ach**.

---

[← README](../README.md)
