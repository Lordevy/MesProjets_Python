 

 

public class Pixel {
    
    private int x;
    private int y;
    
    public Pixel() {
        this.x =0;
        this.y =0;

    }
    
    public Pixel(int vx, int vy) {
        this.x = vx;
        this.y = vy;



        
    }
    
    public Pixel(Pixel p) {
        this.x = p.x;
        this.y = p.y;

    }

    public int getX(){
        return x;


    }
    
    public int getY(){
        return y;

    }
    
    public void translater(int dx, int dy) {
        this.x += dx;
        this.y += dy;

    }
    
    public Pixel resultatTranslation(int dx, int dy){
        return new Pixel(this.x + dx,this.y + dy);

    }
    
    public String toString(){
        return "("+x+","+y+")";

    }
}
