# Star Gallery ⭐

Application Android affichant une galerie de célébrités avec RecyclerView, images circulaires, notes et filtrage dynamique.

## Structure du projet

```
app/src/main/
├── java/com/example/stargallery/
│   ├── MainActivity.java                  ← RecyclerView + SearchView
│   ├── adapter/
│   │   └── StarAdapter.java               ← Adapter + ViewHolder + Filter + Animations
│   └── model/
│       └── Star.java                      ← Modèle de données
└── res/
    ├── layout/
    │   ├── activity_main.xml              ← RecyclerView plein écran
    │   └── item_star.xml                  ← CardView : photo + nom + badge + rating + bio
    ├── anim/
    │   └── item_slide_in.xml              ← Animation slide depuis la droite
    ├── drawable/
    │   ├── ic_star_placeholder.xml        ← Icône étoile (placeholder Glide)
    │   └── bg_category_badge.xml          ← Badge arrondi doré
    └── menu/
        └── menu_search.xml                ← SearchView dans la toolbar
```

## Concepts Android illustrés

| Concept | Où |
|---|---|
| **RecyclerView** | `MainActivity` + `StarAdapter` |
| **Pattern ViewHolder** | `StarAdapter.StarViewHolder` |
| **Adapter personnalisé** | `StarAdapter` |
| **Animation** | `res/anim/item_slide_in.xml` + `onBindViewHolder` |
| **Glide** | `StarAdapter.onBindViewHolder` (circleCrop + placeholder) |
| **SearchView + Filterable** | `StarAdapter.getFilter()` + `MainActivity.onCreateOptionsMenu` |
| **CardView** | `item_star.xml` |
| **CircleImageView** | `item_star.xml` (border dorée) |

## Dépendances (app/build.gradle.kts)

```kotlin
implementation("com.github.bumptech.glide:glide:4.16.0")
annotationProcessor("com.github.bumptech.glide:compiler:4.16.0")
implementation("de.hdodenhof:circleimageview:3.1.0")
implementation("androidx.recyclerview:recyclerview:1.3.2")
implementation("androidx.cardview:cardview:1.0.0")
```

## Lancer le projet

1. Ouvrir dans **Android Studio Hedgehog** (ou plus récent)
2. Sync Gradle
3. Run sur émulateur **API 24+** avec connexion Internet (pour les images Glide)

## Fonctionnalités

- **Liste de 12 stars** (Cinéma, Musique, Sport, Médias)
- **Photo circulaire** avec bordure dorée (Glide + CircleImageView)
- **Badge de catégorie** coloré sur chaque carte
- **RatingBar** en lecture seule (note sur 5)
- **Animation slide-in** à l'apparition de chaque carte
- **Filtrage en temps réel** par nom ET catégorie via la SearchView de la toolbar
