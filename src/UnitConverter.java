
import java.util.Scanner;
import java.util.Locale;

/**
 * TP AFPA - Convertisseur d'unités.
 *
 * Ce programme permet de convertir :
 * - des températures ;
 * - des distances ;
 * - des masses.
 *
 * Il utilise un menu interactif et des méthodes de conversion.
 */
public class UnitConverter {

    /**
     * Point d'entrée du programme.
     *
     * @param args arguments éventuels au démarrage
     */
    public static void main(String[] args) {

        // Scanner permet de lire les saisies de l'utilisateur.
        Scanner clavier = new Scanner(System.in);

        // -1 permet d'entrer dans la boucle dès le démarrage.
        // Le choix 0 servira à quitter le programme.
        int choix = -1;

        System.out.println("Bienvenue dans le convertisseur de JF !");

        // Le menu se répète tant que l'utilisateur ne choisit pas 0.
        while (choix != 0) {

            System.out.println();
            System.out.println("===== MENU CONVERTISSEUR =====");
            System.out.println("1 - Conversion de températures");
            System.out.println("2 - Conversion de distances");
            System.out.println("3 - Conversion de masses");
            System.out.println("0 - Quitter");
            System.out.println("==============================");
            System.out.print("Votre choix : ");

            // Lecture sécurisée : une saisie non entière renvoie -1.
            choix = lireChoix(clavier);

            // switch sélectionne le traitement selon le choix.
            switch (choix) {

                case 1: {
                    System.out.println("1 - Celsius vers Fahrenheit");
                    System.out.println("2 - Fahrenheit vers Celsius");
                    System.out.print("Votre choix : ");

                    int choixTemperature = lireChoix(clavier);

                    if (choixTemperature == 1 || choixTemperature == 2) {

                        System.out.print("Température à convertir : ");

                        try {
                            // Accepte 37.5 et 37,5.
                            double temperature = lireDecimal(clavier);

                            if (choixTemperature == 1) {
                                double resultat =
                                        celsiusVersFahrenheit(temperature);

                                afficherResultat(resultat, "°F");
                            } else {
                                double resultat =
                                        fahrenheitVersCelsius(temperature);

                                afficherResultat(resultat, "°C");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Température invalide.");
                        }

                    } else {
                        System.out.println("Choix de conversion invalide.");
                    }

                    break;
                }

                case 2: {
                    System.out.println("1 - Mètres vers pieds");
                    System.out.println("2 - Pieds vers mètres");
                    System.out.print("Votre choix : ");

                    int choixDistance = lireChoix(clavier);

                    if (choixDistance == 1 || choixDistance == 2) {

                        System.out.print("Distance à convertir : ");

                        try {
                            double distance = lireDecimal(clavier);

                            if (choixDistance == 1) {
                                double resultat =
                                        metresVersPieds(distance);

                                afficherResultat(resultat, "pieds");
                            } else {
                                double resultat =
                                        piedsVersMetres(distance);

                                afficherResultat(resultat, "mètres");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Distance invalide.");
                        }

                    } else {
                        System.out.println("Choix de conversion invalide.");
                    }

                    break;
                }

                case 3: {
                    System.out.println("1 - Kilogrammes vers livres");
                    System.out.println("2 - Livres vers kilogrammes");
                    System.out.print("Votre choix : ");

                    int choixMasse = lireChoix(clavier);

                    if (choixMasse == 1 || choixMasse == 2) {

                        System.out.print("Masse à convertir : ");

                        try {
                            double masse = lireDecimal(clavier);

                            if (choixMasse == 1) {
                                double resultat =
                                        kilogrammesVersLivres(masse);

                                afficherResultat(resultat, "livres");
                            } else {
                                double resultat =
                                        livresVersKilogrammes(masse);

                                afficherResultat(resultat, "kg");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Masse invalide.");
                        }

                    } else {
                        System.out.println("Choix de conversion invalide.");
                    }

                    break;
                }

                case 0:
                    // L'utilisateur souhaite terminer le programme.
                    System.out.println("Au revoir !");
                    break;

                default:
                    // Gère les choix inconnus et les textes.
                    System.out.println("Choix non reconnu.");
            }
        }

        // Fermeture de la ressource en fin de programme.
        clavier.close();
    }

    /**
     * Lit un choix entier dans la console.
     *
     * @param clavier Scanner utilisé pour la saisie
     * @return le nombre saisi, ou -1 si la saisie est invalide
     */
    public static int lireChoix(Scanner clavier) {
        try {
            return Integer.parseInt(clavier.next());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Lit un nombre décimal.
     *
     * Remplace la virgule par un point avant la conversion.
     * Exemple : "37,5" devient "37.5".
     *
     * @param clavier Scanner utilisé pour la saisie
     * @return le nombre décimal saisi
     * @throws NumberFormatException si le texte n'est pas un nombre
     */
    public static double lireDecimal(Scanner clavier) {
        String saisie = clavier.next();

        // Normalisation du séparateur décimal.
        saisie = saisie.replace(',', '.');

        // Transformation du texte en nombre double.
        double valeur = Double.parseDouble(saisie);

        // Refuse les valeurs spéciales non finies.
        if (!Double.isFinite(valeur)) {
            throw new NumberFormatException("Nombre non fini");
        }

        return valeur;
    }

    /**
     * Affiche un résultat avec deux décimales.
     *
     * Locale.FRANCE utilise une virgule pour l'affichage.
     *
     * @param resultat valeur calculée
     * @param unite unité du résultat
     */
    public static void afficherResultat(double resultat, String unite) {
        System.out.printf(
                Locale.FRANCE,
                "Résultat : %.2f %s%n",
                resultat,
                unite
        );
    }

    /**
     * Convertit des degrés Celsius en Fahrenheit.
     *
     * @param celsius température en degrés Celsius
     * @return température en degrés Fahrenheit
     */
    public static double celsiusVersFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }

    /**
     * Convertit des degrés Fahrenheit en Celsius.
     *
     * @param fahrenheit température en degrés Fahrenheit
     * @return température en degrés Celsius
     */
    public static double fahrenheitVersCelsius(double fahrenheit) {
        return (fahrenheit - 32) / 1.8;
    }

    /**
     * Convertit des mètres en pieds.
     *
     * @param metres distance en mètres
     * @return distance en pieds
     */
    public static double metresVersPieds(double metres) {
        return metres * 3.28084;
    }

    /**
     * Convertit des pieds en mètres.
     *
     * @param pieds distance en pieds
     * @return distance en mètres
     */
    public static double piedsVersMetres(double pieds) {
        return pieds / 3.28084;
    }

    /**
     * Convertit des kilogrammes en livres.
     *
     * @param kilogrammes masse en kilogrammes
     * @return masse en livres
     */
    public static double kilogrammesVersLivres(double kilogrammes) {
        return kilogrammes * 2.20462;
    }

    /**
     * Convertit des livres en kilogrammes.
     *
     * @param livres masse en livres
     * @return masse en kilogrammes
     */
    public static double livresVersKilogrammes(double livres) {
        return livres / 2.20462;
    }
}
