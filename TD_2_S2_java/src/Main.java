public class Main {
    public static void main(String args[]) {

        Point A = new Point();
        Point B = new Point();

        System.out.print("Coordonnée du point A : ");
        A.print();

        System.out.print("Coordonnée du point B : ");
        B.print();

        System.out.println("Distance entre les 2 points : " + A.distanceTo(B));

        System.out.print("Déplacement du point B : ");
        B.move(0, -1);

        System.out.print("Coordonnée du point B : ");
        B.print();

        System.out.println("Distance entre les 2 points : " + A.distanceTo(B));
    }
}