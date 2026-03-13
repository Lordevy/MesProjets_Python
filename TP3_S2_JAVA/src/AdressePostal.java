
import java.io.*;
import java.util.*;

/**
 * 
 */
public class AdressePostal extends Cordonnee {
    private String NumVoie;
    private String rue;
    private String codePostal;
    private String commune;

    public AdressePostal(String NumVoie, String rue, String codePostal, String commune){
        this.NumVoie = NumVoie;
        this.rue = rue;
        this.codePostal = codePostal;
        this.commune = commune;

    }

    @Override
    public String recapitule() {
        return "Adresse : " + rue + ", " + codePostal + " " + NumVoie + " (" + commune + ")";
    }
}