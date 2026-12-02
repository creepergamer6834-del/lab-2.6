public class Triangle extends Polygon {
    private double base;
    private double height;

    public Triangle(int base, int height) {
        super(3);
        this.base = checkNegative(base);
        this.height = checkNegative(height);
    }

    public Triangle() {
        super(3);
        this.base = 3.0;
        this.height = 4.0;
    }

    public void setBase(int base) {
        this.base = checkNegative(base);
    }

    public void setHeight(int height) {
        this.height = checkNegative(height);
    }

    public double getArea() {
        return 0.5 * base * height;
    }

    public String toString() {
        return super.toString() + " This shape is a triangle with base "
                + base + ", height " + height + ", and area " + getArea() + ".";
    }
}