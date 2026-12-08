public class FichierTXT extends Element {
    public FichierTXT(String nom) {
        super(nom, "txt");
    }

    public void decrire() {
        System.out.println(nom + " (" + type + ")");
    }
}
