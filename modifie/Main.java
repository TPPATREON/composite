public class Main {
    public static void main(String[] args) {
        Dossier racine = new Dossier("racine");
        Dossier cours = new Dossier("cours");
        Dossier devoirs = new Dossier("devoirs");

        cours.ajouter(new FichierPDF("patrons.pdf"));
        cours.ajouter(new FichierTXT("notes.txt"));
        cours.ajouter(new FichierImage("schema.png"));   // nouveau type
        devoirs.ajouter(new FichierPDF("dev1.pdf"));
        devoirs.ajouter(new FichierImage("diagramme.png"));
        cours.ajouter(devoirs);

        racine.ajouter(cours);
        racine.ajouter(new FichierTXT("lisezmoi.txt"));

        System.out.println("--- description de la racine ---");
        racine.decrire();

        System.out.println("--- apres suppression de notes.txt ---");
        cours.supprimer(cours.obtenir(1));
        racine.decrire();
    }
}
