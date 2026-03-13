public class PilePixel {
    private Pixel[] data;
    private int capacite;
    private int last;
    
/*
	Constructeur par défaut (capacité 10)
*/
    public PilePixel(){
        this.capacite = 10; //
        this.data = new Pixel[10];
        this.last = 0;
        
    }

/*
	Constructeur paramétrique
*/
    public PilePixel(int c) {
        this.capacite = c;
        this.data = new Pixel[c];
        this.last = 0;

            
    }
    
/*
	Constructeur par recopie en profondeur
*/
    public PilePixel(PilePixel pp) {
        this.capacite = pp.capacite;
        this.data = new Pixel[this.capacite];
        this.last = pp.last;
        for (int i=0; i<last; i++){
            this.data[i] = new Pixel(pp.data[i]);
        }
    }
    
    
    public boolean estVide() {
        return last == 0;

    }
    
    public boolean estPleine() {
        return last == capacite;

    }
    
    public Pixel depiler() {
        if(!estVide()){
            return data[--last];
        }
        return null;

         // A completer
    }
    
    public boolean empiler(Pixel p) {
        if(!estPleine()){
            data[last++] = p;
            return true;
        }
        return false;
    }
    public void afficher() {


    }
    
    public Pixel[] toPixelArray() {
        Pixel[] tab = new Pixel[last];
        for(int i = 0; i < last;i++){
            tab[i] = new Pixel(this.data[i]);
        }
        return tab;
    }
}
