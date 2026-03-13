public class Personne {
    private String nom;
    private String prenom;
    public Personne(String n, String p)
    {
        this.nom = n;
        this.prenom = p;
    }

    public String toString(){
        return this.nom + " " + this.prenom;
    }

    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (!(obj instanceof Personne)){
            return false;
        }

        final Personne other = (Personne)obj;
        if((this.nom == other.nom ) && (this.prenom == other.prenom)){
            return true;
        }

            return false;

    }




}
