import java.lang.Math;
public class Point {
    private double x;
    private double y;

    public Point()
    {
        this.x=0;
        this.y=0;

    }

    public Point (double x, double y ){
        this.x=x;
        this.y=y;
    }
    public double getX(){
        return this.x;
    }
    public double getY(){
        return this.y;
    }

    public void move (double dx, double dy){
        this.x +=dx;
        this.y +=dy;
    }
    public double distanceTo (Point another ){
        return Math.sqrt(Math.pow(this.x - another.getY(),2) + Math.pow(this.y - another.getY(), 2 ));
    }

    public void print () {
        System.out.println("("+ this.x +", "+this.y+")");

    }

    @Override
    public String toString() {
        return this.x + " " + this.y;
    }
}