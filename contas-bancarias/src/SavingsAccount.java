public class SavingsAccount extends Account {
    private final double juros = 3;
    public SavingsAccount(double saldoInicial) {
        super(saldoInicial);
    }
    public void updateBalance(){
        super.updateBalance(juros);
    }

}