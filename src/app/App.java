package app;

import geometry.Point;
import drawing.Canvas;
import drawing.Pen;

import javax.swing.JFrame;

public class App {
    public void run() {

        // Create Point Object
        Point P = new Point();
        P.setX(1);
        P.setY(2);
        P.display();
        P.set(10,20);
        P.display();
        Point Q = new Point(30,40);
        Point R = P.add(Q); // R = P + Q
        Point S = P.sub(Q); // S = P - Q
        R.display();
        S.display();

        System.out.println(P.copy());//it will give garbage value unless there is toString() method
        // ==OR==
        Point C = P.copy();
        C.display();

        System.out.println("Initial: " + "(" + P.getX() + "," + P.getY() + ")");
        P.setX(50);
        P.setY(60);
        System.out.println("Updated value: " + "(" + P.getX() + "," + P.getY() + ")");

        // Create Canvas
        Canvas canvas = new Canvas();
        // Create Pen
        Pen pen = new Pen(P,"Pointer", "Blue", false, 2,canvas);
        pen.display();

        pen.moveTo(100, 100);
        pen.lineTo(200, 100);
        pen.lineTo(200, 200);
        pen.lineTo(100, 200);
        pen.lineTo(100, 100);

        // JFrame will be in main
        JFrame frame = new JFrame("Laiba Navaid Canvas");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.add(canvas);
        frame.setVisible(true); //if false then nothing shows

        System.out.println("\nProgram completed successfully.");

    }
}

