public class Main
{
    public static void main(String[] args)
    {
        Point p3,p4;
        Personne p1,p2;
        p1 = new Personne("Jean","Dupont");
        p2 = new Personne("Jean","Dupont");
        p3 = new Point(4,5);
        p4 = new Point(4,5);
       // System.out.println(p1);
        //System.out.println(p1==p2);
        System.out.println(p3);
        System.out.println(p3==p4);
        //System.out.println(p1.equals(p2));
    }
}