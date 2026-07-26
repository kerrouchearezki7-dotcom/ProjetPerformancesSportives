import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LecteurCSV {

    public static void chargerFichier(
            String nomFichier,
            GestionAthletes gestion
    ) {

        try (
                BufferedReader lecteur =
                        new BufferedReader(
                                new FileReader(nomFichier)
                        )
        ) {

            String ligne;
            int numeroLigne = 0;

            while ((ligne = lecteur.readLine()) != null) {

                numeroLigne++;

                // Ignorer la première ligne du CSV
                if (numeroLigne == 1) {
                    continue;
                }

                // Ignorer les lignes vides
                if (ligne.isBlank()) {
                    continue;
                }

                try {
                    traiterLigne(ligne, gestion);

                } catch (PerformanceInvalideException e) {

                    System.out.println(
                            "Erreur à la ligne "
                                    + numeroLigne
                                    + " : "
                                    + e.getMessage()
                    );

                } catch (NumberFormatException e) {

                    System.out.println(
                            "Erreur à la ligne "
                                    + numeroLigne
                                    + " : nombre invalide."
                    );

                } catch (Exception e) {

                    System.out.println(
                            "Erreur à la ligne "
                                    + numeroLigne
                                    + " : "
                                    + e.getMessage()
                    );
                }
            }

            System.out.println(
                    "Chargement du fichier CSV terminé."
            );

        } catch (IOException e) {

            System.out.println(
                    "Impossible de lire le fichier : "
                            + e.getMessage()
            );
        }
    }

    private static void traiterLigne(
            String ligne,
            GestionAthletes gestion
    ) throws PerformanceInvalideException {

        String[] parties = ligne.split(",");

        if (parties.length != 4) {
            throw new IllegalArgumentException(
                    "La ligne doit contenir 4 colonnes."
            );
        }

        int id =
                Integer.parseInt(parties[0].trim());

        String nom =
                parties[1].trim();

        String type =
                parties[2].trim();

        double valeur =
                Double.parseDouble(parties[3].trim());

        if (valeur <= 0) {
            throw new PerformanceInvalideException(
                    "La performance doit être supérieure à zéro."
            );
        }

        Athlete athlete =
                gestion.rechercherAthlete(id);

        if (athlete == null) {

            athlete =
                    creerAthlete(
                            id,
                            nom,
                            type
                    );

            gestion.ajouterAthlete(athlete);
        }

        athlete.ajouterPerformance(
                new Performance(
                        "Date CSV",
                        valeur
                )
        );
    }

    private static Athlete creerAthlete(
            int id,
            String nom,
            String type
    ) {

        if (type.equalsIgnoreCase("Coureur")) {
            return new Coureur(id, nom);
        }

        if (type.equalsIgnoreCase("Nageur")) {
            return new Nageur(id, nom);
        }

        if (type.equalsIgnoreCase("Cycliste")) {
            return new Cycliste(id, nom);
        }

        throw new IllegalArgumentException(
                "Type d'athlète inconnu : " + type
        );
    }
}

