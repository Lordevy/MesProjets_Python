
import java.io.*;
import java.util.ArrayList;

import java.util.List;
public class Contact {
    private String nom;
    private String prenom;
    private List<Cordonnee> mesCoordonnees;

    public Contact(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        this.mesCoordonnees = new ArrayList<>();
    }

    public String getNom(){
        return nom;

    }

    private String getPrenom(){
        return prenom;

    };


    public void ajouterCordonnee(Cordonnee c){
        this.mesCoordonnees.add(c);
    }

    public List<Cordonnee> getCordonnees(){
        return mesCoordonnees;
    }


    public void afficherContact() {
        System.out.println("Contact : " + prenom + " " + nom);
        for (Cordonnee c : mesCoordonnees) {
            // Appelle la méthode de récapitulation de chaque type de coordonnée
            System.out.println("- " + c.recapitule());
        }
    }

}