public class Polygone_1 {
    protected int nbCotes;
    protected Point [] lesSommets;

    public Polygone_1(){
        this.nbCotes=0;
        lesSommets = new Point[0];
    }

    public Polygone_1(Point[] tab){
        this.lesSommets = tab;
        this.nbCotes = tab.length;

    }


    public double perimetre (){
        double res = 0.0;
        for (int i=0; i<this.lesSommets.length-1;i++){
            res +=this.lesSommets[i].distanceTo(this.lesSommets[i+1]);
        }
        res +=this.lesSommets[this.lesSommets.length-1].distanceTo(this.lesSommets[0]);
        return res;
    }








}
