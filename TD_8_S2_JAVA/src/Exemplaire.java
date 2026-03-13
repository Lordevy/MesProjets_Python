import java.util.ArrayList;
import java.util.List;

public class Exemplaire {
    private String codeBarre;
    private boolean disponible;
    private List<Pret> lesPrets = new ArrayList<>();

    public Exemplaire(String codeBarre, boolean disponible) {
        this.codeBarre = codeBarre;
        this.disponible = disponible;
    }

    public boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void addPretExemplaire(Pret p) {
        this.lesPrets.add(p);
    }
}