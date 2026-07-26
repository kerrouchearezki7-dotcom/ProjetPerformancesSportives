import java.util.ArrayList;

public abstract class Athlete
        implements Analysable, Comparable<Athlete> {

    private int id;
    private String nom;
    private ArrayList<Performance> performances;

    public Athlete(int id, String nom) {
        this.id = id;
        this.nom = nom;
        performances = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public ArrayList<Performance> getPerformances() {
        return performances;
    }

    public void ajouterPerformance(Performance p) {
        performances.add(p);
    }

    @Override
    public double calculerMoyenne() {

        if (performances.isEmpty()) {
            return 0;
        }

        double somme = 0;

        for (Performance p : performances) {
            somme += p.getValeur();
        }

        return somme / performances.size();
    }

    @Override
    public double calculerProgression() {

        if (performances.size() < 2) {
            return 0;
        }

        double premiere =
                performances.get(0).getValeur();

        double derniere =
                performances.get(
                        performances.size() - 1
                ).getValeur();

        return premiere - derniere;
    }

    @Override
    public String toString() {

        return id + " - "
                + nom
                + " - Moyenne : "
                + calculerMoyenne()
                + " - Meilleure performance : "
                + meilleurePerformance();

    }
    public double meilleurePerformance() {

        if (performances.isEmpty()) {
            return 0;
        }

        double meilleure =
                performances.get(0).getValeur();

        for (Performance p : performances) {

            if (p.getValeur() < meilleure) {
                meilleure = p.getValeur();
            }
        }

        return meilleure;
    }



    @Override
    public int compareTo(Athlete autre) {

        return Double.compare(
                this.meilleurePerformance(),
                autre.meilleurePerformance()
        );

    }
}