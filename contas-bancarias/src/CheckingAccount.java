public class CheckingAccount extends Account {
    private final double juros = 1;
    public CheckingAccount(double saldoInicial) {
        super(saldoInicial);
    }

    public void updateBalance(){
        super.updateBalance(juros);
    }

}