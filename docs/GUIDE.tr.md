# CUPLAJ — Kullanım kılavuzu

[English](GUIDE.md) · [Română](GUIDE.ro.md) · [Français](GUIDE.fr.md) · [Italiano](GUIDE.it.md) · [Español](GUIDE.es.md) · [Português](GUIDE.pt.md) · [Deutsch](GUIDE.de.md) · [Magyar](GUIDE.hu.md) · [Українська](GUIDE.uk.md) · [Romani čhib](GUIDE.rmy.md) · **Türkçe** · [Qırımtatarca](GUIDE.crh.md) · [Русский](GUIDE.ru.md) · [Српски](GUIDE.sr.md) · [Slovenčina](GUIDE.sk.md) · [Български](GUIDE.bg.md) · [Hrvatski](GUIDE.hr.md) · [Ελληνικά](GUIDE.el.md) · [ייִדיש](GUIDE.yi.md) · [Čeština](GUIDE.cs.md) · [Polski](GUIDE.pl.md) · [Հայերեն](GUIDE.hy.md) · [Русиньскый язык](GUIDE.rue.md) · [Shqip](GUIDE.sq.md) · [Македонски](GUIDE.mk.md) · [Esperanto](GUIDE.eo.md) · [Latina](GUIDE.la.md)

_Sürüm: 1.10.0 · Son güncelleme: 2026-11-26_

## 1. Gösteriden önce

- Tüm telefonlar için tek bir Wi‑Fi ağı kullanın veya kontrol telefonunun hotspot'unu kullanın. Yönlendiricilerde *istemci yalıtımını* (client isolation) kapatın.
- APK'yı kurun, mikrofon ve bildirim izinlerini verin ve uygulamanın **Aa** menüsünde, sistemin uygulamayı uyutmaması için *Uygulamayı canlı tut* seçeneğini seçin.
- Tüm telefonları şarj edin; kontrol, pil düzeylerini gösterir ve %20'nin altında uyarır.

## 2. Roller ve numaralar

- **Kontrol** — merkez; her şeyi görür, ipuçları (cue) gönderir, telefonları eşler. Numarası 100.
- **Oyuncu** — PIN gerekir; ekibe yayın yapabilir ve herkesi arayabilir. Numaralar 201 ve üstü.
- **Seyirci** — aramaları, iletileri ve ipuçlarını alır; yalnızca ekiple konuşabilir. Altı haneli numaralar.
- Kontrol, her numarayı değiştirebilir ve grup atayabilir (örneğin *balkon*, *kiler*).

## 3. Telefonu kullanma

- **1985** — ahizeyi kaldırın (düğme), tonu bekleyin, kadranı çevirin; numara kısa bir duraklamadan sonra kendiliğinden çevrilir.
- **1995** — kaldırın, ardından tuş takımını kullanın; not defteri, kontrolün eklediği numaraları listeler.
- **2003** — numarayı yazın ve *Ara* düğmesine basın; iletiler 160 karakterle sınırlıdır.
- Çalan bir telefon, kilit ekranında bile bildirimden yanıtlanabilir.

## 4. Uygulamada ortak hat (party line)

- Kontrol sekmesinde iki cihaz seçin ve *2'yi eşle* düğmesine basın veya tüm boştaki telefonları eşleştirmek için *Otomatik çiftler* düğmesine basın.
- Bir hattı duyulmadan izlemek için kontrolde *Dinle* seçeneğini kullanın.
- Seçenekler, komşu dinlemeyi, tıklama sesini veya telefonlar arası iletileri kapatmanıza izin verir.

## 5. İpuçları (cue)

- Bir hedef (herkes, seyirciler, oyuncular, seçili cihazlar, bir grup, tek bir numara), bir tür ve bir metin seçin, sonra *İpucu gönder* düğmesine basın.
- Örnekler: `Mother;204455` bir kişi ekler; `1;It is nearly midnight` ekranı soluk bir metinle karartır; `Dr. Voss;204455;Come to the cellar` yanıtlandığında konuşan hayalet bir arama yapar.

## 6. Senaryo

- Gösteriyi hedef, tür, metin ve gecikmeyle adımlar olarak oluşturun. **GO** sonraki adımı gönderir; **PLAY** kalanını seçili adımdan itibaren otomatik çalıştırır.
- Senaryoyu JSON olarak dışa aktarın ve başka bir kontrol telefonunda içe aktarın.

## 7. Sorun giderme

- *Merkez bulunamadı* — aynı ağı denetleyin, istemci yalıtımını kapatın veya merkezin adresini yazın.
- *Yanlış PIN / oda kodu* — kontrol ikisini de başlangıç ekranında gösterir.
- *Port meşgul* — 8470 portunu kullanan başka bir uygulamayı kapatın.
- *Sessiz aramalar* — mikrofon iznini ve Ses sekmesindeki hoparlör anahtarını denetleyin.

## 8. İnternet, VoIP ve mobil ağ (1.1)

- **Ağ anahtarı** — başlangıç ekranında *Şifreli bağlantı* seçeneğini açın; kontrol bir anahtar gösterir (xxxx‑xxxx‑xxxx‑xxxx). Bunu diğer her telefonda *Ağ anahtarı* alanına yazın. Doğru anahtar olmadan merkez bağlantıyı reddeder. Trafik yerel ağınızdan çıktığında her zaman kullanın.
- **İnternetten** — yönlendiricide TCP 8470 ve UDP 8472 portlarını kontrol telefonuna yönlendirin ve genel adresi (`host` veya `host:port`) *Merkez adresi* alanına yazın. Mobil veride başka bir şey gerekmez.
- **P2P** — Kontrol sekmesinde *Doğrudan aramalar* seçeneği kapalı / yalnızca yerel ağ / her yerde arasında döner. *Her yerde*, iki telefonun birbirinin genel IP'sini öğrenmesini sağlar; arama doğrudan olduğu sürece kontrol dinleyemez, sessize alamaz veya araya giremez (gerektiğinde otomatik olarak röleye geri döner).
- **SIP hattı** — Ayarlar → *VoIP / SIP hattı…*: sunucu, kullanıcı, parola, isteğe bağlı alan adı ve gelen aramalar için dahili numara (varsayılan 100). Uygulamak için merkezi yeniden başlatın. Personel `0` + harici numarayı çevirir; seyirciler dışarıyı arayamaz. Her arama 15 dakikayla sınırlıdır. SIP ve RTP şifreli değildir.
- **SMS** — Ayarlar → *SMS ağ geçidi* (SIM ve SMS izinleri gerekir). Personel, İletiler sekmesinde *Gerçek bir telefon numarasına SMS* seçeneğini seçer; gelen SMS'ler personele *SMS* adından iletiler olarak görünür. Sınır: dakikada 20. Operatör ücretleri uygulanır.
- **Gerçek arama** — *gerçek telefon araması* ipucu, numarayla telefonun çeviricisini açar. Android, bir uygulamanın hücresel aramayı ortak hatta yönlendirmesine izin vermez; bu yüzden GSM arama sesi köprülenemez; bunun için SIP hattını kullanın.

## 9. Yönlendirici olmadan bağlanma (1.2)

- **Aynı merkez, her bağlantı** — aramalar, ortak hat, ipuçları, şifreleme ve PIN her bağlantı üzerinde aynı şekilde çalışır; yalnızca telefonun merkeze ulaşma yolu değişir.
- **Hotspot, USB tethering, Ethernet** — telefonlara bir IP ağı veren her bağlantı kurulum gerektirmeden çalışır; adresi kullanın veya merkezin bulunmasına izin verin.
- **Bluetooth** — kontrol telefonunda merkezi *Bluetooth bağlantısı: AÇIK* ile başlatın ve *Bluetooth ile görünür yap* düğmesine basın. Diğer telefonlarda *Bluetooth ile bul* düğmesine basın ve kontrol telefonunu (🔵) seçin. Menzil kısadır ve bir merkeze yaklaşık 7 telefon sığar; ses otomatik olarak sıkıştırılır. Eşleştirme gerekmez; erişim yine PIN, oda kodu ve ağ anahtarıyla korunur.
- **Wi‑Fi Direct** — kontrol telefonunda merkezi *Wi‑Fi Direct grubu: AÇIK* ile başlatın. Diğer telefonlarda *Wi‑Fi Direct bul* düğmesine basın ve kontrol telefonunu (📡) seçin; kontrol telefonu her telefonu kabul etmenizi isteyebilir. Katıldıktan sonra merkez listede görünür. Telefonlar genellikle bir Wi‑Fi Direct grubundayken normal Wi‑Fi'lerinde kalamaz ve bazı modeller kontrol telefonunun ikisinde birden olmasını desteklemez.
- **mDNS** — merkez ayrıca mDNS/DNS‑SD (🌐) ile kendini duyurur; bu, olağan yayını engelleyen ağlarda onu bulur.
- **Dahil değil** — Wi‑Fi Aware (az telefon destekler) ve Google'ın Nearby Connections'ı (bu trade‑free uygulamanın kaçındığı Google Play Services gerektirir). Bluetooth Low Energy ses için çok yavaştır.

## 10. Tak ve çalıştır (1.3)

- **Kontrol telefonu** — *Kontrol* seçeneğini seçin, sonra *Merkezi başlat*. *Tak ve çalıştır* açıkken (varsayılan) CUPLAJ, Wi‑Fi / hotspot, mDNS, Bluetooth ve Wi‑Fi Aware'i açar ve Wi‑Fi ağı yoksa bir Wi‑Fi Direct grubu oluşturur. Tek izin istemini kabul edin. Ayarlar etkin bağlantıları gösterir.
- **Diğer telefonlar, en kolayı** — kontrol telefonunda Ayarlar → *Seyirciler için davet paylaş* (veya *oyuncular*); bağlantıyı herhangi bir uygulamayla gönderin. CUPLAJ kurulu olan ve ona dokunan herkesin telefonu yapılandırılır (adres, anahtar, PIN, oda) ve bağlanır.
- **Diğer telefonlar, bağlantısız** — bir rol seçin ve *Otomatik bul ve katıl* düğmesine dokunun. CUPLAJ tüm bağlantıları aynı anda arar (Wi‑Fi, mDNS, Bluetooth, Wi‑Fi Direct, Wi‑Fi Aware) ve bulduğu en iyi merkeze bağlanır: önce yerel ağ, en son Bluetooth.
- **Wi‑Fi Aware** — destekleyen telefonlar yönlendirici ve kurulum olmadan birbirini bulur. Birçok telefon desteklemez; sizinki desteklemiyorsa hiçbir şey bozulmaz.
- **Güvenlik** — bir davet yalnızca bir seyirci veya oyuncu oluşturabilir, asla bir kontrol telefonu oluşturamaz. Bağlantılar anahtarı ve PIN'i içerir; bu yüzden onları yalnızca davet ettiğiniz kişilere gönderin.

## 11. Sağlamlaştırılmış + AIR (1.4)

- **Daha güvenli merkez** — 6 haneli rastgele PIN, her bağlantı için yeni bir anahtar, kimliği doğrulanmamış bağlantılar ve ileti boyutu üzerinde sınırlar, tekrarlanan yanlış PIN'lerden sonra kilitleme ve herhangi bir davet bağlantısı uygulanmadan önce bir onay.
- **LUMEN (ışık)** — kontrol telefonu el fenerini yakıp söndürür; başka bir telefon arka kamerasıyla izler. Odayı loşlaştırın, 1–3 m, feneri kameraya doğrultun. Yavaştır (birkaç saniye) ama her türlü gürültü duvarından geçer.
- **SONUS (ses)** — hoparlör bir ton kodu çalar; yakın‑ultrasonik (çoğu yetişkin duyamaz) veya duyulabilir; diğer telefon mikrofonuyla dinler. İpuçlarını ve bir merkez davetini (adres ve PIN) taşır.
- **TACTUS (titreşim)** — titreşim motoru kısa ve uzun darbeler gönderir; aynı yüzeyde duran başka bir telefon bunları ivmeölçeriyle hisseder. Sessizlikte ve karanlıkta çalışır, kısa ipuçları taşır.
- **Kullanım** — Ayarlar → *Hava bağlantıları*: istediğiniz dinleyicileri açın (kamera / mikrofon / ivmeölçer; telefon izin ister), sonra kontrol telefonunda bir gönder düğmesine basın. Paketler, ağ anahtarından türetilmiş kısa bir kimlik doğrulama etiketi taşır ve yeniden oynatılamaz.

## 12. Gösteri kontrolü (1.5)

- **Ortak an** — ipucu metnini `@3.5;` ile başlatın; bu, ipucunu her telefonda aynı anda şu andan 3,5 sn sonra tetikler. Telefonlar saatlerini bağlanırken ve her dakika merkezle eşitler; 10 sn'den fazla geciken bir ipucu eskimiş olarak tetiklenmek yerine atılır.
- **PANIC** — ipucu türü *PANIC: her şeyi durdur*, çalmayı, titreşimi, konuşmayı, ses efektlerini, siyah ve renkli ekranları, sahte aramaları ve bekleyen zamanlanmış ipuçlarını susturur. AIR üzerinden de çalışır.
- **Renk** — `#RRGGBB;seconds;pulses per second` ekranı doldurur. Işığa duyarlı seyirciler için darbeler saniyede 2 ile sınırlıdır; ekrana uzun basmak onu kapatır.
- **Anket** — `question;option 1;option 2;…` seyircilere ve oyunculara sorar; her telefon bir oy alır (değiştirilebilir). *Anketi bitir* sonucu kontrol telefonuna gösterir. Anketler senaryoda adım olabilir.
- **Teslimat** — her ipucundan sonra kontrol telefonu *çevrimiçi M telefondan N'ye gönderildi* bilgisini gösterir. **Donanım PTT** — Ayarlar → *Donanım PTT tuşu*, uygulama öndeyken kulaklık düğmesini ve ses artırmayı bas‑konuş (push‑to‑talk) tuşuna çevirir.

## 13. Medya, OSC, öncelik (1.6)

- **PA önceliği** — kontrol telefonu (veya bir oyuncu) herkese konuşurken, telefonlardaki diğer tüm sesler %30'a düşer ve yumuşakça geri döner. Ayarlar → *PA önceliği* bunu kapatır.
- **Medya ipuçları** — kontrol telefonunda, İpucu sekmesi → *Dosya gönder…* bir resim, video veya ses dosyası seçer (8 MB'a kadar) ve onu parçalar halinde seçili telefonlara gönderir; her telefon boyutu ve sağlama toplamını denetler ve hasarlı bir dosyayı yok sayar. Ardından *Ekranda resim*, *Ekranda video* veya *Ses klibi* ipucu türlerini kullanın (son dosyayı kullanmak için metni boş bırakın veya `code;seconds` yazın). Uzun basmak bir resmi veya videoyu kapatır. Sonradan katılan telefonlarda dosya yoktur: yeniden gönderin.
- **OSC çıkışı** — Ayarlar → *OSC*: her ipucu ayrıca `/cuplaj/cue <to> <kind> <text>` olarak UDP üzerinden bir ışık veya ses masasına, QLab'a ya da Companion'a gönderilir.
- **OSC girişi** — masa, kontrol telefonuna `/cuplaj/<hub PIN>/go`, `/panic`, `/stop` veya `/cue <to> <kind> <text>` gönderebilir (varsayılan port 8473). Adresteki PIN tek korumadır: gösteri ağını özel tutun. Saniyede en çok 20 ileti kabul edilir.
- **Dahil değil** — iOS (yalnızca Android), bir program yayını ve mevcut grup kanallarından fazlası.

## 14. Akıllı gösteri (1.7)

- **Bölgeler** — bir telefonu bir odaya koyun (veya bir karakterin cebinde tutun), Ayarlar → *Hava bağlantıları* → *Bölge işareti* ve 1–9 bölge numarasını gösterene kadar dokunun: çoğu kişinin duyamayacağı yakın‑ultrasonik bir kodu her 7 sn'de bir çalar. *Dinle: SONUS* açık olan seyirci telefonları hangi bölgeyi duyduklarını bildirir; kontrol telefonu adlarının yanında 📍 gösterir. 30 sn sessizlik, ayrıldıkları anlamına gelir.
- **Kurallar** — kontrol telefonu, Ayarlar → *Kurallar*, satır başına bir tane: `zone 3 once > self | text | Welcome, {name}`, `pollwin 1 > all | color | #00ff00;3`, `meter noise 70 > all | blackout | 1;`, `pollwin 2 > all | goto | Ending B`. *self*, kuralı tetikleyen kişidir; `goto` senaryoyu ada veya numaraya göre bir adıma atlatır; böylece bir anket hikâyeyi seçebilir.
- **Kalabalık ölçer** — ipucu sekmesinde: seçili telefonlarda 5 sn *gürültü* veya *hareket ölçün*. Her telefon yalnızca 0–100 arası bir sayı gönderir, asla ses göndermez. Ortalamayı, tepeyi ve kaç telefonun yanıtladığını görürsünüz ve kurallar buna tepki verebilir.
- **Ses efektleri** — kontrol listesinde telefonları seçin, *Ses efekti…*: robot, eski radyo, yankı, kalın, ince, lo‑fi. Efekt, gönderilmeden önce o telefonda uygulanır; böylece onu duyan herkes aynı sesi alır.
- **Altyazılar ve diller** — ipucu türü *Altyazı* büyük alt yazılar gösterir; herhangi bir metin ipucu `en=Hello|ro=Salut|fr=Bonjour` taşıyabilir ve her telefon kendi dilini kullanır (yoksa İngilizce, o da yoksa ilki). `{name}` ve `{number}`, alan telefonun kendi adı ve numarası olur.

## 15. Sahne araçları (1.8)

- **Işıklar ve müzik** — *dmx* (`0;1=255,2-4=128;2000` = evren 0, kanal 1 tam, kanallar 2–4 yarım, 2 sn geçiş) ve *midi* (`note 60 127`, `cc 7 100`, `pc 5`, `mmc play`) ipucu türleri kontrol telefonunda çalışır: Ayarlar → *Art‑Net / DMX çıkışı* aynı Wi‑Fi üzerindeki bir düğüme veya masaya Art‑Net (UDP 6454) gönderir; MIDI bulunan ilk USB/Bluetooth MIDI cihazına gider.
- **Dalga** — bir ipucu metnini `~150;` ile başlatın (varsa `@3;` sonrasında) ve merkez onu telefonlara numara sırasıyla, 150 ms arayla birbiri ardına gönderir: odada bir dalgalanma.
- **Fısıltı oyunu** — *Gösteri araçları → Fısıltı oyunu*: bir ileti ve telefon numaralarını sırayla yazın; her kişi bir öncekinin ilettiğini görür, değiştirebilir ve iletir. Kontrol telefonu özgün iletiyi ve her bozulmayı alır.
- **Bölünmüş sır** — bir tümce, sözcük sözcük telefonlara bölünür; tümceyi ilk söyleyen (Ayarlar → *Sır tümcesini söyle*) bulmacayı çözer; kontrol telefonuna kimin çözdüğü bildirilir ve `solved` kural tetikleyicisi bir ipucu tetikleyebilir (örn. bir kapı açılır).
- **Hayalet bant** — bir telefonun mikrofonundan merkezde 60 sn'ye kadar kayıt alın ve daha sonra herhangi bir gruba, hiçbir yerden gelen bir ses olarak çalın (ayrılmış kaynak 253).
- **Salon ışıkları** — ipucu türü *house*: her şeyi durdurur (PANIC gibi), titreştirir, beyaz bir ekran ve sakin bir ileti gösterir. **Mors** — ipucu türü *morse* bir metni Mors koduyla titreştirir.
- **Rapor** — *Gösteri araçları → Rapor*: toplamlar, telefon başına aramalar/iletiler/bölge girişleri/pil ve tüm zaman çizelgesini içeren bir Markdown dosyası; herhangi bir uygulamayla paylaşılır.
- **Sınırlar ve güvenlik (1.8)** — bir dalga asla 20 sn'den uzun sürmez (büyük odalarda adım küçülür; aynı anda en çok 4 dalga); 90 sn içinde yanıt vermeyen bir fısıltı oyunu telefonu atlanır; bölünmüş bir sır en az 2 sözcük ve 4 Latin harf veya rakamdan oluşan bir tümce gerektirir (tahmin denetimi büyük/küçük harfi, aksanları ve noktalamayı yok sayar); aynı anda tek bir hayalet bant oynatması; Mors 45 sn'de kesilir; Art‑Net ilk *dmx* ipucuna kadar hiçbir şey göndermez (böylece açılmakla bir donanımı karartamaz) ve 8 evrene kadar tutar; *dmx* ve *midi* yalnızca kontrol telefonunda çalışır (oradaki ipuçları ve senaryolar), kural eylemleri olarak değil.

## 16. İpucu başvurusu (tüm türler)

- **Önekler** — `@3.5;` ipucunu her telefonda aynı anda 3,5 sn sonra tetikler; `~150;` (`@…;` sonrasında) onu telefonlara 150 ms arayla birbiri ardına gönderir; `en=Hello|ro=Salut` her telefonun dilini seçer; `{name}` ve `{number}` her telefonda değiştirilir.
- **`text`** — Ekranda metin: Tam ekran gösterilen metin
- **`vibrate`** — Titreşim: ms cinsinden süre (örn. 800)
- **`ring`** — Çalma: (metin gerekmez)
- **`flash`** — Flaş: ms cinsinden süre (örn. 1500)
- **`speaker`** — Hoparlör: 1 = açık, 0 = kapalı
- **`contact`** — Kişi ekle: Ad;numara (örn. Mother;204455)
- **`era`** — Dönemi değiştir: 1985, 1995, 2003, 2025, 2045 veya 2080 (veya bir liste: 1985,2080;4000)
- **`say`** — Konuşulan ses: Söylenecek metin
- **`sound`** — Ses efekti: bell, siren, knock, static
- **`blackout`** — Siyah ekran: 1;metin veya 0
- **`fakecall`** — Hayalet arama: Ad;numara;söylenecek sözler
- **`realcall`** — Gerçek telefon araması (çeviriciyi açar): Çevrilecek numara, örn. +40721000111
- **`panic`** — PANIC: her şeyi durdur: (metin yok)
- **`color`** — Tam ekran renk: #RRGGBB;saniye;saniyedeki darbe (en çok 2)
- **`poll`** — Anket (seyirci oylaması): soru;seçenek 1;seçenek 2;… (2–6 seçenek)
- **`pollend`** — Anketi bitir ve sonucu göster: (metin yok)
- **`image`** — Ekranda resim: dosya kodu;saniye (önce dosyayı gönderin; boş = son dosya)
- **`video`** — Ekranda video: dosya kodu;saniye (önce dosyayı gönderin; boş = son dosya)
- **`clip`** — Ses klibi: dosya kodu;saniye (önce dosyayı gönderin; boş = son dosya)
- **`caption`** — Altyazı (ekranda alt yazı): metin veya en=Hello|ro=Salut|fr=Bonjour (her telefon kendi dilini gösterir; {name} = telefonun adı)
- **`dmx`** — Işıklar: Art‑Net/DMX (Regie telefonu): evren;kanal=değer,aralık=değer;geçiş ms — örn. 0;1=255,2-4=128;2000
- **`midi`** — MIDI çıkışı (Regie telefonu): note 60 127 [ch] · off 60 [ch] · cc 7 100 [ch] · pc 5 [ch] · mmc play|stop|record
- **`morse`** — Titreşimle Mors kodu: vuruşla verilecek metin (harfler ve rakamlar; ~ 60 karakter)
- **`house`** — Salon ışıkları (güvenlik: durdur + beyaz ekran): (isteğe bağlı) beyaz ekranda gösterilen ileti
- **Kural tetikleyicileri ve eylemleri** — Satır başına bir kural: ‹ne zaman› > ‹kim› | ‹ipucu türü› | ‹metin›. Ne zaman: `zone 3 [once]`, `pollwin 0` (kazanan seçenek, 0'dan başlayarak), `meter noise|motion 70` (ortalama ≥ 70). Kim: all, staff, spectators, actors, self (tetikleyen kişi), num:/id:/grp:. İpucu türü `goto`, bir senaryo adımına ada veya numaraya göre atlar. Metin {name} kullanabilir. Ayrıca `solved` (bölünmüş bir sır tahmin edildi).

## 17. Ekranlar ve düğmeler (uygulamadakiyle birebir)

- **Ses** — `ANNOUNCEMENT to all the phones` · `TALK TO THE CREW ONLY`
- **Kontrol** — `Number` · `Group` · `Couple 2` · `Uncouple` · `Auto pairs` · `Listen in` · `Mute` · `Forget` · `Log` · `Call` · `Era …` · `Neighbour listening: …` · `Click on lift: …` · `Messages between phones: …` · `Direct calls (P2P): …` · `Send cue` · `Measure noise (5 s)` · `Measure movement (5 s)` · `Voice effect for selected phones…` · `Send a file (image, video, audio) to the selected phones…` · `Show tools: chain, secret, tape, report`
- **Senaryo** — `Add step` · `GO ▶` · `⏮ Start` · `Delete` · `Export` · `Import`
- **Ayarlar (Aa menüsü)** — `TEXT SIZE` · `Keep the app alive (battery optimisation)` · `🔍 Find and join automatically` · `Find via Bluetooth` · `Find Wi‑Fi Direct` · `Make visible by Bluetooth (5 min)` · `Share invitation for spectators` · `Share invitation for actors` · `VoIP / SIP line…` · `Air links: light, sound, vibration` · `Zone beacon (this phone, speaker): …` · `OSC: lighting / sound desks, QLab…` · `Art‑Net / DMX output (lights)` · `Rules: zone, poll, crowd → cue` · `PA priority: other sounds duck while the control phone speaks` · `Hardware PTT key: on (headset button, volume up)` · `Say the secret phrase` · `Reset the hub's memory (numbers, couplings)` · `About CUPLAJ` · `Exit`
- Ayarlar ve Kontrol seçenekleri ayrıca durumlarını (açık/kapalı) gösterir.

## 18. iPhone ve iPad (iOS)

- iOS uygulaması tam bir istemcidir ve ayrıca gösteriye ev sahipliği yapabilir (Kontrol). Aynı protokolü konuşur; böylece Android ve iOS telefonlar serbestçe karışabilir.
- Derleme: `ios/` klasörünü açın (XcodeGen: `cd ios && xcodegen generate`), Xcode'da imzalama ekibinizi ayarlayın ve çalıştırın. Henüz App Store veya TestFlight sürümü yoktur.
- Dahil: aramalar ve ortak hat, ipuçları, senaryo, anketler, kurallar, ölçer, medya, genel anons, Art‑Net, MIDI, OSC, doğrudan P2P ses, SIP ağ geçidi, CUPLAJ‑AIR (ışık, ses, titreşim) ve arka plan sesi.
- iOS'ta mümkün değil (genel API yok): Bluetooth RFCOMM, Wi‑Fi Direct, sessiz SMS ve telefon araması ağ geçidi. iPhone hotspot'unu veya ortak bir Wi‑Fi kullanın; *gerçek arama* ipucu çeviriciyi açar.
- Uygulamayı ekran açıkken açık tutun ve kontrol telefonunu prize takılı bırakın. Şimdiye kadar yalnızca simülatör derlemeleri ve otomatik testler çalıştırıldı — **henüz gerçek iPhone'larda denenmedi**.

---

[← README](../README.md)
