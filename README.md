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
## 📲 Installation de l’APK

Pour installer l’APK de ce projet Android :

1. **Compiler l’application**  
   - Ouvrir le projet dans **Android Studio**.  
   - Aller dans le menu **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
   - <img width="960" height="540" alt="image" src="https://github.com/user-attachments/assets/f8013d07-8ca0-44f1-ba68-70147e031e22" />
   - Le fichier APK sera généré dans le dossier :  
     ```
     app/build/outputs/apk/debug/app-debug.apk
     ```
2. **Transférer l’APK sur votre appareil Android**  
   - Copier le fichier `app-debug.apk` sur votre smartphone (via câble USB, Bluetooth,...).  

3. **Autoriser les sources inconnues**  
   - Sur votre appareil Android, aller dans **Paramètres > Sécurité**.  
   - Activer l’option **Installer des applications depuis des sources inconnues**.  

4. **Installer l’APK**  
   - Ouvrir le fichier `app-debug.apk` sur votre smartphone.  
   - Suivre les instructions pour installer l’application.  

5. **Lancer l’application**  
   - Une fois installée, l’application sera disponible dans le menu des applications sous le nom **PizzaRecipes**.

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

https://github.com/user-attachments/assets/608e4919-65c1-443a-aaa5-1e9d356c5cd3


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
👤 **Agouram Hassan**  
📱 Développement Android Java  
🎓 Instructor : **Mr. LACHGAR**  
📅 29 Mars 2026
