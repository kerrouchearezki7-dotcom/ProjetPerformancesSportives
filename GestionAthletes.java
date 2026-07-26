import java.util.ArrayList;
import java.util.Collections;

public class GestionAthletes {

    private ArrayList<Athlete> athletes;

    public GestionAthletes() {
        athletes = new ArrayList<>();
    }

    public void ajouterAthlete(Athlete athlete) {
        athletes.add(athlete);
    }

    public ArrayList<Athlete> getAthletes() {
        return athletes;
    }

    public Athlete rechercherAthlete(int id) {

        for (Athlete athlete : athletes) {

            if (athlete.getId() == id) {
                return athlete;
            }
        }

        return null;
    }

    public void afficherAthletes() {

        if (athletes.isEmpty()) {
            System.out.println("Aucun athlète enregistré.");
            return;
        }

        System.out.println("\n===== LISTE DES ATHLÈTES =====");

        for (Athlete athlete : athletes) {

            System.out.println(athlete);

            System.out.println(
                    "Meilleure performance : "
                            + athlete.meilleurePerformance()
            );

            System.out.println(
                    "Progression : "
                            + athlete.calculerProgression()
            );

            System.out.println("----------------");
        }
    }

    public void afficherClassement() {

        if (athletes.isEmpty()) {
            System.out.println("Aucun athlète à classer.");
            return;
        }

        ArrayList<Athlete> classement =
                new ArrayList<>(athletes);

        Collections.sort(classement);

        System.out.println("\n===== CLASSEMENT =====");

        for (int i = 0; i < classement.size(); i++) {

            Athlete athlete = classement.get(i);

            System.out.println(
                    (i + 1)
                            + ". "
                            + athlete.getNom()
                            + " - "
                            + athlete.meilleurePerformance()
            );
        }
    }

    public double calculerMoyenneGenerale() {

        if (athletes.isEmpty()) {
            return 0;
        }

        double somme = 0;

        for (Athlete athlete : athletes) {
            somme += athlete.calculerMoyenne();
        }

        return somme / athletes.size();
    }

    public Athlete trouverMeilleurAthlete() {

        if (athletes.isEmpty()) {
            return null;
        }

        Athlete meilleur = athletes.get(0);

        for (Athlete athlete : athletes) {

            if (athlete.meilleurePerformance()
                    < meilleur.meilleurePerformance()) {

                meilleur = athlete;
            }
        }

        return meilleur;
    }

    public void afficherStatistiques() {

        System.out.println("\n===== STATISTIQUES =====");

        System.out.println(
                "Nombre d'athlètes : "
                        + athletes.size()
        );

        System.out.println(
                "Moyenne générale : "
                        + calculerMoyenneGenerale()
        );

        Athlete meilleur = trouverMeilleurAthlete();

        if (meilleur != null) {

            System.out.println(
                    "Meilleur athlète : "
                            + meilleur.getNom()
            );

            System.out.println(
                    "Meilleure performance : "
                            + meilleur.meilleurePerformance()
            );
        }
    }
}