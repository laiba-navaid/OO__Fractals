package drawing;

import geometry.Point;
import geometry.Line;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

public class Canvas extends JPanel { // JPanel --> The drawing area inside the window

    private List<Line> lines = new ArrayList<>();


    public void addLine(Point p1, Point p2) {
        lines.add( new Line(p1, p2) );
        System.out.println("Line from (" + p1.getX() + ", " + p1.getY() + ") to (" + p2.getX() + ", " + p2.getY() + ")");
        repaint(); // ask Swing to call paintComponent() soon. ---> Refreshes the panel (screen)
    }


    // Drawing a square
    @Override
    protected void paintComponent(Graphics g) { // It's where you do ur drawing
        super.paintComponent(g);// wiping the board
        // Iterator (advanced for loop OR for-each loop)
        // "lines" is a list of "Line" Objects. Each Line has two points: start and end. The loop goes through every "Line" in the list and draws it.
        for (Line line : lines) { // "For each Line inside the collection lines, take it out one by one and call it line."
            // drawing a line between two points
            // (int) --> converts from float to int, since drawing only works with integers.
            g.drawLine( (int) line.startPoint.getX(), (int) line.startPoint.getY(), (int) line.endPoint.getX(), (int) line.endPoint.getY() );
        }
    }

}

