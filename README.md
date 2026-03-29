# Android Java – RecyclerView

## 📖 Description
Ce projet Android Java illustre la création d’une **application de galerie interactive** affichant une liste de célébrités avec leurs photos et notes.  
L’application permet :
- De consulter une liste de stars avec leurs images et évaluations.
- De rechercher une star par son nom grâce à une barre de recherche.
- De modifier la note d’une star via une boîte de dialogue.
- De partager l’application via une intention externe.

---

## 📂 Structure du projet
```markdown
app/
└── src/
    └── main/
        ├── java/com/example/galeriedestars/
        │   ├── beans/
        │   │   └── Star.java
        │   ├── dao/
        │   │   └── IDao.java
        │   ├── service/
        │   │   └── StarService.java
        │   ├── adapter/
        │   │   └── StarAdapter.java
        │   └── ui/
        │       ├── SplashActivity.java
        │       └── ListActivity.java
        └── res/
            ├── layout/
            │   ├── activity_splash.xml
            │   ├── activity_list.xml
            │   ├── star_item.xml
            │   └── star_edit_item.xml
            ├── menu/
            │   └── menu.xml
            └── drawable/
                └── star.png
```

---

## ⚙️ Fonctionnalités
- **SplashActivity** :
  - Affiche un logo animé (rotation, scale, translation, alpha).
  - Redirige automatiquement vers `ListActivity` après 5 secondes.

- **ListActivity** :
  - Affiche la liste des stars dans un `RecyclerView`.
  - Barre de recherche (`SearchView`) intégrée dans la `Toolbar`.
  - Option de partage via `ShareCompat.IntentBuilder`.

- **StarAdapter** :
  - Gère l’affichage des stars (nom, image, note).
  - Utilise **Glide** pour charger les images depuis une URL.
  - Filtrage dynamique des stars par nom.
  - Interaction : clic sur une star → ouvre une boîte de dialogue pour modifier sa note.

- **StarService** :
  - Singleton qui initialise une liste de stars (nom, image, note).
  - Implémente l’interface `IDao` pour les opérations CRUD.

- **Star** :
  - Classe modèle représentant une célébrité (id, nom, image, note).

---

## 🖥️ Exemple d’exécution
- 

https://github.com/user-attachments/assets/84709dc5-6c98-4910-b6a4-e77dfbaba99f





## 💡 Concepts pratiqués
- Utilisation de **RecyclerView** et **Adapter personnalisé**.
- Filtrage dynamique avec `Filterable`.
- Chargement d’images avec **Glide**.
- Boîte de dialogue personnalisée (`AlertDialog` avec layout).
- Animation d’éléments (`rotation`, `scale`, `translation`, `alpha`).
- Navigation entre activités (`SplashActivity` → `ListActivity`).
- Intention de partage avec `ShareCompat`.

---

## 🧑‍💻 Auteur
👤 **Majjati Mohamed Taha**  
📱 Développement Android Java  
🎓 Instructor : **Mr. LACHGAR**  
📅 28 Mars 2026
