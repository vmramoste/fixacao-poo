package animais;

public class AnimaisAquaticos extends Animais {
    AnimaisAquaticos(String cor){
        super(cor);
    }
    public void nadar(){
        System.out.println("Nadando! ");
    }
}
