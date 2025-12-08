public abstract class Account {
    private double balance;

    public Account(double saldoInicial){
        this.balance = saldoInicial;
    }
    void updateBalance(double juros){
        this.balance += this.balance*(juros/100);
    }


    double getBalance(){
        return this.balance;
    }
}
