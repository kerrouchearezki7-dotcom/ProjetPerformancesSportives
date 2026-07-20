import java.util.ArrayList;

public class GestionAthletes {

    private ArrayList<Athlete> athletes;

    public GestionAthletes() {
        athletes = new ArrayList<>();
    }

    public void ajouterAthlete(
            Athlete athlete) {

        athletes.add(athlete);
    }

    public void afficherAthletes() {

        for (Athlete athlete : athletes) {

            System.out.println(athlete);

            System.out.println(
                    "Meilleure : "
                            + athlete.meilleurePerformance()
            );

            System.out.println("----------------");
        }
    }
}