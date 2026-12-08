public class Main {
    public static void main(String[] args) {
        Dossier racine = new Dossier("racine");
        Dossier cours = new Dossier("cours");
        Dossier devoirs = new Dossier("devoirs");

        cours.ajouter(new FichierPDF("patrons.pdf"));
        cours.ajouter(new FichierTXT("notes.txt"));
        devoirs.ajouter(new FichierPDF("dev1.pdf"));
        cours.ajouter(devoirs);          // un dossier dans un dossier

        racine.ajouter(cours);
        racine.ajouter(new FichierTXT("lisezmoi.txt"));

        System.out.println("--- description de la racine ---");
        racine.decrire();

        System.out.println("--- 1er element de cours ---");
        cours.obtenir(0).decrire();

        System.out.println("--- apres suppression de notes.txt ---");
        cours.supprimer(cours.obtenir(1));
        racine.decrire();
    }
}
