# CUPLAJ

[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · **Qırımtatarca** · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **İmmersiv teatr içün ortaq hat (party line) telefoniyası**

_Versiya: 1.10.0 · Soñki yañartma: 2026 senesi noyabrniñ 26_

CUPLAJ bir qaç adiy Android telefonını imersiv teatr içün hususiy telefon santralına çevire. Teşkilatçılar ve aktyorlar tamaşacılarnen (ve bir‑birleri ile) meydannıñ yerli Wi‑Fi ağı üzerinden lâkırdı ete — bulut yoq, hesap yoq, reklâma yoq. Onıñ baş hususiyeti *cuplaj*dir: 1980'ler yıllarından taqriben 2006'ge qadar olğan sabit telefonlarnıñ ortaq **hattı**; bunda eki abone bir hattnı paylaşa, türlü ritmlerinen çala ve bir‑birini diñley bile edi.

**[APK'nı alıñız](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [iPhone/iPad içün indiriñiz (.ipa)](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [Bütün versiyalar](https://github.com/chiuta/CUPLAJ/releases)**

## Imkânlar

- **Altı telefon devri** — 1985 çevirmeli, 1995 tuşlı, 2003 mobil (SMS 160), 2025 aqıllı telefon, 2045 taqılabilir cihazlar (fısıldağan çağırışlar, cevap bermek içün silkitüv), 2080 ortaq aqıl (tuş yoq). Idare cevherini devrini canlı deñiştire yaki olarnıñ cümlesinden keçken bir *zaman seyahatını* yibere.
- **Ortaq hat (cuplaj)** — eki telefon bir hattnı paylaşa; birine çağırış her ikisini de çağırılğan abonenıñ ritmi ile çaldıra; ilk tütünini kötergen qomşu çağırışnı ala; qomşunıñ lâkırdısı vaqtında trubkanı kötermek diñlemege, hatta lâkırdığa qarışmağa imkân bere.
- **Altyapı yoq** — bir telefon (idare) merkez (hub) ola. Digerleri Wi‑Fi yaki merkeziñ erişim noqtası ile qoşula; merkezler özü tapıla; ihtiyariy oda kodu ve PIN.
- **Ses** — kerçek çağırışlar (8 kHz), idareden bas‑lâkırdı umumiy duyuru, ekip içün kulis kanalı.
- **Cue'lar** — tam ekran metin, titreşim, zil, flaş, yüksek sesli, devir deñişüvi, yañı kontakt, sesli oqumaq (yerli metinden nutuqqa), ses effektleri, qara ekran, hayalet çağırış.
- **Senariy** — GO ve PLAY (vaqıtlı) olğan cue cedveli, tertipni deñiştirmek, JSON olaraq ithal/ihraç.
- **Idare vastaları** — numaralar, gruppalar, eşleştirmek/ayırmaq, otomatik çiftler, sessiz közetüv, sesni qapatmaq, unutmaq, batareya seviyeleri, hadiseler jurnalı, qayta açılğandan soñ saqlanğan vaziyet, sür'at çeklemesi.
- **8 til ve erişilebilirlik** — İngilizce, Romence, Fransızca, İtalyanca, İspanca, Portugalca, Almanca, Macarca; ayarlanabilir metin büyüklügi; qıfıl ekranından cevap bermek; arqa planda devam ete.
- **Internet ve mobil malümat (1.1)** — `host` yaki `host:port` ile qoşuluñız; ihtiyariy AES‑128‑GCM ağ anahtarı; yerli ağdan tışarıda otomatik G.711 sıqıştırması; keepalive.
- **Doğrudan P2P çağırışlar (1.1)** — ses telefondan telefonğa UDP üzerinden deşük açmaq (hole punching) ile kete, olmasa merkez retranslyatsiyasına qayta; idare onı qapatabile, yalıñız yerli (ögünden) yaki er yerde ete bile.
- **VoIP / SIP şlüzi (1.1)** — idare telefonı SIP temin etici yaki PBX'ke yazıla; ekip tışarığa çağırmaq içün `0`+numara çevire, kelgen SIP çağırışları ic numaranı çaldıra.
- **Mobil ağ (1.1)** — idare telefonınıñ SIM'i vastasınen SMS şlüzi (yibermek ve almaq), çevirgiçni açqan *kerçek çağırış* cue'sı ve Wi‑Fi / mobil köstergisi.
- **Qoşulmaqnıñ dana çoq yolları (1.2)** — Wi‑Fi, erişim noqtası, USB tethering, Ethernet ve mobil malümattan maada Bluetooth (router'siz, taqriben 7 telefon), Wi‑Fi Direct (idare telefonı öz Wi‑Fi ağını yarata) ve mDNS keşfi.
- **Qoş‑ve‑oyna (1.3)** — idare telefonı bütün yarayacaq bağlantılarnı özü aça; digerlerinde telefonlar *Tap ve özü qoşul*ğa yaki davet bağlantısına basa. Wi‑Fi Aware qoşıla.
- **Pekitilgen ve ağdan ayrılğan (1.4)** — düşmanlıq tamaşacı denetimi ve tüzetmeler, ve CUPLAJ‑AIR: cue'larnı ve davetlerni hiç ağsız taşığan üç original protokol (fener → kamera, yüksek sesli → mikrofon, titreşim → akselerometr).
- **Tamaşa idaresi (1.5)** — bir ortaq anda işleyen cue'lar, PANIC cue'sı, tam ekran renk cue'ları, tamaşacı soraşuvları, teslim etilgenini tasdiqlev ve donanım PTT tuşı. Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio ve Livecube ile qıyaslama `docs/COMPARISON.md` içinde.
- **Qıyaslamadaki bütün yalıñız Android‑ğa mahsus, oflayn ilâveğe yarağan şeyler (1.6)** — PA ögünligi (ducking), yarıq ve ses pultları içün kirüv ve çıqış OSC, ve merkez vastasınen yibergen resim, video ve audio‑klip cue'ları.
- **Aqıllı tamaşa (1.7)** — tamaşacını ses ile közetken zonalar, qaideler («kimse 3‑nci zonağa kirgende, oña yiber…»), kalabalıq ölçeri, ses effektleri, altyazılar, çoq tilli ve şahsiylaştırılğan metin, ikâye dallanması.
- **Saxne vastaları (1.8)** — Art‑Net/DMX yarıqları, MIDI, cue dalğaları, fısıltı oyunı, bölünmiş sır, hayalet lenta, zal yarıqlarınıñ emniyet cue'sı, titreşimnen Morze, tamaşadan soñki esap.
- **iPhone ve iPad** — Swift'te tam müşteri ve ev sahibi (Control), Android'nen aynı protokol, şöyle ki ekisi bir tamaşada serbest qarışa; Xcode ile menba kodundan yığıñız (`ios/`).

## Tez başlanğıç

1. APK'nı *Actions* sekmesinden (`CUPLAJ-apk` artefakt) yaki *Releases* saifesinden alıñız ve er telefonğa quruñız.
2. Idare telefonında erişim noqtasını başlatıñız (yaki bütün telefonlarnı bir Wi‑Fi'ğa qoşuñız).
3. Idare telefonında **Control** → *Start the hub* saylañız. Aktyorlar içün PIN'ni ve ihtiyariy oda kodunı yazıp alıñız.
4. Digerlerinde telefonlarda **Spectator** yaki **Actor** sayluñız, merkezni cedveldeñ sayluñız (yaki adresini yazıñız) ve qoşuluñız.
5. Er telefon numara ala (idare 100, aktyorlar 201…, tamaşacılar 6 rakamlı). Trubkanı köteriñiz ve çağırıñız.

> Android Google Play'den tışarıdan qurulğan ilâveler aqqında añlatma bere bilir (Play Protect): More details'ke, soñra Install anyway'ge basıñız. Yañartmalar yalıñız aynı anahtar ile imzalanğan yığımlar arasında işley.

### iPhone ve iPad'de tez başlanğıç

1. `CUPLAJ-<version>-ios-unsigned.ipa` dosyasını *Releases* saifesinden indiriñiz. O imzasız, bunıñ içün iOS onı doğrudan açmay.
2. Apple ID'ñiz ile **AltStore** yaki **Sideloadly** ile quruñız (baqıldamasız ID 7 kün devam ete ve 3 ilâvege izin bere; müddeti bitkende qayta quruñız) yaki özüñiz yığıñız: `ios/` papkasını Xcode'da açıñız (`xcodegen generate`), cemaatiñizni sayluñız ve çalıştırıñız.
3. iOS 16 ve onıñ soñraki versiyalarında *Settings → Privacy & Security → Developer Mode*'nı açıñız ve qayta başlatıñız. Eger iOS yaratıcığa añıqlamaz dese, *Settings → General → VPN & Device Management* içinde ona añıqlañız.
4. İlk açılışta **Local Network** (merkezni tapmaq içün), **Microphone** (çağırışlar) ve **Notifications** (kelgen çağırış haberleri) içün izin beriñiz. Kameranı yalıñız yarıq cue'ları içün izin beriñiz.
5. Idare telefonı ile aynı Wi‑Fi'ğa yaki onıñ erişim noqtasına qoşuluñız. iPhone da idare ola bile: *Personal Hotspot*'nı açıñız, **Control** → *Start the hub* sayluñız ve digerlerini şu erişim noqtasına qoşulsınlar.
6. Merkezni cedveldeñ sayluñız (yaki adresini yazıñız) ve qoşuluñız. Ilâveni ekran açıq alda açıq tutuñız (tamaşa içün *Display & Brightness → Auto‑Lock → Never*); idare telefonı tokqa qoşulğan qalmalı.
7. iOS'te yoq: Bluetooth bağlantısı, Wi‑Fi Direct ve sessiz SMS/çağırış şlüzi. iPhone ilâvesi alâ daa kerçek telefonlarda sınalmağan.

## Altı devir

- **1985 · çevirmeli** — kerçekten çevirgen yumaq dial; impulslar eşitile; eki uzun zil.
- **1995 · tuşlı** — DTMF tonları, numaralar defteri, pager haberleri.
- **2003 · mobil** — kontakt cedvelindeki adlar, çağırıcı kimligi, 160 işaretnen çeklengen SMS.
- **2025 · aqıllı telefon** — evvelâ insanlar: çağırmaq içün soñki kontaktqa basıñız; zamanaviy qaranğı körünüş; 500 işaretke qadar çat; yumuşaq marimba zili.
- **2045 · taqılabilir cihazlar** — tuş yoq, adnı saylap çağırasıñız; zil zor eşitilgen fısıltı tıqıldır; cevap bermek yaki qapatmaq içün telefonnı silkiñiz yaki ekranğa basıñız; 200 işaretke qadar fısıltı haberleri.
- **2080 · ortaq aqıl** — trubka yoq: yaqındaki bir aqılğa ayarlanasıñız; zil yerine yavaş köterilgen ton; en çoq 60 işaretli oy.

## Ortaq hat qaydır işley

<p align="center"><img src="docs/partyline.svg" width="620" alt="ortaq hat"></p>

1. Eki telefon idare tarafından (yaki otomatik çiftlerde) *eşleştirile*. Olar N hattını, 1 ve 2 yuvalarnı paylaşa.
2. 1‑nci abonege çağırış her ekisini de çaldıra; 1‑nci abone öz numarasınıñ ritmini (bir uzun zil), 2‑nci abone digerini (eki qısqa zil) eşite.
3. Kim cevap bere, çağırışnı o ala; digeri telefon çalmasını toqtata.
4. Hat meşğul olğanda trubkanı kötergen qomşu lâkırdını eşite ve taraflar yengil bir tıq eşite.
5. Diñlegen *qarışıp* lâkırdı ete bile; hattı meşğul olğan eşleştirilgen telefonğa çağırış meşğul tonuna çıqa.
6. Idare qaysı bir hattnı sessiz közete bile (tıqsız).

## Vesiqalar

- [Qullanıcı qılavuzı](docs/GUIDE.md)
- [Protokol](docs/PROTOCOL.md) *(İngilizce)*
- [Hasımlıq denetimi](docs/AUDIT.md) *(İngilizce)*
- [Deñişiklik jurnalı](CHANGELOG.md) *(İngilizce)*
- [Dürüst baalav ve qıyaslama](docs/REVIEW.md) *(İngilizce)*
- [Taqdimat saytı](https://chiuta.github.io/CUPLAJ/)

## Dürüst vaziyet

Merkez mantıqı (çağırışlar, ortaq hat, izinler, çeklemeler, saqlanuv) JVM'de çalışqan 250'den çoq otomatik teşkerüv ile qaplanğan. Android qullanıcı arayüzü ve ses yolu Android 14 SDK'ya qarşı tür‑teşkerilgen, amma **alâ fizik cihazlarda sınalmağan**; APK GitHub Actions tarafından yığıla. Tamaşadan evvel bir qaç telefon ile sınañız. Yerli ağdaki trafik şifrelenmey (PIN ve oda kodu dürüst yabancılarnı çetteter, olar kriptografiya degil). 1.1 versiyasınıñ ağ imkânları (şifrelev, P2P, SIP, SMS) simülyatsiya etilgen SIP serverge qarşı merkez sınavları ile qaplanğan, amma kerçek operatorlarda, NAT'larda yaki SIM kartlarda **sınalmağan**. Bluetooth, Wi‑Fi Direct ve mDNS bağlantıları (1.2) aynı taşıma qatlamını paylaşa, JVM'de simülyatsiya etilgen kanallar ile sınalğan, amma kerçek cihazlarda **sınalmağan**; telefon yapıcılar arasında davranış farqlı. Qoş‑ve‑oyna (özü qoşulmaq, davetler, Wi‑Fi Aware, 1.3) cihazlarda sınalmağan; davet formatı JVM sınavları ile qaplanğan. 1.4 denetim tüzetmeleri ve AIR kodeklerı JVM sınavları ile qaplanğan (simülyatsiya etilgen gürültü, saat sürüşi, yañlış anahtar, müdaele); fener, kamera, mikrofon, yüksek sesli, motor ve akselerometr kodu kerçek telefonlarda sınalmağan, ve kerçek dünyadaki menzil ile sür'at farqlı olır. 1.5 imkânları JVM sınavları ile qaplanğan (saat tahmini, keçikmeler, soraşuv qaideleri, fotoduyğun çeklemeler); ekran qatlamları, qulaqlıq tuşı işlevi ve telefonlardaki kerçek saat doğrulığı cihazlarda sınalmağan. 1.6 imkânları JVM sınavları ile qaplanğan (ducking eğrisi, OSC parser fuzzing ve flooding, dosya aktarımı bütünligi ve yol emniyeti, merkez retranslyatsiyası); resimlerniñ, videolarnıñ ve klipler oynatılması, dosya sayloçı ve ayarlar diyalogları cihazlarda sınalmağan. Zonalar, qaideler, ölçer, ses effektleri ve tiller JVM sınavları ile qaplanğan (qaide motoru, merkez qaideleri, ölçer toplaması, tezlik ile ölçülgen ses süzgiçleri); içeride kerçek ses marqaları, mikrofon ve akselerometr ölçümleri ve telefonlarda ses keyfiyeti cihazlarda sınalmağan. Yazılğan marqa er sıra numarası başına bir kere qayta oynatıla bile, onıñ içün zonalar atmosfera içün, emniyet içün degil. Art‑Net paketleri, DMX soluvları, MIDI haberleri, Morze nağışları, esap ve dalğalar, fısıltı oyunı, bölünmiş sır ve esap içün merkez mantıqı JVM sınavları ile qaplanğan; hayalet lenta, kerçek yarıq pultları ve MIDI cihazları, ve kerçek telefonlardaki er şey sınalmağan. **iOS:** Swift özü CI'da macOS'ta sınala ve ilâve simülyator içün yığıla, amma **kerçek iPhone'larda yaki kerçek SIP temin etici ile sınalmağan**.

## Yığuv

JDK 17 kerek. `./gradlew assembleRelease` `app/build/outputs/apk/release/app-release.apk` yarata (debug anahtarı ile imzalanğan, doğrudan qurula). Birim sınavları: `./gradlew test`. `.github/workflows` içindeki iş akışı ekisini de Ubuntu 26.04'te Node ≥ 24 vastaları ile yapa.

## Mahremiyet

Analitika yoq, serverler yoq, hesaplar yoq. Ses ve haberler yalıñız yerli ağıñız içinde, telefonlar ile merkez arasında yürey. Merkez numaralarnı, gruppalarnı ve eşleştirmelerni idare telefonında saqlay, şöyle ki qayta başlatuv olarnı yoq etmesin.

## Projeni desteklegiz

CUPLAJ baqıldamasız ve trade‑free. Eger tamaşañızğa yardım etse, müellifke bir fincan qave ısmarlaya bilesiñiz: <https://buymeacoffee.com/echo.of.the.strings>.

## Ruhsat

MIT © Alexandru‑Ionuț Chiuță (Alexio).
