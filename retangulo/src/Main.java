/*
 * POO: Classe Rectangle com encapsulamento e imutabilidade
 * Dois construtores: um para quadrados (lado único), outro para retângulos
 * Atributos 'final' garantem que lados não mudam após criação
 * Método square() retorna área calculada (lado1 × lado2)
 */
public class Main{
    public static void main(String[] args) {
        var scanner = new java.util.Scanner(System.in);
        System.out.println("Digite o lado 1 do retângulo: ");
        double lado1 = scanner.nextDouble();
        System.out.println("Digite o lado 2 do retângulo: ");
        double lado2 = scanner.nextDouble();
        Rectangle retangulo = (lado1 == lado2) ? new Rectangle(lado1) : new Rectangle(lado1, lado2);
        System.out.println("A área do retângulo é " + retangulo.square());
    }
}