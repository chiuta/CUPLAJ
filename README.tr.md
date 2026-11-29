# CUPLAJ

[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · **Türkçe** · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **Sürükleyici tiyatro için ortak hat (party line) telefonculuğu**

_Sürüm: 1.10.0 · Son güncelleme: 26 Kasım 2026_

CUPLAJ, bir grup sıradan Android telefonu sürükleyici tiyatro için özel bir telefon santraline dönüştürür. Organizatörler ve oyuncular, seyircilerle (ve birbirleriyle) mekânın yerel Wi‑Fi ağı üzerinden konuşur — bulut yok, hesap yok, reklam yok. Başlıca özelliği *cuplaj*'dır: 1980'lerden yaklaşık 2006'ya kadarki sabit telefonların ortak **hattı**; burada iki abone tek bir hattı paylaşır, farklı ritimlerle çalar ve birbirlerini dinleyebilirdi.

**[APK'yı edinin](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [iPhone/iPad için indirin (.ipa)](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [Tüm sürümler](https://github.com/chiuta/CUPLAJ/releases)**

## Özellikler

- **Altı telefon çağı** — 1985 çevirmeli, 1995 tuşlu, 2003 cep telefonu (SMS 160), 2025 akıllı telefon, 2045 giyilebilir cihazlar (fısıltılı aramalar, yanıtlamak için sallama), 2080 ortak zihin (tuş takımı yok). Kontrol, çağı canlı olarak değiştirir veya hepsinin içinden geçen bir *zaman yolculuğu* gönderir.
- **Ortak hat (cuplaj)** — iki telefon tek bir hattı paylaşır; birine yapılan arama, aranan abonenin ritmiyle ikisini de çaldırır; ahizeyi ilk kaldıran komşu aramayı alır; komşunun görüşmesi sırasında ahizeyi kaldırmak dinlemenizi, hatta araya girmenizi sağlar.
- **Altyapı yok** — bir telefon (kontrol) merkez (hub) olur. Diğerleri Wi‑Fi veya merkezin erişim noktası üzerinden katılır; merkezler otomatik bulunur; isteğe bağlı oda kodu ve PIN.
- **Ses** — gerçek aramalar (8 kHz), kontrolden bas‑konuş anons, ekip için kulis kanalı.
- **Cue'lar** — tam ekran metin, titreşim, zil, flaş, hoparlör, çağ değişimi, yeni kişi, sesli okuma (yerel metinden konuşmaya), ses efektleri, siyah ekran, hayalet arama.
- **Senaryo** — GO ve PLAY (zamanlı) içeren bir cue listesi, yeniden sıralama, JSON olarak içe/dışa aktarma.
- **Kontrol araçları** — numaralar, gruplar, eşleştirme/eşleştirmeyi kaldırma, otomatik çiftler, sessiz izleme, sessize alma, unutma, pil seviyeleri, olay günlüğü, yeniden başlatmalardan sonra korunan durum, hız sınırlama.
- **8 dil ve erişilebilirlik** — İngilizce, Rumence, Fransızca, İtalyanca, İspanyolca, Portekizce, Almanca, Macarca; ayarlanabilir metin boyutu; kilit ekranından yanıtlama; arka planda çalışmaya devam eder.
- **İnternet ve mobil veri (1.1)** — `host` veya `host:port` ile bağlanın; isteğe bağlı AES‑128‑GCM ağ anahtarı; yerel ağ dışında otomatik G.711 sıkıştırma; keepalive.
- **Doğrudan P2P aramalar (1.1)** — ses, UDP üzerinden delik açma (hole punching) ile telefondan telefona gider, olmazsa merkez aktarımına döner; kontrol bunu kapatabilir, yalnızca yerel (varsayılan) veya her yerde olarak ayarlayabilir.
- **VoIP / SIP ağ geçidi (1.1)** — kontrol telefonu bir SIP sağlayıcısına veya santrale kaydolur; ekip dışarı aramak için `0`+numara çevirir, gelen SIP aramaları bir dahili numarayı çaldırır.
- **Mobil ağ (1.1)** — kontrol telefonunun SIM'i üzerinden SMS ağ geçidi (gönderme ve alma), çeviriciyi açan bir *gerçek arama* cue'su ve bir Wi‑Fi / mobil göstergesi.
- **Bağlanmanın daha fazla yolu (1.2)** — Wi‑Fi, erişim noktası, USB paylaşımı, Ethernet ve mobil verinin yanı sıra Bluetooth (yönlendirici yok, yaklaşık 7 telefon), Wi‑Fi Direct (kontrol telefonu kendi Wi‑Fi ağını kurar) ve mDNS keşfi.
- **Tak ve çalıştır (1.3)** — kontrol telefonu uygun tüm bağlantıları kendisi açar; diğer telefonlar *Otomatik bul ve katıl*'a dokunur veya bir davet bağlantısına dokunur. Wi‑Fi Aware eklenir.
- **Sertleştirilmiş ve ağdan bağımsız (1.4)** — düşman seyirci denetimi ve düzeltmeler ile CUPLAJ‑AIR: cue'ları ve davetleri hiç ağ olmadan taşıyan üç özgün protokol (el feneri → kamera, hoparlör → mikrofon, titreşim → ivmeölçer).
- **Gösteri kontrolü (1.5)** — ortak tek bir anda tetiklenen cue'lar, bir PANIC cue'su, tam ekran renk cue'ları, seyirci anketleri, teslim onayı ve donanım PTT tuşu. Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio ve Livecube ile karşılaştırma `docs/COMPARISON.md` dosyasındadır.
- **Karşılaştırmadaki, yalnızca Android'e özgü çevrimdışı bir uygulamaya uyan her şey (1.6)** — PA önceliği (ducking), ışık ve ses masaları için giriş ve çıkış OSC'si ve merkez üzerinden gönderilen görüntü, video ve ses klibi cue'ları.
- **Akıllı gösteri (1.7)** — seyirciyi sesle izleyen bölgeler, kurallar («biri 3. bölgeye girdiğinde ona şunu gönder…»), kalabalık ölçer, ses efektleri, altyazılar, çok dilli ve kişiselleştirilmiş metin, hikâye dallanması.
- **Sahne araçları (1.8)** — Art‑Net/DMX ışıkları, MIDI, cue dalgaları, fısıltı oyunu, bölünmüş sır, hayalet bant, salon ışıkları güvenlik cue'su, titreşimle mors, gösteri sonrası rapor.
- **iPhone ve iPad** — Swift ile yazılmış tam bir istemci ve ana makine (Control), Android ile aynı protokol; böylece ikisi tek bir gösteride serbestçe karışabilir; Xcode ile kaynaktan derleyin (`ios/`).

## Hızlı başlangıç

1. APK'yı *Actions* sekmesinden (`CUPLAJ-apk` çıktısı) veya *Releases* sayfasından edinin ve her telefona kurun.
2. Kontrol telefonunda erişim noktasını başlatın (veya tüm telefonları aynı Wi‑Fi'ye bağlayın).
3. Kontrol telefonunda **Control** → *Start the hub* seçin. Oyuncular için PIN'i ve isteğe bağlı olarak bir oda kodunu not edin.
4. Diğer telefonlarda **Spectator** veya **Actor** seçin, merkezi listeden seçin (veya adresini yazın) ve bağlanın.
5. Her telefon bir numara alır (kontrol 100, oyuncular 201…, seyirciler 6 haneli). Ahizeyi kaldırın ve arayın.

> Android, Google Play dışından kurulan uygulamalar için uyarı verebilir (Play Protect): Daha fazla ayrıntı'ya, ardından Yine de yükle'ye dokunun. Güncellemeler yalnızca aynı anahtarla imzalanmış sürümler arasında çalışır.

### iPhone ve iPad'de hızlı başlangıç

1. `CUPLAJ-<version>-ios-unsigned.ipa` dosyasını *Releases* sayfasından indirin. İmzasızdır, bu yüzden iOS onu doğrudan açmaz.
2. Apple ID'nizle **AltStore** veya **Sideloadly** ile kurun (ücretsiz bir kimlik 7 gün sürer ve 3 uygulamaya izin verir; süresi dolunca yeniden kurun) ya da kendiniz derleyin: `ios/` klasörünü Xcode'da açın (`xcodegen generate`), ekibinizi seçin ve çalıştırın.
3. iOS 16 ve üzerinde *Settings → Privacy & Security → Developer Mode* seçeneğini açın ve yeniden başlatın. iOS geliştiricinin güvenilmez olduğunu söylerse, *Settings → General → VPN & Device Management* altında güvenin.
4. İlk açılışta **Local Network** (merkezi bulmak için), **Microphone** (aramalar) ve **Notifications** (gelen arama uyarıları) izinlerini verin. Kameraya yalnızca ışık cue'ları için izin verin.
5. Kontrol telefonuyla aynı Wi‑Fi'ye veya onun erişim noktasına katılın. Bir iPhone da kontrol olabilir: *Personal Hotspot*'u açın, **Control** → *Start the hub* seçin ve diğerlerinin o erişim noktasına katılmasını sağlayın.
6. Merkezi listeden seçin (veya adresini yazın) ve bağlanın. Uygulamayı ekran açıkken açık tutun (gösteri için *Display & Brightness → Auto‑Lock → Never*); kontrol telefonu şarja takılı kalmalıdır.
7. iOS'ta mevcut değil: Bluetooth bağlantısı, Wi‑Fi Direct ve sessiz SMS/arama ağ geçidi. iPhone uygulaması henüz gerçek telefonlarda denenmedi.

## Altı çağ

- **1985 · çevirmeli** — gerçekten çevirdiğiniz yuvarlak bir kadran; darbeler duyulur; iki uzun zil.
- **1995 · tuşlu** — DTMF tonları, numara defteri, çağrı cihazı mesajları.
- **2003 · cep telefonu** — kişi listesinde isimler, arayan kimliği, 160 karakterle sınırlı SMS.
- **2025 · akıllı telefon** — önce insanlar: aramak için son bir kişiye dokunun; modern karanlık görünüm; 500 karaktere kadar sohbet; yumuşak bir marimba zili.
- **2045 · giyilebilir cihazlar** — tuş takımı yok, bir isim seçerek ararsınız; zil güçlükle duyulan fısıltılı bir tıktır; yanıtlamak veya kapatmak için telefonu sallayın ya da ekrana dokunun; 200 karaktere kadar fısıltı mesajları.
- **2080 · ortak zihin** — ahize yok: menzildeki bir zihne ayarlanırsınız; zil yerine yavaşça yükselen bir ton; en fazla 60 karakterlik düşünceler.

## Ortak hat nasıl çalışır

<p align="center"><img src="docs/partyline.svg" width="620" alt="ortak hat"></p>

1. İki telefon kontrol tarafından (veya otomatik olarak çiftler halinde) *eşleştirilir*. N hattını, 1. ve 2. yuvaları paylaşırlar.
2. 1. aboneye yapılan arama ikisini de çaldırır; 1. abone kendi numarasının ritmini (bir uzun zil), 2. abone diğerini (iki kısa zil) duyar.
3. Kim yanıtlarsa aramayı o alır; diğer telefon çalmayı keser.
4. Hat kullanımdayken ahizeyi kaldıran komşu konuşmayı duyar ve taraflar hafif bir klik sesi duyar.
5. Dinleyen *araya girip* konuşabilir; hattı meşgul olan eşleştirilmiş bir telefonu arayan meşgul tonu alır.
6. Kontrol herhangi bir hattı sessizce izleyebilir (klik yok).

## Belgeler

- [Kullanıcı kılavuzu](docs/GUIDE.md)
- [Protokol](docs/PROTOCOL.md) *(İngilizce)*
- [Saldırgan denetimi](docs/AUDIT.md) *(İngilizce)*
- [Değişiklik günlüğü](CHANGELOG.md) *(İngilizce)*
- [Dürüst inceleme ve karşılaştırma](docs/REVIEW.md) *(İngilizce)*
- [Tanıtım sitesi](https://chiuta.github.io/CUPLAJ/)

## Dürüst durum

Merkez mantığı (aramalar, ortak hat, izinler, sınırlar, kalıcılık) bir JVM üzerinde çalışan 250'den fazla otomatik denetimle kapsanır. Android kullanıcı arayüzü ve ses yolu Android 14 SDK'sına karşı tür denetiminden geçirilmiştir ancak **henüz fiziksel cihazlarda test edilmemiştir**; APK, GitHub Actions tarafından derlenir. Bir gösteriden önce bir avuç telefonla test edin. Yerel ağdaki trafik şifrelenmez (PIN ve oda kodu dürüst yabancıları uzak tutar, kriptografi değildir). Sürüm 1.1 ağ özellikleri (şifreleme, P2P, SIP, SMS) simüle edilmiş bir SIP sunucusuna karşı merkez testleriyle kapsanır, ancak gerçek operatörlerde, NAT'larda veya SIM kartlarda **denenmemiştir**. Bluetooth, Wi‑Fi Direct ve mDNS bağlantıları (1.2) aynı taşıma katmanını paylaşır; JVM'de simüle edilmiş kanallarla test edilmiştir, ancak gerçek cihazlarda **denenmemiştir**; davranış telefon üreticileri arasında farklılık gösterir. Tak ve çalıştır (otomatik katılma, davetler, Wi‑Fi Aware, 1.3) cihazlarda test **edilmemiştir**; davet biçimi JVM testleriyle kapsanır. 1.4 denetim düzeltmeleri ve AIR kodekleri JVM testleriyle kapsanır (simüle edilmiş gürültü, saat kayması, yanlış anahtar, girişim); el feneri, kamera, mikrofon, hoparlör, motor ve ivmeölçer kodu gerçek telefonlarda test **edilmemiştir** ve gerçek dünyadaki menzil ile hız farklı olacaktır. 1.5 özellikleri JVM testleriyle kapsanır (saat kestirimi, gecikmeler, anket kuralları, fotosensitif sınırlar); ekran katmanları, kulaklık düğmesi işleme ve telefonlardaki gerçek saat doğruluğu cihazlarda test **edilmemiştir**. 1.6 özellikleri JVM testleriyle kapsanır (ducking eğrisi, OSC ayrıştırıcı fuzzing'i ve taşırma testi, dosya aktarımı bütünlüğü ve yol güvenliği, merkez aktarımı); görüntülerin, videoların ve klipların oynatılması, dosya seçici ve ayar iletişim kutuları cihazlarda test **edilmemiştir**. Bölgeler, kurallar, ölçer, ses efektleri ve diller JVM testleriyle kapsanır (kural motoru, merkez kuralları, ölçer toplulaştırması, frekansla ölçülen ses filtreleri); kapalı mekânda gerçek ses işaretçileri, mikrofon ve ivmeölçer ölçümleri ve telefonlardaki ses kalitesi cihazlarda test **edilmemiştir**. Kaydedilmiş bir işaretçi her sıra numarası için bir kez yeniden oynatılabilir, bu yüzden bölgeler atmosfer içindir, güvenlik için değil. Art‑Net paketleri, DMX geçişleri, MIDI mesajları, mors desenleri, rapor ve dalgalar, fısıltı oyunu, bölünmüş sır ve rapor için merkez mantığı JVM testleriyle kapsanır; hayalet bant, gerçek ışık masaları ve MIDI cihazları ile gerçek telefonlardaki her şey test edilmemiştir. **iOS:** Swift çekirdeği CI'da macOS üzerinde test edilir ve uygulama simülatör için derlenir, ancak **gerçek iPhone'larda veya gerçek bir SIP sağlayıcısına karşı denenmemiştir**.

## Derleme

JDK 17 gerekir. `./gradlew assembleRelease`, `app/build/outputs/apk/release/app-release.apk` dosyasını üretir (hata ayıklama anahtarıyla imzalanır, doğrudan kurulabilir). Birim testleri: `./gradlew test`. `.github/workflows` içindeki iş akışı ikisini de Ubuntu 26.04 üzerinde Node ≥ 24 araçlarıyla yapar.

## Gizlilik

Analitik yok, sunucu yok, hesap yok. Ses ve mesajlar yalnızca yerel ağınızın içinde, telefonlar ile merkez arasında dolaşır. Merkez; numaraları, grupları ve eşleştirmeleri kontrol telefonunda saklar, böylece yeniden başlatma bunları kaybettirmez.

## Projeyi destekleyin

CUPLAJ ücretsizdir ve trade‑free'dir. Gösterinize yardımcı olursa, yazara bir kahve ısmarlayabilirsiniz: <https://buymeacoffee.com/echo.of.the.strings>.

## Lisans

MIT © Alexandru‑Ionuț Chiuță (Alexio).
