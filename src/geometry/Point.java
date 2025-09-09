package geometry;

// Class Point - represents a 2D point with x and y coordinates P(x,y)
public class Point {
    private float x; // x co-ordinate
    private float y; // y co-ordinate

    // Default Constructor (initialization)
    public Point() {
        this.x = 0; // at origin
        this.y = 0; // at origin
    }

    // Parameterized Constructor sets initial values
    public Point(float x, float y) {
        this.x = x;
        this.y = y;
    }

    //Cloning
    Point(Point copy) {
        this.x = copy.x;
        this.y = copy.y;
    }

    //to access/read value safely later
    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    //**(Optional)**
    //to change/update the value
    public void setX(float x ) { //(Point other) in the parameter
        this.x = x; //this.x = other.x; this.y = other.y;
    }

    public void setY(float y) {
        this.y = y;
    } // If we do the above commented steps then we won't need it.

    // Combined Setter for Both x and y
    // Demonstrates method overloading
    public void set(float x, float y) {
        this.x = x;
        this.y = y;
    }

    // Add Two Points and Return a New One
    public Point add(Point other) {
        return new Point(this.x + other.x, this.y + other.y );
    }

    public Point sub(Point other) {
        return new Point(this.x - other.x, this.y - other.y);
    }

    // We will need it to print sout(obj)
    // Override toString() for Better Print Output
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    public Point copy() {
        return new Point(this.x, this.y);
    }

    public void display() {
        System.out.println("(" + x + ", " + y + ")");
    }


}
