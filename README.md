# PhotoMotion AI v0.5
Prototype Android qui encode une animation MP4 à partir d'une photo par zoom/panoramique (effet Ken Burns), sans réseau ni crédits. Ce n'est pas une génération vidéo IA : aucun mouvement de visage ou de corps généré.
Ouvrir sous Android Studio avec JDK 17 et SDK 35; Build > Build APK(s). Vidéo enregistrée dans le dossier Movies privé de l'application.

## Compiler l'APK gratuitement via GitHub Actions
1. Crée un dépôt GitHub et téléverse les fichiers du projet (le dossier `.github/workflows` doit être inclus).
2. Dans le dépôt, ouvre l'onglet **Actions**.
3. Choisis **Build PhotoMotion AI APK** dans la liste des workflows.
4. Clique **Run workflow**, puis le bouton vert de confirmation.
5. Attends que l'exécution soit terminée avec une coche verte.
6. Ouvre cette exécution et télécharge l'artefact **PhotoMotionAI-debug-apk** en bas de page. Dézippe-le pour obtenir `app-debug.apk`.

Ce workflow produit un APK de débogage non signé pour publication. Il sert à installer et tester l'application sur ton téléphone.
