# CUPLAJ — Kit théâtre : liste de contrôle Wi‑Fi et batterie

[English](KIT.md) · [Română](KIT.ro.md) · [Français](KIT.fr.md) · [Italiano](KIT.it.md) · [Español](KIT.es.md) · [Português](KIT.pt.md) · [Deutsch](KIT.de.md) · [Magyar](KIT.hu.md)

_Version: 1.10.0 · 2026-11-29_

Une liste de contrôle imprimable pour utiliser CUPLAJ dans un spectacle. Elle ne répète que ce que documentent l'app et son guide. CUPLAJ **n'a pas encore été testé sur des appareils réels** (voir le README) : répétez avec vos propres téléphones avant le public.

## Des semaines avant

- [ ] Répétez avec de vrais téléphones. La revue recommande un premier test avec 10 à 20 téléphones sur un point d'accès, puis sur un routeur, en notant latence, appels perdus et batterie (`docs/REVIEW.md`).
- [ ] Fixez les rôles : un téléphone **Régie** (numéro 100), des **acteurs** (201 et plus, ils ont besoin du PIN) et des **spectateurs** (numéros à six chiffres).
- [ ] Construisez le conducteur (liste de tops) et exportez-le en JSON comme copie de secours.
- [ ] Choisissez le petit ensemble de tops que vous utiliserez vraiment.

## Wi‑Fi et liaisons

- [ ] Utilisez un seul réseau Wi‑Fi pour tous les téléphones, ou le point d'accès du téléphone de régie.
- [ ] Sur un routeur, désactivez l'*isolation des clients*, sinon les téléphones ne se voient pas.
- [ ] Liaison Bluetooth : courte portée et environ 7 téléphones par hub. Pour plus, utilisez le Wi‑Fi ou le point d'accès.
- [ ] Définissez un PIN (et, si vous voulez, un code de salle) sur le hub. Ils écartent les curieux honnêtes ; ce n'est pas de la cryptographie.
- [ ] iPhone en régie : activez le *Partage de connexion* ; Bluetooth, Wi‑Fi Direct et la passerelle silencieuse SMS/appels n'existent pas sur iOS.

## Téléphones et batterie

- [ ] Chargez chaque téléphone. La régie affiche les niveaux de batterie et avertit sous 20 % ; gardez le téléphone de régie branché.
- [ ] Android : installez l'APK, accordez les permissions micro et notifications, puis dans le menu **Aa** choisissez *Garder l'app active* (optimisation de la batterie).
- [ ] Android peut avertir pour les apps installées hors Google Play (Play Protect) : *Plus de détails*, puis *Installer quand même*.
- [ ] iPhone/iPad : autorisez Réseau local, Micro et Notifications ; gardez l'app ouverte, écran allumé (*Verrouillage auto : Jamais*) ; sur iOS 16+ activez le mode développeur.

## Avant l'ouverture des portes

- [ ] Sur le téléphone de régie, choisissez **Régie**, puis *Démarrer le hub* ; notez le PIN.
- [ ] Connectez chaque téléphone (*Trouver et rejoindre automatiquement*, ou un lien d'invitation) et vérifiez qu'il apparaît en régie avec un numéro et un niveau de batterie.
- [ ] Envoyez un appel d'essai et un top d'essai à chaque groupe (par exemple *balcon*, *cave*).
- [ ] Essayez une fois le top PANIC et le top de sécurité « lumières de salle », pour que l'équipe sache ce qu'ils font.

## Après le spectacle

- [ ] *Outils du spectacle → Rapport* enregistre un fichier Markdown avec totaux, appels, messages, entrées en zone et batterie par téléphone, plus la chronologie.
- [ ] Pour le prochain spectacle, utilisez *Réinitialiser la mémoire du hub* dans le menu **Aa** si numéros et couplages doivent repartir de zéro.

Documenté dans le [guide d'utilisation](GUIDE.fr.md) ; les limites des preuves sont indiquées dans le README.
