package animais;

public abstract class AnimaisTerrestres extends Animais {
    AnimaisTerrestres(String cor){
        super(cor);
    }
    public void andar(){
        System.out.println("Caminhando! ");
    }
    public abstract String falar();
}
