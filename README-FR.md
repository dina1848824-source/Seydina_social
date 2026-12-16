# Seydina Social

**Une vidéo, partout !**

Première version Android de Seydina Social.

## Ce que fait cette version
- Choisir une vidéo depuis la galerie ou le sélecteur Android.
- Écrire une description et des hashtags.
- Ouvrir le menu de partage Android pour envoyer la vidéo vers une application compatible.
- Réutiliser le texte tant que l'écran reste ouvert.

## Limite importante
Cette version est une première base de partage assisté. Android présente les applications compatibles, mais chaque réseau décide de ce qu'il accepte (vidéo, texte, durée, format). Il faut parfois sélectionner la vidéo ou coller le texte dans l'application choisie.

La publication automatique simultanée sur TikTok, Facebook, YouTube et X n'est pas encore activée. Elle demande des comptes développeur, des API officielles, des autorisations et parfois une validation de chaque plateforme. Ne donne jamais tes mots de passe de réseaux sociaux à une application non officielle.

## Créer l'APK avec GitHub
Le projet contient une action GitHub qui construit automatiquement un APK de test.

1. Crée un dépôt GitHub nommé `Seydina-Social`.
2. Envoie **tout le contenu de ce dossier** dans le dépôt (pas seulement le fichier ZIP).
3. Ouvre l'onglet **Actions** du dépôt.
4. Si GitHub demande une autorisation, accepte l'activation des Actions.
5. Ouvre le workflow **Construire Seydina Social APK**, puis **Run workflow** si nécessaire.
6. Quand l'exécution est terminée avec une coche verte, ouvre-la.
7. Dans **Artifacts**, télécharge `Seydina-Social-APK`.
8. Décompresse le ZIP téléchargé : tu trouveras `app-debug.apk`.
9. Transfère l'APK sur ton téléphone Android et installe-le. Android peut demander l'autorisation d'installer depuis cette source.

## Pour la suite
Pour activer la publication automatique, il faudra enregistrer l'application auprès des plateformes concernées et configurer leurs API officielles. Les accès et validations ne sont pas fournis par GitHub.
