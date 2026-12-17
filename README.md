# Rick & Morty API

L'application Kotlin utilise l'API de Rick and Morty et représente une liste des personnages de l'univers de la série. Chaque personnage possède plusieurs attributs (notamment un lieu de résidence).

## Sommaire

1. [Présentation](#présentation)
2. [Architecture](#architecture)
3. [Mes choix pour les épreuves](#mes-choix-pour-les-épreuves)
4. [Lancer le projet](#lancer-le-projet)

## Présentation

### Les écrans

- **Liste des personnages** : Il y est affiché la liste des personnages de l'univers de Rick et Morty. Quand on clique sur un personnage, on arrive sur son détail.
- **Détail d'un personnage** : Il y est affiché l'avatar et le nom du personnage, ainsi qu'une card avec le nom et le type de son lieu de résidence. Quand on clique sur cette card, une vibration est émise et on est redirigé vers le détail du lieu.
- **Détail d'une location** : Il y est affiché le nom et le type du lieu, ainsi que la liste de tous les personnages qui y résident.

## Architecture

L'architecture en couche, en Clean Architecture, permet une meilleure maintenabilité de l'application, une plus grande facilité de pouvoir y développer des fonctionnalités dans l'application.

### Les couches

| Couche | Dossier | Rôle |
|---|---|---|
| Domain | `domain/` | Le Domain correspond aux règles métiers de l'application. Il ne dépend d'aucune couche. |
| Data | `data/` | La couche Data correspond aux appels API, à la base de données, aux DTO. Elle dépend du Domain.|
| Presentation | `presentation/` | La couche Presentation contient les intentions de navigation : des interfaces comme showLocationDetails ou goBack. Les ViewModels les utilisent sans connaître le router. |
| UI | `ui/` | C'est ici que l'on retrouve tous les Screens, les ViewModels et le router de navigation. La couche UI dépend du Domain et de Presentation. |
| DI | `di/` | Il s'agit de l'injection de dépendances entre les différentes couches, avec Koin. |
| Managers | `managers/` | Les managers correspondent à l'endroit où on utilise les capacités natives de l'appareil (la vibration par exemple). |

### L'arborescence

```
app/src/main/java/org/mathieu/cleanrmapi/
├── data/
│   ├── extensions/
│   ├── local/
│   │   └── objects/
│   ├── remote/
│   │   └── responses/
│   └── repositories/
├── di/
├── domain/
│   ├── models/
│   │   ├── character/
│   │   └── location/
│   └── repositories/
├── managers/
│   └── extensions/
├── presentation/
│   └── navigation/
└── ui/
    ├── core/
    │   ├── composables/
    │   └── theme/
    ├── navigation/
    │   └── impl/
    └── screens/
        ├── characters/
        ├── characterdetails/
        └── locationdetails/
```

## Mes choix pour les épreuves

### Épreuve 1 : LocationPreview et CharacterPreview

Il a été choisi de faire des "Previews" pour casser la boucle entre Character et Location : un Character contient sa Location, qui contient ses résidents, qui contiennent leur Location, etc. La Preview est aussi plus légère : une liste n'a pas besoin de toutes les informations d'un personnage.

### Le personnage sans location connue

Si un personnage a une location inconnue, l'API renvoie une URL vide. On renseigne alors -1 en base pour rester cohérent sur le fait que les ID de locations sont des entiers. Dans le Domain, ce -1 devient null et la card de location n'est pas affichée.

### La vibration

Dans le Manifest on déclare l'autorisation de la vibration. C'est le VibrationManager qui fait vibrer le téléphone : il récupère le vibreur grâce à l'extension Context.defaultVibrator. Au clic sur la card, c'est le ViewModel qui appelle le manager, l'écran ne touche jamais au vibreur.

### La navigation

Les interfaces de navigation sont dans Presentation : ce sont les intentions (par exemple showLocationDetails). Ils utilisent le router (`AppRouter`) pour ajouter ou retirer un écran. Le ViewModel ne connaît que l'interface, jamais le router.

### Les composants réutilisables

LocationCard et CharacterCard sont des composants dits "réutilisables" car il est nécessaire de pouvoir les appeler peu importe le personnage ou la location choisie. Par exemple, CharacterCard est utilisée dans la liste des personnages et dans la liste des résidents d'un lieu.

## Lancer le projet

### Prérequis

Il faut au minimum un mobile avec Android 9 (API 28) pour lancer l'application. Idéalement il faut aussi Android Studio pour pouvoir émuler le téléphone Android.

### Étapes

1. Cloner le projet depuis le git : https://github.com/PierreGallardo/rick-and-morty-api
2. Depuis Android Studio, lancer la synchronisation Gradle.
3. Une fois fini, choisir la configuration app, lancer le Build puis Run l'application pour tester.
