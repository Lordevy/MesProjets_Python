import java.util.GregorianCalendar;

public class Main {
    public static void main(String[] args) {
        // 1 Création du répertoire
        Repertoire monRepertoire = new Repertoire();

        System.out.println("--- Test de création des contacts ---");
        // 2 Création de contacts (Test de l'unicité)
        monRepertoire.creerContact("Bichall", "Taty");
        monRepertoire.creerContact("Dupont", "Jean");
        monRepertoire.creerContact("Bichall", "Taty"); // Doit afficher une erreur

        System.out.println("\n--- Ajout de coordonnées ---");
        // 3 Création de différentes coordonnées
        // Test Téléphone
        Telephone tel = new Telephone("33", "0612345678");
        monRepertoire.ajouterCordonneeAContact("Bichall", "Taty", tel);

        // Test Email
        Email mail = new Email("taty.b@univ.fr");
        monRepertoire.ajouterCordonneeAContact("Bichall", "Taty", mail);

        // Test Adresse Postal
        AdressePostal adresse = new AdressePostal("12 rue des Lilas", "75000", "Paris", "France");
        monRepertoire.ajouterCordonneeAContact("Dupont", "Jean", adresse);

        System.out.println("\n--- Affichage final du répertoire ---");
        // 4 Affichage de tous les contacts et leurs coordonnées
        monRepertoire.afficherTout();
    }
}