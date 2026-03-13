import java.awt.Point;

public class Polygone {
    // cadeau
    private Pixel[] sommets;
    
    public Polygone() {
        // cadeau
        sommets = new Pixel[3];
        sommets[0] = new Pixel(100,100);
        sommets[1] = new Pixel(100,200);
        sommets[2] = new Pixel(200,100);
    }
    
    public Polygone(Pixel[] tabPix) {
        this.sommets = new Pixel[tabPix.length];
        for(int i = 0; i< tabPix.length; i++){
            this.sommets[i]= new Pixel(tabPix[i]);
        }

    }
    
    public Polygone(Polygone poly){
        this(poly.sommets);

    }
    
    public Polygone(PilePixel pp) {
        this.sommets = pp.toPixelArray();
        
    }
    
    public void translater(int dx, int dy) {
        for (Pixel p : sommets){
            p.translater(dx, dy);
        }

    }
    
    public Polygone resultatTranslation(int dx, int dy){
        Polygone res = new Polygone(this);
        res.translater(dx, dy);
        return res;

    }
    
    public Pixel[] getPixels()
    {
       return this.sommets;
    }
    
    public String toString() {
        String s ;
        s = new String();
        for(Pixel p : sommets) {
            s += p + " ";
        }
        return s;
    }
}
