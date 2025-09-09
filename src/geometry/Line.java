package geometry;

public class Line { // ==Why should it be static??== acc to miss program
    public Point startPoint; // P(x1,y1)
    public Point endPoint; // Q(x2,y2)
    //public String color;


    public Line(Point startPoint, Point endPoint) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
    }

    // Getter and Setter for startPoint
    public Point getStartPoint() {
        return startPoint;
    }

    public void setStartPoint(Point startPoint) {
        this.startPoint = startPoint;
    }

    // Getter and Setter for endPoint
    public Point getEndPoint() {
        return endPoint;
    }

    public void setEndPoint(Point endPoint) {
        this.endPoint = endPoint;
    }

    //Getter and Setter for Color
    // public String getColor() {
    //     return color;
    // }
    // public void setColor(String color) {
    //     this.color = color;
    // }

    // Display method
    public void display() {
        //System.out.print("Line from ");
        //startPoint.display();
        //System.out.print(" to ");
        //endPoint.display();
        //System.out.println();

        // ==OR==
        System.out.println("Line draw from (" + getStartPoint() + "to" + getEndPoint() );
    }

}
