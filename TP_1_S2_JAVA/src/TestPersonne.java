public class TestPersonne {

    public static void main ( String [] args ) {
        Personne p1 = new Personne(" Dupont ", " Victor ", true);
        Personne p2 = new Personne(" Delarue ", " Elise ", false);
        Personne p3 = new Personne(" Dupont ", " Renee ", false);
        Personne p4 = new Personne(" Durant ", " Paul ", true);
        Personne p5 = new Personne(" Dunord ", " Francine ", false);
        Personne p6 = new Personne(" Durant ", " Bernard ", true);
        Personne p7 = new Personne(" Durant ", " Philippe ", true);
        Personne p8 = new Personne(" Durant ", " Pierre ", true);
        Personne p9 = new Personne(" Durant ", " Patricia ", false);
        Personne p10 = new Personne(" Durant ", " Perrine ", false);
        p1.setConjoint(p2);
        p3.setPere(p1);
        p3.getMere().afficher(); // affiche Mme . Delarue Elise
        p4.setConjoint(p5);
        p6.setPere(p4);
        p6.setConjoint(p3);
        p7.setPere(p6);
        p8.setPere(p6);
        p9.setPere(p6);
        p10.setPere(p6);
        p8.getGrandPereMaternel().afficher(); // M . Dupont Victor
        Personne[] lesEnfantsDeBernard = p6.getEnfants();
        System.out.println(" Les ␣ enfants ␣ de ␣ Bernard : ");

        for ( Personne p : lesEnfantsDeBernard ) {
            p . afficher ();
        }
/* Les enfants de Bernard :
M . Durant Philippe
M . Durant Pierre
Mme . Durant Patricia
Mme . Durant Perrine */
        System.out.println ( " Les ␣ enfants ␣ de ␣ Renee : " );
        for ( Personne p : p3 . getEnfants ()) {
            p . afficher ();
        }
        System.out.println ( " Les ␣ feres ␣ et ␣ soeurs ␣ de ␣ Pierre : " );
        for ( Personne p : p8 . getFreresEtSoeurs ()) {
            p . afficher ();
        }
        System.out.println( " la ␣ grand ␣ mere ␣ paternelle ␣ de ␣ Patricia ␣ : ␣ ");
        p9.getGrandMerePaternelle().afficher();
    }
}

