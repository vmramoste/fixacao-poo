public class Number {
    private double numero;
    private static int quantidadeObjetos = 0;

    public Number(double numero){
        ++quantidadeObjetos;
        this.numero = numero;
    }
    public void increment(){
        this.numero++;
    }
    public static Number add(Number numero1, Number numero2){
        return new Number(numero1.getNumero() + numero2.getNumero());
    }

    public double getNumero() {
        return numero;
    }

    public static int getQuantidadeObjetos() {
        return quantidadeObjetos;
    }
}
