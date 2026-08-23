# Poivron Rouge — Gestion Stock

Application Android native (Kotlin) de gestion pour le restaurant/pâtisserie
**Poivron Rouge** : comptes utilisateurs, produits, livraisons et commandes,
avec une vraie base de données SQLite persistante.

## Identifiants par défaut

| Champ | Valeur |
|---|---|
| Email | `admin@gmail.com` |
| Mot de passe | `1234` |

Ce compte (`Super Admin`) est créé automatiquement au premier lancement de
l'application (voir [`AppDatabase.kt`](app/src/main/java/com/example/gestionstockpoivronrouge/AppDatabase.kt)).

## Stack technique

- Kotlin, Activities XML (pas de Jetpack Compose)
- `SQLiteOpenHelper` natif Android pour la persistance — base de données
  réelle sur disque, survit aux redémarrages de l'app
- `ListView` + `ArrayAdapter` pour l'affichage des listes
- Build Gradle (AGP 8.8.0, Kotlin 2.0.0), `compileSdk`/`targetSdk` 35,
  `minSdk` 26 (Android 8.0+)

## Fonctionnalités

- **Connexion** — compte admin auto-provisionné au premier lancement.
- **Gestion Compte** — liste des comptes, détail d'un compte, création
  d'un nouveau compte (Admin/Manager), toutes les données persistées en
  base SQLite.
- **Produits** — liste et ajout (nom, quantité, prix unitaire).
- **Livraisons** — liste et ajout (produit, quantité, destination, date).
- **Commandes** — liste et ajout (client, produit, quantité, date).

Les modules Produits/Livraisons/Commandes partagent un même écran
générique ([`StockListActivity.kt`](app/src/main/java/com/example/gestionstockpoivronrouge/StockListActivity.kt) /
[`AjoutStockActivity.kt`](app/src/main/java/com/example/gestionstockpoivronrouge/AjoutStockActivity.kt))
qui adapte ses champs selon le module.

## Prérequis

- Android Studio (Ladybug ou plus récent) ou JDK 17+ avec Android SDK
  (`compileSdk`/`platform` 35, `build-tools` 35.0.0)
- Un appareil ou émulateur Android 8.0+ (API 26+)

## Build

Depuis Android Studio : ouvrir le projet et lancer **Run**.

En ligne de commande :

```bash
./gradlew assembleDebug
```

Génère `app/build/outputs/apk/debug/app-debug.apk`.

## Structure du projet

```
app/src/main/java/com/example/gestionstockpoivronrouge/
├── MainActivity.kt            # Écran de connexion
├── HomeActivity.kt            # Accueil (4 modules)
├── AppDatabase.kt             # SQLiteOpenHelper + DAOs (Compte/Produit/Livraison/Commande)
├── Entities.kt                # Classes de données des tables
├── AppData.kt                 # Cache en mémoire partagé entre écrans
├── GestionStockApp.kt         # Application, initialise la base au démarrage
├── Gestion_activity.kt        # Liste des comptes
├── ajoutCompte_Activity.kt    # Formulaire d'ajout de compte
├── DetailCompte_Activity.kt   # Détail d'un compte
├── StockListActivity.kt       # Écran liste générique (Produit/Livraison/Commande)
├── AjoutStockActivity.kt      # Formulaire d'ajout générique
├── GestionAdapter.kt          # Adapter de la liste des comptes
└── StockAdapter.kt            # Adapter de la liste générique
```

## Limites connues

- Pas de hachage des mots de passe (stockage en clair, projet local/démo).
- Pas de tests automatisés.
- Les listes Produits/Livraisons/Commandes n'ont pour l'instant que la
  création (pas de modification/suppression).
