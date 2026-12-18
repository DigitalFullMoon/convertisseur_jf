
# TP AFPA — Recette fonctionnelle du convertisseur JF

## Objectif

Vérifier le fonctionnement des six conversions,
la gestion des erreurs et la navigation dans les menus.

## Environnement

- IDE : IntelliJ IDEA 2026.1.2
- JDK : OpenJDK 27.0.1
- Classe exécutée : UnitConverter

## Tableau des tests

| ID | Saisie | Résultat attendu | Résultat constaté |
|---|---|---|---|
| T01 | 1 → 1 → 100 | 212,00 °F | PASS |
| T02 | 1 → 2 → 212 | 100,00 °C | PASS |
| T03 | 1 → 1 → 37.5 | 99,50 °F | PASS |
| T04 | 1 → 1 → 37,5 | 99,50 °F | PASS |
| T05 | 2 → 1 → 10 | 32,81 pieds | PASS |
| T06 | 2 → 2 → 10 | 3,05 mètres | PASS |
| T07 | 2 → 1 → 10,5 | 34,45 pieds | PASS |
| T08 | 3 → 1 → 10 | 22,05 livres | PASS |
| T09 | 3 → 2 → 10 | 4,54 kg | PASS |
| T10 | 3 → 1 → 10.5 | 23,15 livres | PASS |
| T11 | bonjour | Choix non reconnu | PASS |
| T12 | 9 | Choix non reconnu | PASS |
| T13 | 1 → abc | Choix de conversion invalide | PASS |
| T14 | 2 → 1 → abc | Distance invalide | PASS |
| T15 | 3 → 2 → abc | Masse invalide | PASS |
| T16 | 1 → 1 → abc | Température invalide | PASS |
| T17 | 1 → 1 → 0 | 32,00 °F puis retour au menu | PASS |
| T18 | 0 | Au revoir ! | PASS |

## Test complémentaire

Saisie `1.1` dans le menu principal.

Résultat : `Choix non reconnu.`

Statut : PASS.

## Bilan

- 18 tests fonctionnels réussis sur 18.
- 1 test complémentaire réussi.
- Aucune anomalie constatée sur les scénarios exécutés.
- Fin normale du programme : exit code 0.

## Conclusion

La recette fonctionnelle des scénarios définis est validée.

La génération de la Javadoc et du JAR exécutable
reste à réaliser et à vérifier séparément.


## Validation du JAR exécutable

### Construction

- IDE : IntelliJ IDEA 2026.1.2
- Artifact : convertisseur_jf.jar
- Classe principale : UnitConverter
- Construction : Build > Build Artifacts

### Test hors IntelliJ

Le programme a été lancé depuis l'invite de commandes
Windows avec la commande `java -jar`, en utilisant
l'exécutable Java du JDK installé.

Scénario réalisé :

1. Démarrage du programme : OK
2. Affichage du menu principal : OK
3. Conversion de 37.5 °C en 99,50 °F : OK
4. Retour au menu principal : OK
5. Choix 0 : affichage de "Au revoir !" : OK
6. Retour à l'invite de commandes Windows : OK

Résultat : PASS.

Le JAR est exécutable hors IntelliJ sur cet environnement.
La présence d'un environnement Java compatible reste nécessaire.
