public class Main {

    public static void main(String[] args) {

        GestionAthletes gestion =
                new GestionAthletes();

        LecteurCSV.chargerFichier(
                "performances.csv",
                gestion
        );

        gestion.afficherAthletes();
        gestion.afficherClassement();
        gestion.afficherStatistiques();
        GenerateurRapport.genererRapport(gestion);
    }
}