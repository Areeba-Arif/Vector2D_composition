package Test;

import point2d.Point2D;
import vector2d.Vector2D;

public class Program {
    public void run(){
        Point2D p1 = new Point2D(10 , 14);
        Point2D p2 = new Point2D(1.4 , 9);
        Vector2D v0 = new Vector2D(p1 , p2);            // using (Point2D, Point2D)
        Vector2D v1 = new Vector2D(5, 7);       // using (dx, dy)

        System.out.println("v0 : " + v0 + "\nv1 : " + v1);
        p1.setX(4.3);
        System.out.println(p1);
        p2.setY(5.6);
        System.out.println(p2);
        System.out.println(v1.getStart());
        System.out.println(v0.getEnd());
        System.out.println(p1.getY());
        v0.setStart(new Point2D(1 , 2));
        v1.setEnd(new Point2D(30.9 , 3));
        System.out.println("ADDITION: " + v0.add(v1));
        System.out.println("SUBTRACTION: " + v0.sub(v1));
        System.out.println("MULTIPLICATION: " + v0.mul(4));
        System.out.println("DOT PRODUCT: " + String.format("%.2f", v0.dotProduct(v1)));
        System.out.println("CROSS PRODUCT: " + String.format("%.2f" , v0.crossProduct(v1)));
        System.out.println("NORMALIZE: " + v0.normalize());








    }
}
