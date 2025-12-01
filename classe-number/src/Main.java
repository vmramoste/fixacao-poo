/*
 * POO: Classe Number com métodos de instância e estáticos
 * increment modifica o objeto atual, add estático cria novo objeto com soma
 * Contador estático rastreia instâncias; static add melhora semântica mas mantém
 * mesma eficiência em criação de objetos
 */

public class Main{

    public static void main(String[] args) {
        var scanner = new java.util.Scanner(System.in);
        int opcao = 0;
        System.out.println("Digite o número inicial: \n");
        double numeroInicial = scanner.nextDouble();
        Number numero = new Number(numeroInicial);
        do{
            System.out.println("Digite 1 para realizar um incremento no número inicial, 2 para realizar uma soma de 2 números, ou qualquer outra tecla para sair.\n");
            opcao = scanner.nextInt();
            if(opcao == 1){
                numero.increment();
            }else if(opcao == 2){
                System.out.println("Separados por um enter, digite os dois números a serem somados.\n");
                double numero1 = scanner.nextDouble();
                Number objetoNumero1 = new Number(numero1);
                double numero2 = scanner.nextDouble();
                Number objetoNumero2 = new Number(numero2);
                Number resultado = Number.add(objetoNumero1, objetoNumero2);
                System.out.println("O resultado é " + resultado.getNumero());
            }else{
                System.out.println("Saindo...");
            }
        }while(opcao == 1 || opcao == 2);
        System.out.println("Foram criados " + Number.getQuantidadeObjetos() + " objetos.");
        System.out.println("O número final do objeto inicial foi " + numero.getNumero());
    }
}