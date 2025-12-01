public class Rectangle {
    private final double lado1;
    private final double lado2;

    public Rectangle(double lado1, double lado2){
        this.lado1 = lado1;
        this.lado2 = lado2;
    }
    public Rectangle(double lados){
        this.lado1 = lados;
        this.lado2 = lados;
    }
    public double square(){
        return lado1 * lado2;
    }
}
