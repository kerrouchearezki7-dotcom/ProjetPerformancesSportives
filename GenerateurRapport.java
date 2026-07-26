import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class GenerateurRapport {

    public static void genererRapport(
            GestionAthletes gestion) {

        try {

            PrintWriter writer =
                    new PrintWriter(
                            new FileWriter("rapport.txt")
                    );

            writer.println("===== RAPPORT DES ATHLETES =====");
            writer.println();

            for (Athlete athlete :
                    gestion.getAthletes()) {

                writer.println(
                        "ID : " + athlete.getId()
                );

                writer.println(
                        "Nom : " + athlete.getNom()
                );

                writer.println(
                        "Moyenne : "
                                + athlete.calculerMoyenne()
                );

                writer.println(
                        "Meilleure performance : "
                                + athlete.meilleurePerformance()
                );

                writer.println(
                        "Progression : "
                                + athlete.calculerProgression()
                );

                writer.println("----------------------------");
            }

            writer.println();
            writer.println("===== STATISTIQUES =====");

            writer.println(
                    "Nombre d'athlètes : "
                            + gestion.getAthletes().size()
            );

            writer.println(
                    "Moyenne générale : "
                            + gestion.calculerMoyenneGenerale()
            );

            Athlete meilleur =
                    gestion.trouverMeilleurAthlete();

            if (meilleur != null) {

                writer.println(
                        "Meilleur athlète : "
                                + meilleur.getNom()
                );

                writer.println(
                        "Meilleure performance : "
                                + meilleur.meilleurePerformance()
                );
            }

            writer.close();

            System.out.println(
                    "Rapport généré avec succès : rapport.txt"
            );

        } catch (IOException e) {

            System.out.println(
                    "Erreur lors de la création du rapport."
            );
        }
    }
}
