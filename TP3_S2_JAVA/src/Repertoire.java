import java.util.ArrayList;
import java.util.List;

public class Repertoire {
    private List<Contact> lesContacts;

    public Repertoire() {
        this.lesContacts = new ArrayList<>();
    }

    /**
     * Recherche un contact par son nom et prénom.
     * @return le contact trouvé ou null s'il n'existe pas.
     */
    public Contact rechercherContact(String nom, String prenom) {
        for (Contact c : lesContacts) {
            if (c.getNom().equalsIgnoreCase(nom) && c.getPrenom().equalsIgnoreCase(prenom)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Crée un contact s'il n'existe pas déjà.
     *
     */
    public boolean creerContact(String nom, String prenom) {
        if (rechercherContact(nom, prenom) == null) {
            Contact nouveau = new Contact(nom, prenom);
            lesContacts.add(nouveau);
            return true; // Création réussie
        }
        System.out.println("Erreur : Le contact " + nom + " " + prenom + " existe déjà.");
        return false;
    }

    /**
     * Ajoute une coordonnée à un contact existant.
     */
    public void ajouterCordonneeAContact(String nom, String prenom, Cordonnee coord) {
        Contact c = rechercherContact(nom, prenom);
        if (c != null) {
            c.ajouterCordonnee(coord);
        } else {
            System.out.println("Contact introuvable.");
        }
    }

    public void afficherTout() {
        System.out.println("===== MON REPERTOIRE =====");
        for (Contact c : lesContacts) {
            c.afficherContact();
            System.out.println("-------------------------");
        }
    }
}