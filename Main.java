public class Main {

    public static void main(String[] args) {

        GestionAthletes gestion =
                new GestionAthletes();
        System.out.println(new java.io.File(".").getAbsolutePath());


        LecteurCSV.chargerFichier(
                "src/performances.csv",
                gestion
        );

        gestion.afficherAthletes();
        gestion.afficherClassement();
        gestion.afficherStatistiques();
        GenerateurRapport.genererRapport(gestion);
    }
}