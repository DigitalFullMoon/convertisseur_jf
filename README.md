
# Convertisseur JF — TP Java AFPA

## Présentation

Application Java développée dans le cadre de ma formation AFPA.

Ce projet a été construit progressivement pour apprendre
les fondamentaux de la programmation Java.

## Fonctionnalités

Le programme permet six conversions :

- Celsius vers Fahrenheit
- Fahrenheit vers Celsius
- Mètres vers pieds
- Pieds vers mètres
- Kilogrammes vers livres
- Livres vers kilogrammes

Il propose un menu interactif et accepte les nombres
décimaux avec un point ou une virgule.

Les erreurs de saisie sont gérées avec `try / catch`.

## Démarche pédagogique

Le programme a été réalisé par étapes successives :

1. Création du projet et premier programme Java.
2. Construction du menu avec `Scanner`, `while` et `switch`.
3. Première conversion Celsius vers Fahrenheit.
4. Extraction des calculs dans des méthodes.
5. Ajout du sous-menu de température.
6. Amélioration des saisies avec points et virgules.
7. Extension aux distances et aux masses.
8. Gestion des erreurs avec `try / catch`.
9. Amélioration de l'affichage.
10. Recette fonctionnelle.

Les choix techniques et les propositions d'amélioration
sont détaillés dans la documentation pédagogique.

## Documentation

- [Démarche pédagogique](docs/DEMARCHE_PEDAGOGIQUE.md)
- [Recette fonctionnelle](docs/RECETTE.md)
- [Documentation technique Javadoc](docs/javadoc/index.html)

## Environnement technique

- Langage : Java
- IDE : IntelliJ IDEA 2026.1.2
- JDK : OpenJDK 27.0.1
- Classe principale : `UnitConverter`

## Exécution

Ouvrir le projet dans IntelliJ IDEA.

Lancer la méthode `main()` de `UnitConverter.java`.

Sélectionner une conversion dans le menu.

Saisir `0` dans le menu principal pour quitter.

## Validation

- 18 tests fonctionnels réussis sur 18.
- 1 test complémentaire réussi.
- Aucune anomalie constatée sur les scénarios testés.
- Arrêt normal du programme (`exit code 0`).

## Auteur

JF — Formation AFPA
