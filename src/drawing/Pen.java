package drawing;

import geometry.Point;

public class Pen {
    private Point position; // Current position of Pen
    private String type;
    private String color;
    private boolean isVisible;
    private int size;

    private Canvas cnvs;


    // Parameterized Constructor
    public Pen(Point position, String type, String color, boolean isVisible, int size,Canvas cnvs) {
        this.position = position;
        //this.position = new Point(0, 0);
        this.type = type;
        this.color = color;
        this.isVisible = isVisible;
        this.size = size;
        this.cnvs = cnvs;
    }

    //to access/read values safely later
    public Point getPosition() {
        return position;
    }

    public String getType() {
        return type;
    }

    public String getColor() {
        return color;
    }

    public boolean getIsVisible() {
        return isVisible;
    }

    public int getSize() {
        return size;
    }

    public void display() {
        System.out.println(position);
        System.out.println(type);
        System.out.println(color);
        System.out.println(isVisible);
        System.out.println(size);
    }


    // Move pen to a new point (without drawing a line)
    public void moveTo(float x, float y) {
        this.position = new Point(x,y); // Update pen position.
    }

    // Draw a line from current position to z
    public void lineTo(float x, float y) {
        Point newPoint = new Point(x,y);
        cnvs.addLine(this.position, newPoint);
        this.position = newPoint; // Update pen position
    }

    //Draw line btw two points
    public void lineTo(Point z1, Point z2) {
        System.out.print("drawing.Pen drew line form");
        z1.display();
        System.out.print("to");
        z2.display();
        System.out.println();
    }

    //public void draw() {}

    //public void write() {}

}
