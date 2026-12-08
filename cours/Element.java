public abstract class Element {
    protected String nom;
    protected String type;

    public Element(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    public abstract void decrire();

    // Par defaut, un element simple (fichier) ne gere pas d'enfants
    public void ajouter(Element e) {
        throw new UnsupportedOperationException(nom + " n'est pas un dossier");
    }

    public void supprimer(Element e) {
        throw new UnsupportedOperationException(nom + " n'est pas un dossier");
    }

    public Element obtenir(int i) {
        throw new UnsupportedOperationException(nom + " n'est pas un dossier");
    }
}
