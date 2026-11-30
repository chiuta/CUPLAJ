# CUPLAJ — Qullanıcı rehberi

[English](GUIDE.md) · [Română](GUIDE.ro.md) · [Français](GUIDE.fr.md) · [Italiano](GUIDE.it.md) · [Español](GUIDE.es.md) · [Português](GUIDE.pt.md) · [Deutsch](GUIDE.de.md) · [Magyar](GUIDE.hu.md) · [Українська](GUIDE.uk.md) · [Romani čhib](GUIDE.rmy.md) · [Türkçe](GUIDE.tr.md) · **Qırımtatarca** · [Русский](GUIDE.ru.md) · [Српски](GUIDE.sr.md) · [Slovenčina](GUIDE.sk.md) · [Български](GUIDE.bg.md) · [Hrvatski](GUIDE.hr.md) · [Ελληνικά](GUIDE.el.md) · [ייִדיש](GUIDE.yi.md) · [Čeština](GUIDE.cs.md) · [Polski](GUIDE.pl.md) · [Հայերեն](GUIDE.hy.md) · [Русиньскый язык](GUIDE.rue.md) · [Shqip](GUIDE.sq.md) · [Македонски](GUIDE.mk.md) · [Esperanto](GUIDE.eo.md) · [Latina](GUIDE.la.md)

_Versiya: 1.10.0 · Soñki yañartuv: 2026-11-26_

## 1. Körsetüvden evel

- Cümle telefonlar içün bir Wi‑Fi tarmağını yaki idare telefonınıñ hotspot'ını qullan. Router'lerde *client isolation*'nı öçür.
- APK'nı qur, mikrofon ve bildirim ruhsatlarını ber, ve ilâvenıñ **Aa** menüsünde *Keep the app alive*'nı sayla, sistema onı uyutmasın dep.
- Cümle telefonlarnı şarj et; idare batareya seviyelerini köstere ve 20 %'ten aşağıda ihtar bere.

## 2. Rollar ve nomeralar

- **Control** — merkez; er şeyni köre, cue'ler yibere, telefonlarnı bağlay. Nomera 100.
- **Actor** — PIN kerek; ekipağa yayın yapa ve er kesni çağıra. Nomeralar 201 ve yuqarı.
- **Spectator** — çağıruvlar, mesajlar ve cue'ler ala; yalıñız ekipağa söyley bile. Altı sanlı nomeralar.
- İdare er nomerani özgerte ve toplamlar (meselâ *balcony*, *cellar*) berebile.

## 3. Telefonnı qullanmaq

- **1985** — trubkanı kötür (tüyme), sesni bekle, diskni çevir; qısqa pauzadan soñ nomera özü cevirile.
- **1995** — kötür, soñra klaviaturanı qullan; defterde idare qoşqan nomeralar tizilgen.
- **2003** — nomerani yaz ve *Call*'ğa bas; mesajlar 160 işaret ile çeklengen.
- Çalğan telefonğa bildirimden cevap berile bile, qulf ekranında da.

## 4. Pratikte party line

- Control sekmesinde eki cihaznı sayla ve *Couple 2*'ge bas, yaki barlıq bos telefonlarnı çiftleştirmek içün *Auto pairs*'ke bas.
- Bir hatnı işitilmeden baqmaq içün idarede *Listen in*'ni qullan.
- Sazlamalar qomşu dinlevni, çıqırtını yaki telefonlar arası mesajlarnı öçürmege imkân bere.

## 5. Cue'ler

- Maqsadnı (er kes, temaşacılar, aktörler, saylanğan cihazlar, toplam, bir nomera), türni ve metinni sayla, soñra *Send cue*'ge bas.
- Nümuneler: `Mother;204455` bir kontakt qoşa; `1;It is nearly midnight` ekranını qaraña ve solğun metin ile qaplay; `Dr. Voss;204455;Come to the cellar` cevap berilgende söyleğen ayalet çağıruvı yapa.

## 6. Skript

- Körsetüvni maqsad, tür, metin ve gecikme ile adımlar olaraq qur. **GO** soñraki adımnı yibere; **PLAY** saylanğan adımdan qalğanını avtomatik çalıştıra.
- Skriptni JSON olaraq ihraç et ve ğayrı idare telefonında içeri al.

## 7. Muammalarnıñ çözülüvi

- *No hubs found* — aynı tarmaqnı tekşer, client isolation'nı öçür, yaki merkezniñ adresini yaz.
- *Wrong PIN / room code* — idare ikisini de başlanğıç ekranında köstere.
- *Port busy* — 8470 portını qullanğan ğayrı ilâvelerni qapat.
- *Silent calls* — mikrofon ruhsatını ve Voice sekmesindeki hoparlör tüzetkiçini tekşer.

## 8. İnternet, VoIP ve mobil tarmaq (1.1)

- **Network key** — başlanğıç ekranında *Encrypted link*'ni aç; idare bir açar (xxxx‑xxxx‑xxxx‑xxxx) köstere. Onı er ğayrı telefonda *Network key* saasına yaz. Doğru açarsız merkez bağlanuvnı ret ete. Trafik yerli tarmağıñızdan çıqqanda daima qullan.
- **İnternetten** — router'de TCP 8470 ve UDP 8472'ni idare telefonğa yönelt ve ommaviy adresni (`host` yaki `host:port`) *Hub address* saasında ber. Mobil malümatta başqa bir şey kerek degil.
- **P2P** — Control sekmesinde *Direct calls* saylavı öçürilgen / yalıñız yerli tarmaq / er yerde arasında devir ete. *Anywhere* eki telefonğa bir-birleriniñ ommaviy IP'sini bilmege imkân bere; çağıruv doğrudan olğanda idare onı baqa, sesini öçire yaki ona kire almay (kerek olğanda avtomatik röle'ge qayta).
- **SIP line** — Settings → *VoIP / SIP line…*: server, qullanıcı, parol, ihtiyariy domen ve kelgen çağıruvlar içün içki nomera (kökten 100). Tatbiq etmek içün merkezni yañıdan başlat. Ekip `0` + tışqı nomera çevire; temaşacılar tışqı çağıruv yapa almaylar. Er çağıruv 15 daqqa ile çeklengen. SIP ve RTP şifrelenmey.
- **SMS** — Settings → *SMS gateway* (SIM ve SMS ruhsatları kerek). Ekip Messages sekmesinde *SMS to a real phone number*'nı saylay; kelgen SMS'ler ekipke *SMS*'ten mesajlar olaraq körüne. Çek: daqqada 20. Operator ödevleri tatbiq ola.
- **Real call** — *real phone call* cue'si telefonnıñ çeviriciligini nomera ile aça. Android ilâvege uyalı çağıruvnı party line'ğa yönlendirmege ruhsat bermey, bunıñ içün GSM çağıruv sesi köprü yapıla bilmey; bunıñ içün SIP line qullan.

## 9. Router olmadan bağlanuv (1.2)

- **Aynı merkez, er bağ** — çağıruvlar, party line, cue'ler, şifrelev ve PIN er bağda bir türlü çalışa; yalıñız telefonnıñ merkezge yetişüv yolı özgere.
- **Hotspot, USB tethering, Ethernet** — telefonlarğa IP tarmağı bergen er bağ hiç sazlamasız çalışa; adresni qullan yaki merkezniñ tapılmasına izin ber.
- **Bluetooth** — idare telefonında merkezni *Bluetooth link: ON* ile başlat ve *Make visible by Bluetooth*'a bas. Ğayrı telefonlarda *Find via Bluetooth*'a bas ve idare telefonını (🔵) sayla. Menzil qısqa ve bir merkezge yedi telefon sığa; ses avtomatik sıqıştırıla. Eşleştirüv kerek degil; erişim yine PIN, oda kodu ve network key ile qorala.
- **Wi‑Fi Direct** — idare telefonında merkezni *Wi‑Fi Direct group: ON* ile başlat. Ğayrı telefonlarda *Find Wi‑Fi Direct*'e bas ve idare telefonını (📡) sayla; idare telefonı er telefonnı qabul etmegi sorağan ola bile. Qoşulğandan soñ merkez cedvelde peyda ola. Telefonlar adetince Wi‑Fi Direct toplamında olğanda adetiy Wi‑Fi'da qalamaylar, ve bazı modeller idare telefonınıñ ekisi de olmasını desteklemey.
- **mDNS** — merkez ayrıca özünü mDNS/DNS‑SD (🌐) ile ilân ete, bu adetiy yayını bloklağan tarmaqlarda onı tapa.
- **Qoşulmağan** — Wi‑Fi Aware (az telefon destekley) ve Google'nıñ Nearby Connections (bu trade‑free ilâve qaçınğan Google Play Services kerek ete). Bluetooth Low Energy ses içün çoq yavaş.

## 10. Plug and play (1.3)

- **İdare telefonı** — *Control*'nı sayla, soñra *Start the hub*. *Plug & play* açıq olsa (kökten) CUPLAJ Wi‑Fi / hotspot, mDNS, Bluetooth ve Wi‑Fi Aware'ni aça, ve Wi‑Fi tarmağı olmasa Wi‑Fi Direct toplamını yarata. Bir ruhsat soruvını qabul et. Settings faal bağlarnı köstere.
- **Ğayrı telefonlar, eñ oñaylısı** — idare telefonında Settings → *Share invitation for spectators* (yaki *actors*); bağlantını er hangi ilâve ile yibere. CUPLAJ qurulğan telefonda onı basqan er kes sazlana (adres, açar, PIN, oda) ve bağlana.
- **Ğayrı telefonlar, bağlantısız** — rolni sayla ve *Find and join automatically*'ge bas. CUPLAJ er bağnı bir yolda qıdıra (Wi‑Fi, mDNS, Bluetooth, Wi‑Fi Direct, Wi‑Fi Aware) ve tapqan eñ yahşı merkezge bağlana: evel yerli tarmaq, soñ Bluetooth.
- **Wi‑Fi Aware** — onı destekley telefonlar bir-birlerini router ve sazlamasız tapa. Çoq telefon desteklemey; siziñki desteklemese, hiç bir şey bozulmay.
- **Emniyet** — davetnama yalıñız temaşacı yaki aktör yapa bile, asla idare telefonı degil. Bağlantılar açarnı ve PIN'ni ihtiva ete, olarnı yalıñız davet etken adamlarğa yibere.

## 11. Küçlendirilgen + AIR (1.4)

- **Emniyetli merkez** — 6 sanlı tasadüfiy PIN, er bağlanuv içün yañı açar, avtorizatsiyasız bağlanuvlarğa ve mesaj ölçüsine çeklemeler, tekrarlanğan yañlış PIN'lerden soñ qulf, ve er davetnama bağlantısı tatbiq etilmezden evel tasdıq.
- **LUMEN (yaruq)** — idare telefonı faranı yıltıldata; ğayrı telefon arqa kamerası ile baqa. Odanı qaraña, 1–3 m, faranı kamerağa qaratıñız. Yavaş (bir qaç sekund) amma er türlü gürültü divarından keçip çalışa.
- **SONUS (ses)** — hoparlör ton kodunı çala, ultrases yaqını (çoq büyüklerge işitilmey) yaki işitilir; ğayrı telefon onı mikrofonı ile diñley. Cue'lerni ve merkez davetnamesini (adres ve PIN) taşıy.
- **TACTUS (titreşim)** — titreşim motorı qısqa ve uzun impulslar yibere; aynı yüzde yatqan ğayrı telefon olarnı akselerometri ile ögrene. Sessizlikte ve qaranlıqta çalışa, qısqa cue'ler taşıy.
- **Qullanuv** — Settings → *Air links*: kerek diñleyicilerni aç (kamera / mikrofon / akselerometr; telefon ruhsat soray), soñra idare telefonında bir yibermek tüymesine bas. Paketler network key'den qısqa avtentifikatsiya etiketi taşıy ve tekrarlana almay.

## 12. Körsetüv idaresi (1.5)

- **Ortaq an** — cue metnini `@3.5;` ile başla, onı er telefonda aynı anda şimdiden 3.5 s soñra atışlatmaq içün. Telefonlar saatlerini bağlanğanda ve er daqqada merkez ile sinhronlay; 10 s'ten çoq keçikken cue eskirgen olaraq atışlanmaz, taşlana.
- **PANIC** — cue türü *PANIC: stop everything* çalğan sesni, titreşimni, söylevni, ses effektlerini, qara ve renkli ekranlarnı, yalan çağıruvlarnı ve bekleyen vaqıtlı cue'lerni sustura. AIR üzerinde de çalışa.
- **Renk** — `#RRGGBB;seconds;pulses per second` ekranını toldura. Impulslar yaruqqa duyğun temaşacılar içün saniyede 2 ile çeklengen; ekrannıñ üstüne uzun basuv onı qapata.
- **Poll** — `question;option 1;option 2;…` temaşacılarğa ve aktörlerge soray; er telefon bir ovoz ala (özgertile bile). *End poll* neticeni idare telefonına köstere. Poll'lar skriptte adım ola bile.
- **Yetkizüv** — er cue'den soñ idare telefonı *sent to N of M phones online* köstere. **Hardware PTT** — Settings → *Hardware PTT key* ilâve ögde olğanda gürültü tüymesini ve volume‑up'nı push‑to‑talk'qa çevire.

## 13. Media, OSC, ögdelik (1.6)

- **PA priority** — idare telefonı (yaki aktör) er kesge söylegende, telefonlardaki ğayrı er ses 30 %'ke tüşe ve oñaylıqnen qayta. Settings → *PA priority* onı öçüre.
- **Media cue'ler** — idare telefonında Cue sekmesi → *Send a file…* resim, video yaki audio dosyesini saylay (8 MB'ge qadar) ve onı saylanğan telefonlarğa parçalar ile yibere; er telefon ölçü ve kontrol toplamını tekşere ve bozuq dosyeni közden qaçıra. Soñra *Image on screen*, *Video on screen* yaki *Audio clip* cue türlerini qullan (soñki dosyeni qullanmaq içün metinni bos qaldır, yaki `code;seconds`). Uzun basuv resimni yaki videoni qapata. Soñra qoşulğan telefonlarda dosye yoq: onı tekrar yibere.
- **OSC out** — Settings → *OSC*: er cue ayrıca `/cuplaj/cue <to> <kind> <text>` olaraq UDP üzerinde yaruq yaki ses stolına, QLab'ğa yaki Companion'ğa yiberile.
- **OSC in** — stol idare telefonına (kökten port 8473) `/cuplaj/<hub PIN>/go`, `/panic`, `/stop` yaki `/cue <to> <kind> <text>` yibere bile. Adresteki PIN yekâne qorav: körsetüv tarmağını hususiy tut. Saniyede eñ çoq 20 mesaj qabul etile.
- **Qoşulmağan** — iOS (yalıñız Android), program yayını, ve bar olğan toplam kanallarından çoq.

## 14. Aqıllı körsetüv (1.7)

- **Zonalar** — telefonnı odağa qoy (yaki qaramannıñ cebinde tut), Settings → *Air links* → *Zone beacon* ve 1–9 zona nomerasını köstergence bas: er 7 s'te çoq büyüklerge işitilmegen ultrases yaqını kod çala. *Listen: SONUS* açıq temaşacı telefonları qaysı zonanı işitkenini bildire; idare telefonı adlarınıñ yanında 📍 köstere. 30 s sessizlik olarnıñ çıqqanını añlata.
- **Qaideler** — idare telefonı, Settings → *Rules*, er satırda bir: `zone 3 once > self | text | Welcome, {name}`, `pollwin 1 > all | color | #00ff00;3`, `meter noise 70 > all | blackout | 1;`, `pollwin 2 > all | goto | Ending B`. *self* qaidege sebep olğan adamdır; `goto` skriptni ad yaki nomera ile adımğa atlata, boylece poll hikâyeni saylay bile.
- **Kalabalıq ölçeri** — cue sekmesinde: saylanğan telefonlarda 5 s *Measure noise* yaki *movement*. Er telefon yalıñız 0–100 sanını yibere, asla sesni. Ortaça, azamiy ve nasıl çoq cevap berilgenini köresiñiz, ve qaideler buña reaksiya bere bile.
- **Ses effektleri** — idare cedvelinde telefonlarnı sayla, *Voice effect…*: robot, eski radio, aks-seda, tereñ, yüksek, lo‑fi. Effekt yibermezden evel o telefonda tatbiq etile, bunıñ içün onı işitken er kes aynı sesni işite.
- **Altyazılar ve tiller** — cue türü *Caption* büyük altyazı köstere; er hangi metin cue'si `en=Hello|ro=Salut|fr=Bonjour` taşıy bile, ve er telefon öz tilini qullana (soñra İngilizce, soñra birinci). `{name}` ve `{number}` alğan telefonnıñ öz adına ve nomerasına aylana.

## 15. Sahne vasıtaları (1.8)

- **Yaruq ve musiqi** — cue türleri *dmx* (`0;1=255,2-4=128;2000` = universe 0, kanal 1 tam, kanallar 2–4 yarım, 2 s fade) ve *midi* (`note 60 127`, `cc 7 100`, `pc 5`, `mmc play`) idare telefonında çalışa: Settings → *Art‑Net / DMX output* Art‑Net'ni (UDP 6454) aynı Wi‑Fi'daki nodağa yaki stolğa yibere; MIDI tapılğan ilk USB/Bluetooth MIDI cihazğa bara.
- **Dalğa** — cue metnini `~150;` ile başla (er hangi `@3;`'ten soñ) ve merkez onı telefonlarğa nomera sırasında bir-birinden soñ, 150 ms ara ile yibere: odada bir dalğa.
- **Pıçırdav oyunı** — *Show tools → Whispering game*: mesajnı ve telefon nomeralarını sırası ile yaz; er adam aldındaki adamnıñ ötkergenini köre, özgerte bile ve ötkere. İdare telefonı aslını ve er burmalanuvnı ala.
- **Böligen sır** — cümle telefonlarğa söz-söz bölüne; cümlesini birinci söylegen (Settings → *Say the secret phrase*) onı çöze; idare telefonına kim olğanı bildirile, ve qaide tetigi `solved` bir cue yaqa bile (meselâ qapı açıla).
- **Ruh lentası** — bir telefonnıñ mikrofonını merkezde 60 s'ge qadar yaz ve soñra er hangi toplamğa, hiç yerden kelgen ses olaraq çal (saqlanğan çeşme 253).
- **Zal yaruqları** — cue türü *house*: er şeyni toqtata (PANIC kibi), titreşe, aq ekran ve sakin mesaj köstere. **Morse** — cue türü *morse* metinni Morse kodu ile titreştire.
- **Rapor** — *Show tools → Report*: toplamlar, telefon başına çağıruvlar/mesajlar/zona kirüvleri/batareya ve tam vaqıt çizgisi bilen Markdown dosyesi, er hangi ilâve ile paylaşıla.
- **Çeklemeler ve emniyet (1.8)** — dalğa asla 20 s'ten uzun sürmey (büyük odalar içün adım kiçile; bir anda eñ çoq 4 dalğa); 90 s içinde cevap bermegen pıçırdav oyunı telefonı atlana; böligen sır eñ az 2 söz ve 4 Latin arif yaki rakamlı cümle talap ete (tahmin tekşerüvi registrni, aksentlerni ve noqtalama işaretlerini közden qaçıra); bir anda bir ruh lentası oynatuvı; Morse 45 s'te kesile; Art‑Net birinci *dmx* cue'ge qadar bir şey yibermey (bunıñ içün aç olmaqnen yaruq sistemasını qaraña ete bilmey) ve 8 universege qadar saqlay; *dmx* ve *midi* yalıñız idare telefonında (orada cue'ler ve skriptler), qaide areketleri olaraq degil çalışa.

## 16. Cue ihtisası (cümle türler)

- **Prefikslar** — `@3.5;` cue'ni 3.5 s soñra er telefonda aynı anda atışlay; `~150;` (`@…;`'ten soñ) onı telefonlarğa bir-birinden soñ, 150 ms ara ile yibere; `en=Hello|ro=Salut` er telefonnıñ tilini saylay; `{name}` ve `{number}` er telefonda almaştırıla.
- **`text`** — Ekranda metin: Tam ekranda köstergen metin
- **`vibrate`** — Titreşim: ms ile devamlılıq (meselâ 800)
- **`ring`** — Zil: (metin kerek degil)
- **`flash`** — Yıltırav: ms ile devamlılıq (meselâ 1500)
- **`speaker`** — Hoparlör: 1 = açıq, 0 = qapalı
- **`contact`** — Kontakt qoşmaq: Ad;nomera (meselâ Mother;204455)
- **`era`** — Devir özgertüv: 1985, 1995, 2003, 2025, 2045 yaki 2080 (yaki cedvel: 1985,2080;4000)
- **`say`** — Söylengen ses: Söylenecek metin
- **`sound`** — Ses effekti: bell, siren, knock, static
- **`blackout`** — Qara ekran: 1;metin yaki 0
- **`fakecall`** — Ayalet çağıruvı: Ad;nomera;söylengen sözler
- **`realcall`** — Aqiqiy telefon çağıruvı (çeviriciligini aça): Çevirilecek nomera, meselâ +40721000111
- **`panic`** — PANIC: er şeyni toqtat: (metin yoq)
- **`color`** — Tam ekran renk: #RRGGBB;sekund;saniyedeki impuls (azamiy 2)
- **`poll`** — Poll (temaşacı ovozı): sual;variant 1;variant 2;… (2–6 variant)
- **`pollend`** — Poll'nı bitir ve neticeni köster: (metin yoq)
- **`image`** — Ekranda resim: dosye kodu;sekund (evel dosyeni yibere; bos = soñki dosye)
- **`video`** — Ekranda video: dosye kodu;sekund (evel dosyeni yibere; bos = soñki dosye)
- **`clip`** — Audio parça: dosye kodu;sekund (evel dosyeni yibere; bos = soñki dosye)
- **`caption`** — Altyazı (ekranda subtitr): metin, yaki en=Hello|ro=Salut|fr=Bonjour (er telefon öz tilini köstere; {name} = telefonnıñ adı)
- **`dmx`** — Yaruq: Art‑Net/DMX (Regie telefonı): universe;kanal=deñer,aralıq=deñer;fade ms — meselâ 0;1=255,2-4=128;2000
- **`midi`** — MIDI çıqışı (Regie telefonı): note 60 127 [ch] · off 60 [ch] · cc 7 100 [ch] · pc 5 [ch] · mmc play|stop|record
- **`morse`** — Titreşim ile Morse kodu: yazılacaq metin (arifler ve rakamlar; ~ 60 işaret)
- **`house`** — Zal yaruqları (emniyet: toqta + aq ekran): (ihtiyariy) aq ekranda köstergen mesaj
- **Qaide tetikleri ve areketleri** — Satırda bir qaide: ‹when› > ‹who› | ‹cue kind› | ‹text›. When: `zone 3 [once]`, `pollwin 0` (ğalip variant, 0'dan), `meter noise|motion 70` (ortaça ≥ 70). Who: all, staff, spectators, actors, self (sebep olğan), num:/id:/grp:. Cue türü `goto` skriptni ad yaki nomera ile adımğa atlata. Metin {name} qullana bile. Ayrıca `solved` (böligen sır tahmin etildi).

## 17. Ekranlar ve tüymeler (ilâvedeki kibi)

- **Voice** — `ANNOUNCEMENT to all the phones` · `TALK TO THE CREW ONLY`
- **Control** — `Number` · `Group` · `Couple 2` · `Uncouple` · `Auto pairs` · `Listen in` · `Mute` · `Forget` · `Log` · `Call` · `Era …` · `Neighbour listening: …` · `Click on lift: …` · `Messages between phones: …` · `Direct calls (P2P): …` · `Send cue` · `Measure noise (5 s)` · `Measure movement (5 s)` · `Voice effect for selected phones…` · `Send a file (image, video, audio) to the selected phones…` · `Show tools: chain, secret, tape, report`
- **Script** — `Add step` · `GO ▶` · `⏮ Start` · `Delete` · `Export` · `Import`
- **Settings (Aa menu)** — `TEXT SIZE` · `Keep the app alive (battery optimisation)` · `🔍 Find and join automatically` · `Find via Bluetooth` · `Find Wi‑Fi Direct` · `Make visible by Bluetooth (5 min)` · `Share invitation for spectators` · `Share invitation for actors` · `VoIP / SIP line…` · `Air links: light, sound, vibration` · `Zone beacon (this phone, speaker): …` · `OSC: lighting / sound desks, QLab…` · `Art‑Net / DMX output (lights)` · `Rules: zone, poll, crowd → cue` · `PA priority: other sounds duck while the control phone speaks` · `Hardware PTT key: on (headset button, volume up)` · `Say the secret phrase` · `Reset the hub's memory (numbers, couplings)` · `About CUPLAJ` · `Exit`
- Settings ve Control saylavları ayrıca öz alını (açıq/qapalı) köstere.

## 18. iPhone ve iPad (iOS)

- iOS ilâvesi tam müşteridir ve körsetüvni de idare ete bile (Control). O aynı protokolni qullana, bunıñ içün Android ve iOS telefonlar serbest qarışa.
- Yığım: `ios/`'ni aç (XcodeGen: `cd ios && xcodegen generate`), Xcode'da imzalav taqımıñıznı sazla ve çalıştır. App Store yaki TestFlight yığımı daha yoq.
- Qoşulğan: çağıruvlar ve party line, cue'ler, skript, poll'lar, qaideler, ölçer, media, ommaviy anons, Art‑Net, MIDI, OSC, doğrudan P2P ses, SIP gateway, CUPLAJ‑AIR (yaruq, ses, titreşim) ve arqa plan ses.
- iOS'ta mümkün degil (ommaviy API yoq): Bluetooth RFCOMM, Wi‑Fi Direct, sessiz SMS ve telefon‑çağıruv gateway'i. iPhone hotspot'nı yaki ortaq Wi‑Fi'nı qullan; *real call* cue'si çeviriciligini aça.
- İlâveni ekran açıq ve idare telefonı şarjğa tutulğan alda aç tut. Şimdiki vaqıtqa qadar yalıñız simulyator yığımları ve avtomatik sınavlar çalıştırıldı — **aqiqiy iPhone'larda daha sınalmağan**.

---

[← README](../README.md)
