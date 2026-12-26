# CUPLAJ

[English](README.md) · [Română](README.ro.md) · **Français** · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md)

<p align="center"><img src="docs/logo.svg" width="160" alt="CUPLAJ"></p>

> **Téléphonie à ligne partagée pour le théâtre immersif**

_Version : 1.15.0 · Dernière mise à jour : 2026-12-26_

CUPLAJ transforme une flotte de téléphones Android ordinaires en central téléphonique privé pour le théâtre immersif. Organisateurs et acteurs parlent aux spectateurs (et entre eux) via le Wi‑Fi local du lieu — sans cloud, sans compte, sans publicité. Sa fonction phare est le *cuplaj* : la **ligne partagée** des téléphones fixes des années 1980 jusqu'à environ 2006, où deux abonnés se partageaient une même ligne, sonnaient avec des cadences différentes et pouvaient s'entendre l'un l'autre.

**[Télécharger l'APK](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0.apk) · [Télécharger pour iPhone/iPad (.ipa)](https://github.com/chiuta/CUPLAJ/releases/download/v1.10.0/CUPLAJ-1.10.0-ios-unsigned.ipa) · [Toutes les versions](https://github.com/chiuta/CUPLAJ/releases)**

## Fonctionnalités

- **Six époques de téléphone** — 1985 cadran, 1995 touches, 2003 mobile (SMS 160), 2025 smartphone, 2045 objets portés (appels murmurés, secouer pour répondre), 2080 esprit partagé (sans clavier). La régie change l'époque en direct, ou lance un *voyage dans le temps* qui les parcourt toutes.
- **Ligne partagée (cuplaj)** — deux téléphones se partagent une ligne ; un appel à l'un fait sonner les deux avec la cadence de l'abonné appelé ; le voisin qui décroche le premier prend l'appel ; décrocher pendant la conversation du voisin permet d'écouter, voire d'intervenir.
- **Aucune infrastructure** — un téléphone (la régie) est le hub. Les autres le rejoignent par Wi‑Fi ou par son point d'accès ; les hubs sont détectés automatiquement ; code de salle et PIN facultatifs.
- **Voix** — vrais appels (8 kHz), annonce push‑to‑talk depuis la régie, canal coulisses pour l'équipe.
- **Indices** — texte plein écran, vibration, sonnerie, flash, haut‑parleur, changement d'époque, nouveau contact, voix parlée (synthèse locale), effets sonores, écran noir, appel fantôme.
- **Scénario** — liste d'indices avec GO et PLAY (minuté), réorganisation, import/export JSON.
- **Outils de régie** — numéros, groupes, couplage/découplage, paires automatiques, écoute discrète, muet, oubli, niveaux de batterie, journal, état conservé après redémarrage, limitation de débit.
- **8 langues et accessibilité** — anglais, roumain, français, italien, espagnol, portugais, allemand, hongrois ; taille de texte réglable ; réponse depuis l'écran verrouillé ; fonctionne en arrière‑plan.
- **Internet et données mobiles (1.1)** — connexion par `hôte` ou `hôte:port` ; clé réseau AES‑128‑GCM facultative ; compression G.711 automatique hors réseau local ; keepalive.
- **Appels directs P2P (1.1)** — l'audio circule de téléphone à téléphone en UDP avec traversée de NAT, avec repli sur le relais du hub ; la régie peut le désactiver, le limiter au réseau local (défaut) ou l'ouvrir partout.
- **Passerelle VoIP / SIP (1.1)** — le téléphone de la régie s'enregistre chez un opérateur SIP ou un PBX ; l'équipe compose `0`+numéro pour sortir, les appels SIP entrants sonnent à un numéro interne.
- **Réseau mobile (1.1)** — passerelle SMS via la SIM du téléphone de la régie (envoi et réception), cue *appel réel* qui ouvre le numéroteur, indicateur Wi‑Fi / mobile.
- **Davantage de modes de connexion (1.2)** — Bluetooth (sans routeur, environ 7 téléphones), Wi‑Fi Direct (le téléphone de la régie crée son propre réseau Wi‑Fi) et découverte mDNS, en plus du Wi‑Fi, du point d'accès, du partage USB, de l'Ethernet et des données mobiles.
- **Plug and play (1.3)** — le téléphone de la régie ouvre seul toutes les liaisons utiles ; les autres touchent *Trouver et rejoindre automatiquement* ou un lien d'invitation. Ajoute Wi‑Fi Aware.
- **Durci et sans réseau (1.4)** — audit face à un public hostile avec corrections, et CUPLAJ‑AIR : trois protocoles originaux qui transportent indices et invitations sans aucun réseau (lampe → caméra, haut‑parleur → micro, vibration → accéléromètre).
- **Régie de spectacle (1.5)** — indices déclenchés au même instant, indice PANIQUE, couleur plein écran, sondages du public, confirmation de livraison et touche PTT matérielle. Comparé à Unity Intercom, Zello, Augmented Theatre, QLab/SOLOstudio et Livecube dans `docs/COMPARISON.md`.
- **Tout ce que la comparaison montrait et qui tient dans une appli Android hors ligne (1.6)** — priorité PA (ducking), OSC en entrée et sortie pour pupitres lumière et son, et indices image, vidéo et clip audio envoyés via le hub.
- **Spectacle intelligent (1.7)** — zones qui suivent le public par le son, règles (« quand quelqu'un entre en zone 3, envoyez‑lui… »), compteur de public, effets de voix, sous‑titres, texte multilingue et personnalisé, ramification de l'histoire.
- **Outils de scène (1.8)** — lumières Art‑Net/DMX, MIDI, vague de signaux, téléphone arabe, secret fragmenté, magnétophone fantôme, signal de sécurité (lumière de salle), Morse par vibrations, rapport de fin de spectacle.
- **iPhone et iPad** — client complet et hôte (régie) en Swift, même protocole qu'Android : les deux se mélangent librement dans un même spectacle ; compilation depuis les sources avec Xcode (`ios/`).
- **Outils de ligne (1.11)** — « toutes les lignes sont occupées », grésillements, appel coupé, léger clic quand la régie écoute ; le voisin de ligne peut taper sur le crochet pour demander la ligne ; le « faux numéro » relie deux inconnus ; à la fin chacun reçoit sa facture téléphonique et peut laisser une bouteille à la mer pour le public suivant. Depuis la 1.12 : téléphone à jetons (les appels coûtent des jetons gagnés en votant et en explorant), services automatiques sur numéros courts comme l'horloge parlante, lignes croisées et écrans qui suivent le bruit de la salle. Depuis la 1.13 : orchestre de sonneries (une mélodie répartie sur les téléphones) et appels à travers le temps (des abonnés de deux époques s'entendent à travers le bruit de la ligne). Depuis la 1.14 : standard à fiches façon 1935 (une opératrice relie les appels), prises téléphoniques (puce NFC ou QR qui appelle un numéro), salle fantôme de téléphones simulés pour répéter, et messages lus à voix haute.

## Démarrage rapide

1. Récupérez l'APK dans l'onglet *Actions* (artefact `CUPLAJ-apk`) ou la page *Releases* et installez‑le sur chaque téléphone.
2. Sur le téléphone de la régie, activez le point d'accès (ou mettez tous les téléphones sur le même Wi‑Fi).
3. Sur le téléphone de la régie, choisissez **Régie** → *Démarrer le hub*. Notez le PIN des acteurs et, si besoin, un code de salle.
4. Sur les autres, choisissez **Spectateur** ou **Acteur**, sélectionnez le hub dans la liste (ou saisissez son adresse) et connectez‑vous.
5. Chaque téléphone reçoit un numéro (régie 100, acteurs 201…, spectateurs 6 chiffres). Décrochez et appelez.

> Android peut avertir pour les applications installées hors de Google Play (Play Protect) : touchez Plus de détails, puis Installer quand même. Les mises à jour ne fonctionnent qu'entre versions signées avec la même clé.

### Démarrage rapide sur iPhone et iPad

1. Téléchargez `CUPLAJ-<version>-ios-unsigned.ipa` depuis la page *Releases*. Il n'est pas signé : iOS ne l'ouvre pas directement.
2. Installez‑le avec **AltStore** ou **Sideloadly** via votre identifiant Apple (un compte gratuit dure 7 jours et permet 3 apps ; réinstallez à l'expiration), ou compilez‑le : ouvrez `ios/` dans Xcode (`xcodegen generate`), choisissez votre équipe et lancez.
3. Sous iOS 16 et suivants, activez *Réglages → Confidentialité et sécurité → Mode développeur* et redémarrez. Si iOS signale un développeur non approuvé, approuvez‑le dans *Réglages → Général → VPN et gestion de l'appareil*.
4. Au premier lancement, autorisez **Réseau local** (pour trouver le hub), **Micro** (appels) et **Notifications** (alertes d'appel). N'autorisez la caméra que pour les signaux lumineux.
5. Rejoignez le même Wi‑Fi que le téléphone de régie, ou son point d'accès. Un iPhone peut aussi être la régie : activez *Partage de connexion*, choisissez **Régie** → *Démarrer le hub* et faites rejoindre les autres.
6. Choisissez le hub dans la liste (ou saisissez son adresse) et connectez‑vous. Gardez l'app ouverte, écran allumé (*Luminosité et affichage → Verrouillage auto → Jamais* pendant le spectacle) ; le téléphone de régie reste branché.
7. Indisponibles sur iOS : liaison Bluetooth, Wi‑Fi Direct et passerelle silencieuse de SMS et d'appels. L'app iPhone n'a pas encore été essayée sur de vrais téléphones.

## Les six époques

- **1985 · cadran** — un vrai cadran qu'on tourne ; les impulsions s'entendent ; deux longues sonneries.
- **1995 · touches** — tonalités DTMF, carnet de numéros, messages de bipeur.
- **2003 · mobile** — noms dans le répertoire, identification de l'appelant, SMS limités à 160 caractères.
- **2025 · smartphone** — les personnes d'abord : touchez un contact récent pour appeler ; look sombre moderne ; chat jusqu'à 500 caractères ; une sonnerie douce de marimba.
- **2045 · objets portés** — pas de clavier, on appelle en choisissant un nom ; la sonnerie est un tic-tac à peine audible ; secouez le téléphone ou touchez l'écran pour répondre ou raccrocher ; messages murmurés jusqu'à 200 caractères.
- **2080 · esprit partagé** — pas de combiné : on s'accorde à un esprit à portée ; un son qui enfle lentement au lieu d'une sonnerie ; pensées de 60 caractères au plus.

## Comment fonctionne la ligne partagée

<p align="center"><img src="docs/partyline.svg" width="620" alt="party line"></p>

1. Deux téléphones sont *couplés* par la régie (ou automatiquement par paires). Ils partagent la ligne N, positions 1 et 2.
2. Un appel à l'abonné 1 fait sonner les deux ; l'abonné 1 entend la cadence de son numéro (une longue sonnerie), l'abonné 2 celle du sien (deux courtes).
3. Celui qui décroche prend l'appel ; l'autre téléphone cesse de sonner.
4. Tant que la ligne est utilisée, le voisin qui décroche entend la conversation et les interlocuteurs entendent un léger clic.
5. Un auditeur peut *intervenir* et parler ; un appel vers un téléphone couplé dont la ligne est occupée reçoit la tonalité d'occupation.
6. La régie peut surveiller n'importe quelle ligne discrètement (sans clic).

## Documentation

- [Guide d'utilisation](docs/GUIDE.fr.md)
- [Protocole](docs/PROTOCOL.md) *(English)*
- [Audit adversarial](docs/AUDIT.md) *(English)*
- [Journal des modifications](CHANGELOG.md) *(English)*
- [Revue honnête et comparaison](docs/REVIEW.md) *(English)*
- [Site de présentation](https://chiuta.github.io/CUPLAJ/)

## État réel

La logique du hub (appels, ligne partagée, permissions, limites, persistance) est couverte par plus de 250 vérifications automatiques exécutées sur une JVM. L'interface Android et le chemin audio ont passé le contrôle de types face au SDK Android 14 mais **n'ont pas encore été testés sur de vrais appareils** ; l'APK est construit par GitHub Actions. Testez avec quelques téléphones avant un spectacle. Le trafic du réseau local n'est pas chiffré (le PIN et le code de salle écartent les curieux de bonne foi, ce n'est pas de la cryptographie). Le réseau de la version 1.1 (chiffrement, P2P, SIP, SMS) est couvert par des tests du hub contre un serveur SIP simulé, mais **n'a pas** été essayé sur de vrais opérateurs, NAT ou cartes SIM. Les liaisons Bluetooth, Wi‑Fi Direct et mDNS (1.2) partagent la même couche de transport, testée sur JVM avec des canaux simulés, mais **n'ont pas** été essayées sur de vrais appareils ; le comportement varie selon les fabricants. Le plug and play (connexion auto, invitations, Wi‑Fi Aware, 1.3) **n'a pas** été testé sur appareils ; le format des invitations est couvert par des tests JVM. Les corrections de l'audit 1.4 et les codecs AIR sont couverts par des tests JVM (bruit simulé, dérive d'horloge, mauvaise clé, interférence) ; le code de la lampe, caméra, micro, haut‑parleur, moteur et accéléromètre **n'est pas** testé sur de vrais téléphones, et la portée et la vitesse réelles différeront. Les fonctions 1.5 sont couvertes par des tests JVM (estimation d'horloge, délais, règles du sondage, limites photosensibles) ; les surimpressions d'écran, le bouton du casque et la précision réelle de l'horloge **ne sont pas** testés sur appareils. Les fonctions 1.6 sont couvertes par des tests JVM (courbe de ducking, fuzzing et inondation OSC, intégrité des transferts et sûreté des chemins, relais du hub) ; la lecture des images, vidéos et clips, le sélecteur de fichiers et les boîtes de réglages **ne sont pas** testés sur appareils. Zones, règles, compteur, effets de voix et langues sont couverts par des tests JVM (moteur de règles, règles du hub, agrégation du compteur, filtres de voix mesurés en fréquence) ; les vraies balises sonores en intérieur, les mesures micro et accéléromètre et la qualité de voix sur téléphones **ne sont pas** testées sur appareils. Une balise enregistrée peut être rejouée une fois par numéro de séquence : les zones servent à l'ambiance, pas à la sécurité. Paquets Art‑Net, fondus DMX, messages MIDI, motifs Morse, rapport et logique du hub (vague, téléphone arabe, secret, rapport) sont couverts par des tests JVM ; le magnétophone fantôme, les vraies consoles et appareils MIDI et tout ce qui touche de vrais téléphones ne sont pas testés. **iOS :** le cœur Swift est testé sur macOS en CI et l'application se compile pour le simulateur, mais elle **n'a pas été essayée sur de vrais iPhone ni avec un vrai fournisseur SIP**.

## Compilation

Nécessite JDK 17. `./gradlew assembleRelease` produit `app/build/outputs/apk/release/app-release.apk`. **Signature :** la compilation signe avec votre propre keystore si les variables `CUPLAJ_KEYSTORE`, `CUPLAJ_KEYSTORE_PASSWORD`, `CUPLAJ_KEY_ALIAS` et `CUPLAJ_KEY_PASSWORD` sont définies (le workflow de release les lit dans les secrets du dépôt, `CUPLAJ_KEYSTORE_BASE64` etc.). **Sans elles, il revient à la clé de débogage Android, publique** : l'APK s'installe, mais Play Protect avertit, il ne convient pas à une boutique et les mises à jour ne passent pas entre builds signés avec des clés différentes. Savoir si un APK publié a été signé avec la clé de release ou de débogage est **non vérifié** ; contrôlez avec `apksigner verify --print-certs`. Pour signer correctement, créez votre propre keystore (`keytool -genkeypair`, gardé privé et sauvegardé) ou utilisez le kit PECETE (https://github.com/chiuta/PECETE) et définissez les secrets du dépôt. Tests unitaires : `./gradlew test`. Le workflow de `.github/workflows` fait les deux, avec des outils Node ≥ 24 sur Ubuntu 26.04.

## Confidentialité

Aucune statistique, aucun serveur, aucun compte. Le son et les messages ne circulent que dans votre réseau local, entre les téléphones et le hub. Le hub conserve numéros, groupes et couplages sur le téléphone de la régie pour qu'un redémarrage ne les perde pas. L’application Android peut aussi chercher une nouvelle version, uniquement quand vous touchez le bouton dans « À propos » : elle demande à api.github.com la liste des versions (GitHub voit votre adresse IP) et ne télécharge rien.

## Soutenir le projet

CUPLAJ est gratuit et trade‑free. S'il aide votre spectacle, vous pouvez offrir un café à l'auteur : <https://buymeacoffee.com/echo.of.the.strings>.

## Licence

Apache-2.0 © Alexandru‑Ionuț Chiuță (Alexio).
