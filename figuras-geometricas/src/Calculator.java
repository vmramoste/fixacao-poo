public class Calculator {
    private double areaTotal = 0;
    private double areaCirculos = 0;
    private double areaQuadrados = 0;
    private double areaRetangulos = 0;

    public void sumSurfaceArea(Shape shape) {
        double area = shape.surfaceArea();
        areaTotal += area;

        // Identifica polimorfismo
        if (shape instanceof Circle) {
            areaCirculos += area;
        } else if (shape instanceof Square) {
            areaQuadrados += area;
        } else if (shape instanceof Rectangle) {
            areaRetangulos += area;
        }
    }

    public double getAreaTotal() {
        return areaTotal;
    }

    public double getAreaCirculos() {
        return areaCirculos;
    }

    public double getAreaQuadrados() {
        return areaQuadrados;
    }

    public double getAreaRetangulos() {
        return areaRetangulos;
    }

    public void mostrarSomas() {
        System.out.println("\n=== Resultados das Áreas ===");
        System.out.printf("Área dos círculos: %.2f%n", areaCirculos);
        System.out.printf("Área dos quadrados: %.2f%n", areaQuadrados);
        System.out.printf("Área dos retângulos: %.2f%n", areaRetangulos);
        System.out.printf("Área total: %.2f%n", areaTotal);
    }
}