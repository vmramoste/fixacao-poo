/*
 * Exercício de POO: Classe Fraction para operações com frações
 * Multiplicação de frações seguindo regra: (a/b) × (c/d) = (a*c)/(b*d)
 */
public class Main {
    public static void main(String[] args) {
        var scanner = new java.util.Scanner(System.in);
        // Instanciar as duas frações
        Fraction fracao1 = new Fraction();
        Fraction fracao2 = new Fraction();
        // Atribuir os valores
        System.out.println("Digite o numerador da fração 1: ");
        fracao1.numerador = scanner.nextInt();
        System.out.println("Digite o denominador da fração 1: ");
        fracao1.denominador = scanner.nextInt();
        System.out.println("Digite o numerador da fração 2: ");
        fracao2.numerador = scanner.nextInt();
        System.out.println("Digite o denominador da fração 2: ");
        fracao2.denominador = scanner.nextInt();
        // Multiplicando
        Fraction resultado = fracao1.multiplicar(fracao2);
        System.out.println("O resultado da multiplicação é " + resultado.numerador + "/" + resultado.denominador);
        scanner.close();
    }
}