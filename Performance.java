public class Performance {

    private String date;
    private double valeur;

    public Performance(String date, double valeur) {
        this.date = date;
        this.valeur = valeur;
    }

    public String getDate() {
        return date;
    }

    public double getValeur() {
        return valeur;
    }

    @Override
    public String toString() {
        return date + " : " + valeur;
    }
}