public class Pret {
    private String datePret;
    private Exemplaire lExemplaire;
    private Adherent lAdherent;

    public Pret() {
        this.datePret = "06/03/2026"; // Date du jour
    }

    // Cette méthode doit accepter un objet Exemplaire et un objet Adherent
    public void definePret(Exemplaire ex, Adherent ad) {
        this.lExemplaire = ex;
        this.lAdherent = ad;
    }
}