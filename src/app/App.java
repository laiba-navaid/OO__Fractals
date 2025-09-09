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
        // The window (Title bar, close button, border)
        JFrame frame = new JFrame("Laiba Navaid Canvas"); // Creates a new window (frame). The text becomes the title at the top of the window.
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Without this, the window may close but the program might keep running in the background.
        frame.setSize(400, 400); // This is how big your window will appear.
        frame.add(canvas); // Adds a component (your canvas, usually a JPanel) into the window. That’s where ur drawing or UI will appear. Without adding, the frame would just stay empty gray.
        frame.setVisible(true); // Makes the window actually appear on the screen. If false, the window is created in memory but never shown.

        System.out.println("\nProgram completed successfully.");
        //**Important: The program does not stop here. Swing keeps running its event loop in the background so the window stays open.

    }
}

