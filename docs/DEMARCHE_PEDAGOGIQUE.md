
# TP AFPA — Convertisseur d'unités

## Objectif du TP

Construire progressivement un programme Java interactif
permettant de convertir des températures, des distances
et des masses.

## 1. Création du projet

Création du projet `convertisseur_jf` dans IntelliJ IDEA.

Premier lancement d'un programme Java pour comprendre
le rôle de la classe et de la méthode `main()`.

## 2. Construction du menu principal

- Utilisation de `Scanner` pour lire les saisies.
- Création de la variable `choix`.
- Utilisation de `while` pour répéter le menu.
- Utilisation de `switch` pour sélectionner une conversion.
- Utilisation de `break` pour terminer chaque branche.
- Choix `0` pour quitter le programme.

## 3. Première conversion : Celsius vers Fahrenheit

Nous avons commencé par une seule conversion.

Le calcul était initialement écrit directement
dans la méthode `main()` :

```java
double fahrenheit = (celsius * 1.8) + 32;
```

Cette première version a permis de travailler
les variables, le type `double`, les calculs
et l'affichage.

## 4. Introduction des méthodes

Une fois la première conversion fonctionnelle,
nous avons déplacé le calcul dans une méthode :

```java
public static double celsiusVersFahrenheit(double celsius) {
    return (celsius * 1.8) + 32;
}
```

Puis nous avons ajouté la conversion inverse.

Cette étape a permis de comprendre les paramètres,
l'appel d'une méthode et `return`.

## 5. Sous-menu de température

Création d'un sous-menu permettant de choisir
entre Celsius vers Fahrenheit et l'inverse.

Utilisation de `if / else` et d'une variable
`choixTemperature` indépendante du menu principal.

## 6. Amélioration proposée : point et virgule

Lors des essais, la saisie `37.5` provoquait
une erreur avec `nextDouble()`.

J'ai proposé d'accepter indifféremment
les points et les virgules.

Solution retenue :

1. Lire la valeur comme une `String`.
2. Remplacer `,` par `.`.
3. Convertir avec `Double.parseDouble()`.

Cette solution a ensuite été généralisée
aux distances et aux masses.

## 7. Extension aux distances et aux masses

Réutilisation du fonctionnement des températures
pour développer les quatre conversions restantes.

## 8. Gestion des erreurs avec try / catch

J'ai proposé d'utiliser `try / catch`.

Nous avons distingué deux situations :

- `if / else` pour gérer les choix.
- `try / catch` pour intercepter les erreurs.

Les lectures ont ensuite été centralisées
dans `lireChoix()` et `lireDecimal()`.

## 9. Amélioration de l'affichage

Utilisation de `printf()` et `Locale.FRANCE`
pour afficher les résultats avec deux décimales.

## 10. Recette fonctionnelle

18 scénarios exécutés et réussis.

Les tests couvrent les conversions, les séparateurs
décimaux, les saisies incorrectes et la navigation.

Résultat : **18/18 PASS**, sortie normale (`exit code 0`).

## Bilan pédagogique

Le programme a été construit par améliorations
successives plutôt qu'en écrivant immédiatement
la solution finale.

Démarche : construire, tester, comprendre,
corriger, améliorer et vérifier.


---

## 11. Organisation de la documentation du projet

### Problème rencontré

Au départ, les explications pédagogiques étaient directement
intégrées dans les commentaires de UnitConverter.java.

Cela rendait le programme difficile à lire.

J'ai donc demandé s'il était possible de créer des fichiers
annexes, notamment au format Markdown (.md).

### Solution retenue

Nous avons séparé la documentation en trois parties :

- UnitConverter.java : code et commentaires Javadoc techniques.
- DEMARCHE_PEDAGOGIQUE.md : historique de construction et apprentissages.
- RECETTE.md : scénarios et résultats des tests.

Un README.md a également été créé à la racine du projet.

### Ce que j'ai appris

Un fichier Markdown permet de documenter un projet sans
surcharger le code source.

Le README.md sert de point d'entrée et peut contenir
des liens vers d'autres documents.

Dans IntelliJ, les fichiers Markdown peuvent être affichés
avec un éditeur et un aperçu du résultat.

## 12. Création des fichiers dans IntelliJ IDEA

J'ai appris à utiliser le panneau Project avec Alt + 1.

Depuis ce panneau :

1. Clic droit sur le projet.
2. New > Directory pour créer le dossier docs.
3. New > File pour créer les fichiers Markdown.

Fichiers créés :

- README.md
- docs/DEMARCHE_PEDAGOGIQUE.md
- docs/RECETTE.md

J'ai ensuite vérifié leur emplacement dans l'arborescence.

## 13. Génération de la Javadoc

### Objectif

Produire une documentation HTML à partir des commentaires
Javadoc présents dans le code Java.

### Procédure suivie

1. Ouvrir Tools > Generate JavaDoc.
2. Sélectionner Whole project.
3. Définir le dossier de sortie docs/javadoc.
4. Activer les options @author et @version.
5. Cliquer sur Generate.

### Résultat

La génération s'est terminée avec exit code 0.

Deux avertissements ont été signalés :

- Main.java : méthode sans commentaire Javadoc.
- UnitConverter.java : constructeur par défaut non documenté.

Ces avertissements n'ont pas empêché la génération.

### Difficulté rencontrée

Le navigateur n'a pas ouvert correctement le fichier
HTML à cause d'un chemin Windows mal interprété.

### Solution

J'ai ouvert le fichier index.html depuis le panneau
Project d'IntelliJ, avec Open In > Browser.

La documentation s'est alors affichée correctement.

### Vérification

J'ai ouvert la page UnitConverter et vérifié la présence :

- des méthodes de conversion ;
- des descriptions ;
- des paramètres ;
- des valeurs de retour.

La Javadoc a ensuite été référencée dans README.md.

## 14. Création du JAR exécutable

### Objectif

Permettre l'exécution du convertisseur en dehors d'IntelliJ.

### Procédure suivie

1. File > Project Structure.
2. Sélectionner Artifacts.
3. Cliquer sur +.
4. Choisir JAR > From modules with dependencies.
5. Sélectionner le module convertisseur_jf.
6. Choisir UnitConverter comme Main Class.
7. Conserver extract to the target JAR.
8. Valider la configuration.
9. Vérifier le nom et le dossier de sortie.
10. Build > Build Artifacts > convertisseur_jf:jar > Build.

### Notion découverte : MANIFEST.MF

Lors de la configuration, IntelliJ a créé un dossier
META-INF contenant le manifeste du JAR.

Le manifeste permet notamment d'indiquer la classe
principale à exécuter.

Dans ce projet, la classe principale est UnitConverter.

### Résultat

Fichier créé :

out/artifacts/convertisseur_jf_jar/convertisseur_jf.jar

## 15. Test du JAR en dehors d'IntelliJ

### Objectif

Vérifier que le fichier JAR fonctionne depuis Windows,
sans utiliser le bouton Run d'IntelliJ.

### Procédure suivie

1. Ouvrir Exécuter avec Win + R.
2. Saisir cmd.
3. Lancer le JAR avec Java et l'option -jar.

Commande utilisée :

```cmd
"C:\Users\jfpou\.jdks\openjdk-27.0.1.1\bin\java.exe" -jar "D:\AFPA\02-CDA\04 JAVA\convertisseur_jf\out\artifacts\convertisseur_jf_jar\convertisseur_jf.jar"
```

### Résultat du test

- Démarrage du programme : OK.
- Affichage du menu principal : OK.
- Conversion de 37.5 °C : 99,50 °F.
- Retour au menu principal : OK.
- Choix 0 : "Au revoir !".
- Retour à l'invite de commandes : OK.

Le JAR fonctionne en dehors d'IntelliJ sur le poste testé.

### Ce que j'ai appris

Un JAR regroupe les éléments nécessaires à l'exécution
de l'application Java.

Il peut être lancé avec java -jar si un environnement
Java compatible est installé.

Le JAR n'est pas un programme Windows autonome :
il nécessite toujours Java.

## 16. Bilan de la démarche

Ce TP m'a permis de découvrir progressivement :

- la structure d'un programme Java ;
- les variables et les types ;
- Scanner et les saisies utilisateur ;
- while, switch, if / else et break ;
- les méthodes et return ;
- la gestion des décimales ;
- les exceptions avec try / catch ;
- la présentation des résultats ;
- les commentaires et la Javadoc ;
- la documentation Markdown ;
- l'organisation d'un projet IntelliJ ;
- la création et l'exécution d'un JAR.

Le programme a été construit par étapes, puis amélioré
à partir des difficultés rencontrées et de mes propositions.

La documentation conserve à la fois le résultat technique
et le raisonnement suivi pendant l'apprentissage.
```
