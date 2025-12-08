public class Rectangle implements Shape {
    private final double lado1;
    private final double lado2;

    public Rectangle(double lado1, double lado2) {
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    @Override
    public double surfaceArea() {
        return lado1 * lado2;
    }
}