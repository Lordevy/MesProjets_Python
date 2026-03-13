import java.util.ArrayList; // Pour pouvoir utiliser ArrayList
import java.util.List;      // Pour pouvoir utiliser List

public class Application {
    public static void main(String[] args) {
        // --- INITIALISATION (Le catalogue) ---
        List<Oeuvre> catalogue = new ArrayList<>();

        Oeuvre o1 = new Oeuvre("Le Petit Prince");
        o1.addExemplaire(new Exemplaire("EXE-01", false)); // Indisponible
        o1.addExemplaire(new Exemplaire("EXE-02", true));  // Disponible

        catalogue.add(o1);
        Adherent jean = new Adherent("Jean");

        // --- DÉBUT DE LA SÉQUENCE ---
        String titreSaisi = "Le Petit Prince"; // Simule la saisie utilisateur
        Oeuvre oeuvreTrouvee = null;

        // 1 & 2 : boucle loop (chercheOeuvreTitreDonne)
        for (Oeuvre o : catalogue) {
            if (o.getTitre().equals(titreSaisi)) {
                oeuvreTrouvee = o;
                break;
            }
        }

        // Bloc "opt" (si l'œuvre existe)
        if (oeuvreTrouvee != null) {

            // 4 & 5 : verifierExemplaireDisponible()
            Exemplaire ex = oeuvreTrouvee.verifierExemplaireDisponible();

            // Bloc "alt" (Si un exemplaire est trouvé)
            if (ex != null) {
                // 8 : create Pret
                Pret p = new Pret();

                // 9 : definePret
                p.definePret(ex, jean);

                // 10 : addPretExemplaire
                ex.addPretExemplaire(p);
                ex.setDisponible(false);

                // 11 : addPretAdherent
                jean.addPretAdherent(p);

                // 15 : afficher("Prêt enregistré")
                oeuvreTrouvee.afficher("Prêt enregistré avec succès !");
            }
            else {
                // 16 : [else] afficher("Pas d'exemplaire disponible")
                oeuvreTrouvee.afficher("Désolé, pas d'exemplaire disponible.");
            }
        }
    }
}