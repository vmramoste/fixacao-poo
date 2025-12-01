/*
 * POO: Classe Lamp com encapsulamento rigoroso
 * Estado controlado apenas pelos métodos turnOn/turnOff
 * Demonstra ocultação de informação e interface pública bem definida
 */
public class Main{
    public static void main(String[] args) {
        var scanner = new java.util.Scanner(System.in);
        System.out.println("Você instalou a lâmpada. Ela está: \n1.Ligada\n2.Desligada\n");
        int opcao = scanner.nextInt();
        Lamp lampada = new Lamp(opcao);
        lampada.showState();
        while (opcao == 1 || opcao == 2){
            System.out.println("Você deseja:\n1.Ligar\n2.Desligar\n3.Sair\n");
            opcao = scanner.nextInt();
            if(opcao == 1){
                lampada.turnOn();
            }else if(opcao == 2){
                lampada.turnOff();
            }else{
                System.out.println("Saindo.\n");
                lampada.turnOff();
            }
            lampada.showState();
        }

    }
}