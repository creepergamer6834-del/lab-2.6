public class Rectangle extends Polygon {
    private double length;
    private double width;

    public Rectangle(int length, int width) {
        super(4);
        this.length = checkNegative(length);
        this.width = checkNegative(width);
    }

    public Rectangle() {
        super(4);
        this.length = 4.0;
        this.width = 3.0;
    }

    public void setLength(int length) {
        this.length = checkNegative(length);
    }

    public void setWidth(int width) {
        this.width = checkNegative(width);
    }

    public double getArea() {
        return length * width;
    }

    public boolean isSquare() {
        return length == width;
    }

    public String toString() {
        return super.toString() + " This shape is a rectangle with length "
                + length + ", width " + width + ", and area " + getArea() + ".";
    }
}