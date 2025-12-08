import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.println("=== CALCULADORA DE ÁREAS ===\n");

        int opcao;
        do {
            System.out.println("\nEscolha a forma geométrica:");
            System.out.println("1 - Círculo");
            System.out.println("2 - Quadrado");
            System.out.println("3 - Retângulo");
            System.out.println("4 - Ver resultados");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1: // Círculo
                    System.out.print("Digite o raio do círculo: ");
                    double raio = scanner.nextDouble();
                    Circle circulo = new Circle(raio);
                    calculator.sumSurfaceArea(circulo);
                    System.out.printf("Área calculada: %.2f%n", circulo.surfaceArea());
                    break;

                case 2: // Quadrado
                    System.out.print("Digite o lado do quadrado: ");
                    double lado = scanner.nextDouble();
                    Square quadrado = new Square(lado);
                    calculator.sumSurfaceArea(quadrado);
                    System.out.printf("Área calculada: %.2f%n", quadrado.surfaceArea());
                    break;

                case 3: // Retângulo
                    System.out.print("Digite a base do retângulo: ");
                    double base = scanner.nextDouble();
                    System.out.print("Digite a altura do retângulo: ");
                    double altura = scanner.nextDouble();
                    Rectangle retangulo = new Rectangle(base, altura);
                    calculator.sumSurfaceArea(retangulo);
                    System.out.printf("Área calculada: %.2f%n", retangulo.surfaceArea());
                    break;

                case 4: // Ver resultados
                    calculator.mostrarSomas();
                    break;

                case 0: // Sair
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}