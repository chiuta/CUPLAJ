# CUPLAJ

[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · **Polski** · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **Telefonia ze wspólną linią dla teatru immersyjnego**

_Wersja: 1.10.0 · Ostatnia aktualizacja: 2026-11-26_

CUPLAJ zamienia flotę zwykłych telefonów z Androidem w prywatną centralę telefoniczną dla teatru immersyjnego. Organizatorzy i aktorzy rozmawiają z widzami (i między sobą) przez lokalne Wi‑Fi miejsca — bez chmury, bez kont, bez reklam. Jego znakiem rozpoznawczym jest *cuplaj*: wspólna **linia** (party line) telefonów stacjonarnych od lat 80. do około 2006 roku, na której dwóch abonentów dzieliło jedną linię, dzwoniło z różnym rytmem i mogło się wzajemnie podsłuchiwać.

**[Pobierz APK](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [Pobierz na iPhone/iPad (.ipa)](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [Wszystkie wydania](https://github.com/chiuta/CUPLAJ/releases)**

## Funkcje

- **Sześć epok telefonu** — tarcza obrotowa z 1985, klawiatura z 1995, komórka z 2003 (SMS 160), smartfon z 2025, urządzenia noszone z 2045 (szeptane rozmowy, potrząśnięcie, by odebrać), wspólny umysł z 2080 (bez klawiatury). Sterowanie przełącza epokę na żywo albo wysyła *podróż w czasie*, która przechodzi przez wszystkie.
- **Wspólna linia (cuplaj)** — dwa telefony dzielą jedną linię; połączenie do jednego dzwoni na obu z rytmem wywoływanego abonenta; sąsiad, który podniesie pierwszy, przejmuje rozmowę; podniesienie słuchawki podczas rozmowy sąsiada pozwala podsłuchiwać, a nawet wejść w rozmowę.
- **Bez infrastruktury** — jeden telefon (sterowanie) jest koncentratorem. Pozostałe łączą się przez Wi‑Fi lub hotspot koncentratora; koncentratory są wykrywane automatycznie; opcjonalny kod pokoju i PIN.
- **Głos** — prawdziwe połączenia (8 kHz), komunikaty do publiczności z naciśnij‑i‑mów ze sterowania, kanał zakulisowy dla ekipy.
- **Sygnały (cues)** — tekst na cały ekran, wibracja, dzwonek, błysk, głośnik, zmiana epoki, nowy kontakt, mówiony głos (lokalna synteza mowy), efekty dźwiękowe, czarny ekran, połączenie‑widmo.
- **Scenariusz** — lista sygnałów z GO i PLAY (z czasem), zmiana kolejności, import/eksport jako JSON.
- **Narzędzia sterowania** — numery, grupy, łączenie/rozłączanie, automatyczne pary, ciche monitorowanie, wyciszanie, zapominanie, poziomy baterii, dziennik zdarzeń, stan przetrwający restarty, ograniczanie szybkości.
- **8 języków i dostępność** — angielski, rumuński, francuski, włoski, hiszpański, portugalski, niemiecki, węgierski; regulowany rozmiar tekstu; odbieranie z ekranu blokady; działa dalej w tle.
- **Internet i dane mobilne (1.1)** — łączenie przez `host` lub `host:port`; opcjonalny klucz sieciowy AES‑128‑GCM; automatyczna kompresja G.711 poza siecią lokalną; keepalive.
- **Bezpośrednie połączenia P2P (1.1)** — dźwięk idzie z telefonu do telefonu przez UDP z hole punching, a w razie niepowodzenia wraca do przekazywania przez koncentrator; sterowanie może wyłączyć P2P, ograniczyć je do sieci lokalnej (domyślnie) lub zezwolić wszędzie.
- **Brama VoIP / SIP (1.1)** — telefon sterujący rejestruje się u dostawcy SIP lub w centrali PBX; ekipa wybiera `0`+numer, by zadzwonić na zewnątrz, a przychodzące połączenia SIP dzwonią na numer wewnętrzny.
- **Sieć komórkowa (1.1)** — brama SMS przez kartę SIM telefonu sterującego (wysyłanie i odbiór), sygnał *prawdziwego połączenia*, który otwiera dialer, oraz wskaźnik Wi‑Fi / sieć komórkowa.
- **Więcej sposobów połączenia (1.2)** — Bluetooth (bez routera, około 7 telefonów), Wi‑Fi Direct (telefon sterujący tworzy własną sieć Wi‑Fi) i wykrywanie mDNS, oprócz Wi‑Fi, hotspotu, tetheringu USB, Ethernetu i danych mobilnych.
- **Plug and play (1.3)** — telefon sterujący sam otwiera każde pasujące łącze; pozostałe telefony stukają *Znajdź i dołącz automatycznie* albo stukają link zaproszenia. Dodaje Wi‑Fi Aware.
- **Wzmocnienie i odcięcie od sieci (1.4)** — audyt pod kątem wrogiej publiczności z poprawkami oraz CUPLAJ‑AIR: trzy oryginalne protokoły przenoszące sygnały i zaproszenia bez żadnej sieci (latarka → kamera, głośnik → mikrofon, wibracja → akcelerometr).
- **Sterowanie spektaklem (1.5)** — sygnały uruchamiane w jednej wspólnej chwili, sygnał PANIC, kolorowe sygnały na cały ekran, ankiety publiczności, potwierdzenie dostarczenia i sprzętowy klawisz PTT. Porównanie z Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio i Livecube w `docs/COMPARISON.md`.
- **Wszystko z porównania, co pasuje do aplikacji tylko na Androida i offline (1.6)** — priorytet komunikatów (ducking), wejście i wyjście OSC dla pulpitów świetlnych i dźwiękowych oraz sygnały z obrazem, wideo i klipem audio wysyłane przez koncentrator.
- **Inteligentny spektakl (1.7)** — strefy podążające za publicznością według dźwięku, reguły („gdy ktoś wejdzie do strefy 3, wyślij mu…”), miernik tłumu, efekty głosu, napisy, wielojęzyczny i spersonalizowany tekst, rozgałęzianie fabuły.
- **Narzędzia sceniczne (1.8)** — światła Art‑Net/DMX, MIDI, fale sygnałów, gra w szepty, podzielony sekret, taśma‑duch, sygnał bezpieczeństwa zapalający światła na widowni, alfabet Morse’a wibracją, raport po spektaklu.
- **iPhone i iPad** — pełny klient i host (Control) w Swiftcie, ten sam protokół co Android, więc oba rodzaje można swobodnie mieszać w jednym spektaklu; budowanie ze źródeł w Xcode (`ios/`).

## Szybki start

1. Pobierz APK z karty *Actions* (artefakt `CUPLAJ-apk`) lub ze strony *Releases* i zainstaluj go na każdym telefonie.
2. Na telefonie sterującym uruchom hotspot (albo połącz wszystkie telefony z tą samą siecią Wi‑Fi).
3. Na telefonie sterującym wybierz **Control** → *Start the hub*. Zapisz PIN dla aktorów i, opcjonalnie, kod pokoju.
4. Na pozostałych telefonach wybierz **Spectator** lub **Actor**, wybierz koncentrator z listy (albo wpisz jego adres) i połącz się.
5. Każdy telefon dostaje numer (sterowanie 100, aktorzy 201…, widzowie 6 cyfr). Podnieś słuchawkę i zadzwoń.

> Android może ostrzegać przed aplikacjami zainstalowanymi spoza Google Play (Play Protect): stuknij More details, potem Install anyway. Aktualizacje działają tylko między wersjami podpisanymi tym samym kluczem.

### Szybki start na iPhonie i iPadzie

1. Pobierz `CUPLAJ-<version>-ios-unsigned.ipa` ze strony *Releases*. Nie jest podpisany, więc iOS nie otworzy go bezpośrednio.
2. Zainstaluj go przez **AltStore** lub **Sideloadly** za pomocą swojego Apple ID (darmowy ID działa 7 dni i pozwala na 3 aplikacje; po wygaśnięciu zainstaluj ponownie) albo zbuduj go sam: otwórz `ios/` w Xcode (`xcodegen generate`), wybierz swój zespół i uruchom.
3. Na iOS 16 i nowszym włącz *Settings → Privacy & Security → Developer Mode* i zrestartuj. Jeśli iOS informuje, że deweloper nie jest zaufany, zaufaj mu w *Settings → General → VPN & Device Management*.
4. Przy pierwszym uruchomieniu zezwól na **Local Network** (do znalezienia koncentratora), **Microphone** (połączenia) i **Notifications** (powiadomienia o połączeniach przychodzących). Zezwól na aparat tylko dla sygnałów świetlnych.
5. Połącz się z tą samą siecią Wi‑Fi co telefon sterujący albo z jego hotspotem. Sterowaniem może być także iPhone: włącz *Personal Hotspot*, wybierz **Control** → *Start the hub* i pozwól pozostałym dołączyć do tego hotspotu.
6. Wybierz koncentrator z listy (albo wpisz jego adres) i połącz się. Trzymaj aplikację otwartą z włączonym ekranem (*Display & Brightness → Auto‑Lock → Never* na czas spektaklu); telefon sterujący powinien pozostać podłączony do ładowarki.
7. Niedostępne na iOS: łącze Bluetooth, Wi‑Fi Direct i cicha brama SMS/połączeń. Aplikacja na iPhone nie była jeszcze wypróbowana na prawdziwych telefonach.

## Sześć epok

- **1985 · tarczowa** — okrągła tarcza, którą naprawdę się obraca; impulsy są słyszalne; dwa długie dzwonki.
- **1995 · klawiatura** — tony DTMF, notatnik z numerami, wiadomości z pagera.
- **2003 · komórka** — nazwiska na liście kontaktów, identyfikacja dzwoniącego, SMS ograniczone do 160 znaków.
- **2025 · smartfon** — ludzie na pierwszym miejscu: stuknij ostatni kontakt, by zadzwonić; nowoczesny ciemny wygląd; czat do 500 znaków; miękki dzwonek marimby.
- **2045 · urządzenia noszone** — bez klawiatury, dzwonisz, wybierając imię; dzwonek to ledwo słyszalne szeptane tykanie; potrząśnij telefonem lub stuknij ekran, by odebrać albo się rozłączyć; szeptane wiadomości do 200 znaków.
- **2080 · wspólny umysł** — bez słuchawki: dostrajasz się do umysłu w zasięgu; powoli narastający ton zamiast dzwonka; myśli o długości najwyżej 60 znaków.

## Jak działa wspólna linia

<p align="center"><img src="docs/partyline.svg" width="620" alt="wspólna linia"></p>

1. Dwa telefony są *sprzęgane* przez sterowanie (albo automatycznie w pary). Dzielą linię N, miejsca 1 i 2.
2. Połączenie do abonenta 1 dzwoni na obu telefonach; abonent 1 słyszy rytm własnego numeru (jeden długi dzwonek), abonent 2 słyszy drugi (dwa krótkie dzwonki).
3. Kto odbierze, przejmuje rozmowę; drugi telefon przestaje dzwonić.
4. Gdy linia jest w użyciu, sąsiad, który podniesie słuchawkę, słyszy rozmowę, a rozmówcy słyszą ledwo słyszalne kliknięcie.
5. Słuchacz może *wejść w rozmowę* i mówić; połączenie do sprzężonego telefonu, którego linia jest zajęta, dostaje sygnał zajętości.
6. Sterowanie może po cichu monitorować dowolną linię (bez kliknięcia).

## Dokumentacja

- [Podręcznik użytkownika](docs/GUIDE.md)
- [Protokół](docs/PROTOCOL.md) *(po angielsku)*
- [Audyt adwersarialny](docs/AUDIT.md) *(po angielsku)*
- [Dziennik zmian](CHANGELOG.md) *(po angielsku)*
- [Szczera recenzja i porównanie](docs/REVIEW.md) *(po angielsku)*
- [Strona prezentacyjna](https://chiuta.github.io/CUPLAJ/)

## Szczery stan

Logika koncentratora (połączenia, wspólna linia, uprawnienia, limity, trwałość) jest objęta ponad 250 automatycznymi kontrolami uruchamianymi na JVM. Interfejs użytkownika i ścieżka audio na Androidzie zostały sprawdzone pod kątem typów względem Android 14 SDK, ale **nie były jeszcze testowane na fizycznych urządzeniach**; APK buduje GitHub Actions. Przed spektaklem przetestuj z kilkoma telefonami. Ruch w sieci lokalnej nie jest szyfrowany (PIN i kod pokoju trzymają z daleka uczciwych obcych, ale nie są kryptografią). Funkcje sieciowe wersji 1.1 (szyfrowanie, P2P, SIP, SMS) są objęte testami koncentratora względem symulowanego serwera SIP, ale **nie** były wypróbowane z prawdziwymi operatorami, NAT‑ami ani kartami SIM. Łącza Bluetooth, Wi‑Fi Direct i mDNS (1.2) dzielą tę samą warstwę transportową, testowaną na JVM z symulowanymi kanałami, ale **nie** były wypróbowane na prawdziwych urządzeniach; zachowanie różni się między producentami telefonów. Plug and play (automatyczne dołączanie, zaproszenia, Wi‑Fi Aware, 1.3) **nie** był testowany na urządzeniach; format zaproszenia jest objęty testami JVM. Poprawki z audytu 1.4 i kodeki AIR są objęte testami JVM (symulowany szum, dryf zegara, zły klucz, zakłócenia); kod latarki, kamery, mikrofonu, głośnika, silniczka i akcelerometru **nie** był testowany na prawdziwych telefonach, a rzeczywisty zasięg i szybkość będą się różnić. Funkcje 1.5 są objęte testami JVM (estymacja zegara, opóźnienia, reguły ankiet, limity fotosensytywne); nakładki ekranowe, obsługa przycisku słuchawek i rzeczywista dokładność zegara w telefonach **nie** były testowane na urządzeniach. Funkcje 1.6 są objęte testami JVM (krzywa ducking, fuzzing i zalewanie parsera OSC, integralność transferu plików i bezpieczeństwo ścieżek, przekazywanie przez koncentrator); odtwarzanie obrazów, wideo i klipów, wybieranie plików i okna ustawień **nie** były testowane na urządzeniach. Strefy, reguły, miernik, efekty głosu i języki są objęte testami JVM (silnik reguł, reguły koncentratora, agregacja miernika, filtry głosu mierzone częstotliwością); prawdziwe dźwiękowe znaczniki w pomieszczeniach, pomiary mikrofonem i akcelerometrem oraz jakość głosu na telefonach **nie** były testowane na urządzeniach. Nagrany znacznik można odtworzyć raz dla każdego numeru sekwencji, więc strefy służą atmosferze, nie bezpieczeństwu. Pakiety Art‑Net, przejścia DMX, komunikaty MIDI, wzorce alfabetu Morse’a, raport oraz logika koncentratora dla fal, gry w szepty, podzielonego sekretu i raportu są objęte testami JVM; taśma‑duch, prawdziwe pulpity świetlne i urządzenia MIDI oraz wszystko na prawdziwych telefonach nie były testowane. **iOS:** rdzeń w Swifcie jest testowany na macOS w CI, a aplikacja buduje się dla symulatora, ale **nie była wypróbowana na prawdziwych iPhone’ach ani z prawdziwym dostawcą SIP**.

## Budowanie

Wymaga JDK 17. `./gradlew assembleRelease` tworzy `app/build/outputs/apk/release/app-release.apk` (podpisany kluczem debug, można instalować bezpośrednio). Testy jednostkowe: `./gradlew test`. Przepływ pracy w `.github/workflows` robi jedno i drugie z narzędziami Node ≥ 24 na Ubuntu 26.04.

## Prywatność

Bez analityki, bez serwerów, bez kont. Dźwięk i wiadomości podróżują tylko w obrębie Twojej sieci lokalnej, między telefonami a koncentratorem. Koncentrator przechowuje numery, grupy i sprzężenia na telefonie sterującym, aby restart ich nie utracił.

## Wesprzyj projekt

CUPLAJ jest darmowy i trade‑free. Jeśli pomaga w Twoim spektaklu, możesz postawić autorowi kawę: <https://buymeacoffee.com/echo.of.the.strings>.

## Licencja

MIT © Alexandru‑Ionuț Chiuță (Alexio).
