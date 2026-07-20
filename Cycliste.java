public class Cycliste extends Athlete {

    public Cycliste(int id, String nom) {
        super(id, nom);
    }

    @Override
    public double meilleurePerformance() {

        if (getPerformances().isEmpty()) {
            return 0;
        }

        double meilleure =
                getPerformances().get(0).getValeur();

        for (Performance p : getPerformances()) {

            if (p.getValeur() < meilleure) {
                meilleure = p.getValeur();
            }
        }

        return meilleure;
    }
}