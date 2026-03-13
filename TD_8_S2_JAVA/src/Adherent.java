import java.util.ArrayList;
import java.util.List;

public class Adherent {
    private String nom;
    private String adresse;
    private List<Pret> sesPrets = new ArrayList<>();

    public Adherent(String nom, String adresse) {
        this.nom = nom;
        this.adresse = adresse;
    }

    public void addPretAdherent(Pret p) {
        this.sesPrets.add(p);
    }
}