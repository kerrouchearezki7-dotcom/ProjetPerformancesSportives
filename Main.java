public class Main {

    public static void main(String[] args) {

        GestionAthletes gestion =
                new GestionAthletes();

        Coureur c1 =
                new Coureur(1, "Amine");

        c1.ajouterPerformance(
                new Performance(
                        "2026-06-01",
                        12.5
                )
        );

        c1.ajouterPerformance(
                new Performance(
                        "2026-06-10",
                        12.1
                )
        );

        c1.ajouterPerformance(
                new Performance(
                        "2026-06-20",
                        11.8
                )
        );

        gestion.ajouterAthlete(c1);

        gestion.afficherAthletes();
    }
}