public class Square implements Shape {
    private final double lado;

    public Square(double lado) {
        this.lado = lado;
    }

    @Override
    public double surfaceArea() {
        return lado * lado;
    }
}