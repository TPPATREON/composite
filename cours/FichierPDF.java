public class FichierPDF extends Element {
    public FichierPDF(String nom) {
        super(nom, "pdf");
    }

    public void decrire() {
        System.out.println(nom + " (" + type + ")");
    }
}
