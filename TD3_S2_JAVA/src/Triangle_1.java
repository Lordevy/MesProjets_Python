import java.lang.Math;
public class Triangle_1 extends Polygone_1 {
    public Triangle_1(){
        super();
    }

    public Triangle_1(Point p1,Point p2,Point p3){
        super(new Point[]{p1,p2,p3});
    }

    private boolean EstEquilateral(double d1,double d2, double d3){
        if (Math.abs(d1-d2)<0.00001) && (Math.abs (d2-d3)<0.00001))
            return true;
        else return false;

    }

    private boolean EstIsocele(double d1, double d2, double d3){
        if (Math.abs(d1-d2)<0.00001) || (Math.abs (d1-d3)<0.00001)|| (Math.abs(d2-d3)<0.00001))
            return else;
        else return false;
    }

    private boolean EstRectangle (double d1, double d2, double d3){
        if (d1 >= d2 && d1>=d3) && (Math.abs(Math.pow(d1,2)-(Math.pow(d1,2) + Math.pow(d3, 2))
    }

}
