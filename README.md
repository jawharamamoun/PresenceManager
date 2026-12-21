# PrésenceManager

Projet Android Kotlin + XML construit à partir des TP fournis dans `PresenceManager.zip`.

## Fonctionnalités intégrées
- **TP01** : écran d’accueil, logo vectoriel, bouton Commencer l’appel et informations développeur.
- **TP02** : tableau de bord en ConstraintLayout, en-tête, grille de quatre cartes et badge.
- **TP03** : navigation entre activités, appuis longs, double-clic sur le profil, dialogue d’informations et lien GitHub.
- **TP04** : barre d’actions contextuelle (CAB) et menu Pop-up.
- **TP05** : ListView avec modèle `Groupe`, adaptateur `BaseAdapter` et `ViewHolder`, dialogue au clic.
- **TP07** : couleurs, chaînes, style réutilisable, thème Material et Material Components.
- **TP08** : vue personnalisée `ProgressionView` dessinant et actualisant un anneau de progression dans Statistiques.

> Le dossier source ne contenait pas de TP06. Le TP07/08 est le dernier document fourni.

## Ouvrir dans Android Studio
1. Décompresser `PresenceManager_Android.zip`.
2. Dans Android Studio, choisir **Open** et sélectionner le dossier `PresenceManager_Android`.
3. Laisser Gradle effectuer la synchronisation, puis lancer l’application sur un émulateur.

## Configuration
- JDK : 17
- Android Gradle Plugin : 8.7.3
- Kotlin : 2.0.21
- compileSdk : 35 ; minSdk : 23
- Package : `com.jawhara.presencemanager`

## Données et valeurs à personnaliser
Les groupes et effectifs du TP05 sont des exemples pédagogiques en mémoire, sans base de données.
Le nom du développeur dans le dialogue est volontairement « À compléter ». Modifiez-le dans `MainActivity.kt` et `DashboardActivity.kt` si nécessaire.
Le lien GitHub renseigné est celui du projet fourni dans le contexte : `https://github.com/jawharamamoun/Presence_Manager`.

## Remarque
Aucune valeur métier n’est nécessairement codée dans les layouts ; les couleurs, styles et textes communs sont centralisés dans `res/values`. Les valeurs de démonstration (effectifs et progression initiale) restent des données d’exemple.
