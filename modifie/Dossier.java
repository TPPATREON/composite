import java.util.ArrayList;
import java.util.List;

public class Dossier extends Element {
    private List<Element> enfants = new ArrayList<>();

    public Dossier(String nom) {
        super(nom, "dossier");
    }

    public void decrire() {
        System.out.println(nom + " (" + type + ")");
        for (Element e : enfants) {
            e.decrire();   // le dossier retransmet a ses fils
        }
    }

    public void ajouter(Element e) {
        enfants.add(e);
    }

    public void supprimer(Element e) {
        enfants.remove(e);
    }

    public Element obtenir(int i) {
        return enfants.get(i);
    }
}
