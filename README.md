# Mastermind

Jeu de Mastermind en Java, jouable en console et avec une interface graphique.

Réalisé par Lou Borys Guillebaud et Romane Berger, EPF Montpellier, 2026-2027.

## Contexte

Ce projet est le mini-projet du cours de Conception et Programmation Objet (CPO). Nous l'avons développé à deux et suivi avec Git et GitHub : chaque jalon du sujet (J1 à J6) correspond à une étape de l'historique des commits.

## Objectifs

- Programmer un jeu complet en appliquant la programmation orientée objet.
- Séparer les règles du jeu de l'affichage : le même modèle sert à la console et à la fenêtre graphique.
- Travailler à deux sur un même dépôt GitHub.

## Règles du jeu

Le programme choisit un code secret de 4 couleurs parmi 6 : R (rouge), B (bleu), V (vert), J (jaune), O (orange), M (mauve). Une couleur peut apparaître plusieurs fois. Le joueur a 10 essais pour trouver le code.

Après chaque essai, le jeu affiche :

- **BP** (bien placés) : bonne couleur à la bonne place ;
- **MP** (mal placés) : bonne couleur, mais à une autre place.

Exemple : avec le secret `RBRV`, la proposition `BRRR` donne 1 BP et 2 MP.

## Fonctionnalités réalisées

- Tirage au hasard du code secret.
- Contrôle de la saisie : une proposition invalide est refusée et ne compte pas comme un essai. Les minuscules et les espaces sont acceptés.
- Calcul des BP et MP, y compris quand une couleur est présente plusieurs fois.
- Historique des essais affiché sur un plateau de 10 lignes.
- Détection de la victoire et de la défaite ; le secret n'est révélé qu'en fin de partie.
- Version console.
- Version graphique : pions colorés, préparation de la proposition, boutons Retirer, Valider, Rejouer et Aide.
- Mode démonstration (`-demo`) avec le secret fixé à `RBRV`, pour tester le jeu.

## Technologies utilisées

- Java (projet configuré pour le JDK 26)
- Swing et AWT pour l'interface graphique
- Apache NetBeans (projet Ant)
- Git et GitHub

## Organisation du code

| Package | Rôle |
| --- | --- |
| `mastermind.modele` | Règles du jeu : `Combinaison`, `Evaluateur`, `Resultat`, `Essai`, `Partie`, et les tests dans `Verification` |
| `mastermind.console` | Version console : `MainConsole` |
| `mastermind.ihm` | Version graphique : `MainGraphique`, `FenetreJeu`, `LigneGraphique`, `PionGraphique` |

## Lancer le jeu

1. Cloner le dépôt :

   ```
   git clone https://github.com/louborysguillebaudepf/Mastermind_Lou_Romane.git
   ```

2. Ouvrir le dossier dans NetBeans (File > Open Project).
3. Version graphique : bouton Run (F6).
4. Version console : clic droit sur `MainConsole.java`, puis Run File.
