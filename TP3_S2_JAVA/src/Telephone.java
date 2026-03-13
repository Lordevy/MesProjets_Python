
import java.io.*;
import java.util.*;

public class Telephone extends Cordonnee {
    private  int indicatif;
    private String numero;


    public Telephone(int indicatif, String numero) {
        this.indicatif = indicatif;
        this.numero = numero;
    }

    @Override
    public String recapitule(){
        return "Telephone: +" + indicatif + " " + numero;
    }

}