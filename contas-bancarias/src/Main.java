/*
 * POO: Classe abstrata Account como base para tipos específicos de conta
 * CheckingAccount (1%) e SavingsAccount (3%) implementam comportamentos específicos
 * Account abstrata previne instanciação direta - apenas conceitos concretos existem
 */

public class Main {
    public static void main(String[] args) {
        double saldoInicial;
        var scanner = new java.util.Scanner(System.in);
        System.out.println("Você está cadastrando uma conta corrente, qual o saldo incial? ");
        saldoInicial = scanner.nextDouble();
        CheckingAccount contaCorrente = new CheckingAccount(saldoInicial);
        System.out.println("Atualizando saldo...");
        contaCorrente.updateBalance();
        System.out.println("Seu novo saldo é de " + contaCorrente.getBalance() + " Reais.");

        System.out.println("Você está cadastrando uma conta poupança, qual o saldo incial? ");
        saldoInicial = scanner.nextDouble();
        SavingsAccount contaPoupanca = new SavingsAccount(saldoInicial);
        System.out.println("Atualizando saldo...");
        contaPoupanca.updateBalance();
        System.out.println("Seu novo saldo é de " + contaPoupanca.getBalance() + " Reais.");
        
    }
}
