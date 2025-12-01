public class Lamp {
    private String on;

    public Lamp(int opcao){
        if(opcao == 1){
            this.turnOn();
        }else{
            this.turnOff();
        }
    }
    public void turnOn(){
        this.on = "ligada";
    }
    public void turnOff(){
        this.on = "desligada";
    }
    public void showState(){
        System.out.println("Lâmpada " + on);
    }
}
