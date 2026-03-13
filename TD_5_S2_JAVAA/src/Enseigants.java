import java.util.Date;

public class Enseigants {
    private String nom;
    private String prenom;
    private String tel;
    private Date DatePF;
    private String mail;
    private int indice;
    private List<Matières> matieres;


    public  Enseigants( String nom, String prenom,String tel, Date DatePF, String mail, int indice){
        this. nom =nom;
        this.prenom = prenom;
        this.tel = tel;
        this.DatePF = DatePF;
        this.mail = mail;
        this.indice = indice;
        this.matieres = new ArrayList<>();
    }

    public void ajouterMatiere(Matières matrice){
        matieres.add(matieres);
    }
}
