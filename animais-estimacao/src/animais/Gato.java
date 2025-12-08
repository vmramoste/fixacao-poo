package animais;

public class Gato extends AnimaisTerrestres {
    public Gato(String cor){
        super(cor);
    }
    @Override
    public String falar(){
        return "Miau Miau";
    }
}
