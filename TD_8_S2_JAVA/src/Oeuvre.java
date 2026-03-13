import java.util.ArrayList;
import java.util.List;

public class Oeuvre {
    private String titre;
    private List<Exemplaire> lesExemplaire = new ArrayList<>();

    // CORRECTION : Ajoute "String titre" entre les parenthèses
    public Oeuvre(String titreSaisi){
        this.titre = titreSaisi;
    }

    public String getTitre(){
        return titre;
    }

    public Exemplaire verifierExemplaireDisponible(){
        for(Exemplaire exemplaire : lesExemplaire){
            // Vérifie que la méthode getDisponible() existe bien dans la classe Exemplaire
            if(exemplaire.getDisponible()){
                return exemplaire;
            }
        }
        return null;
    }

    public void afficher(String message){
        System.out.println(message);
    }

    public void addExemplaire(Exemplaire exemplaire){
        this.lesExemplaire.add(exemplaire);
    }
}