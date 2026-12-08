// Ajout : un troisieme type de fichier, l'image (png)
public class FichierImage extends Element {
    public FichierImage(String nom) {
        super(nom, "png");
    }

    public void decrire() {
        System.out.println(nom + " (" + type + ")");
    }
}
