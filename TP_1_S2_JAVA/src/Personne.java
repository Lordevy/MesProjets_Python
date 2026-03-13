public class Personne {

    private boolean masculin;
    private int nbEnfants;
    private String prenom;
    private String nom;

    private Personne pere;
    private Personne conjoint;
    private Personne[] enfant;

    // mess constructeursss

    public Personne (String nom, String prenom, boolean masculin ){
        this.nom = nom;
        this.prenom = prenom;
        this.nbEnfants = 0;
        this.masculin = masculin;
        this.pere = null;
        this.conjoint = null;
        this.enfant = null;
    }


    //: je crée  des lien
     public  boolean setConjoint(Personne c){
        if(this.conjoint != null || c ==null || c.conjoint != null){
            return false;
        }
        this.conjoint = c;
        c.conjoint = this;

        Personne [] lien_Enfant = new Personne[20];
            enfant =  lien_Enfant;
            c.enfant = lien_Enfant;
        return true;
     }


     public  boolean setPere (Personne p){
        if(this.pere != null  || p == null || !p.masculin ){
            return false;
        }
        this.pere = p;
        p.enfant[p.nbEnfants] = this;
         // j'inncrémente le nombre d'enfants pour les deux parents
        p.nbEnfants++;
        p.conjoint.nbEnfants++;

        return true;
     }

     // mes gueters

    public String getNom() {return nom;}
    public  String getPrenom() {return prenom;}
    public boolean estHomme() {return masculin;}
    public Personne getPere() {return pere;}
    public Personne getConjoint() {return conjoint;};
    public Personne[] getEnfant() {return enfant;}


    public Personne getMere(){
        if(this.pere != null){
            return this.pere.getConjoint();
        }
        return null;
    }


    public Personne[] getEnfants() {
        //  retourne mon tableau avec la talle exacte

        if(this.enfant == null) return new Personne[0];
        Personne[] resultat = new Personne[this.nbEnfants];
        for(int i = 0; i < this.nbEnfants; i++){
            resultat[i] = this.enfant[i];
        }
        return resultat;

    }

    public Personne[] getFreresEtSoeurs(){
        if(this.enfant == null) return new Personne[0];
        // Taille exacte : nbEnfants du père moins soi-même [cite: 96]
        Personne[] fratrie = new Personne[this.pere.nbEnfants - 1];
        int j = 0;
        for (Personne enfant : this.pere.getEnfants()) {
            if (enfant != this) {
                fratrie[j++] = enfant;
            }
        }
        return fratrie;

    }

    public Personne getGrandPereMaternel() {
       return this.getMere().getPere();
    }

    public Personne getGrandPerePaternel() {
        Personne p = getPere();
        return (p != null) ? p.getPere() : null;
    }

    public Personne getGrandMereMaternnelle(){
        return(getMere() != null) ? getMere().getMere() : null;

    }

    public  Personne getGrandMerePaternelle(){
        return(getMere() != null) ? getPere().getMere() : null;
    }


    public void afficher(){
        String titre = masculin ? "M." : "Mme.";
        System.out.println(titre + " " + nom + " " + prenom);
    }


}




