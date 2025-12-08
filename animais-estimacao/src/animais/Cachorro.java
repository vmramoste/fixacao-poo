package animais;

public class Cachorro extends AnimaisTerrestres{
    public Cachorro(String cor){
        super(cor);
    }
    @Override
    public String falar(){
        return "Au au";
    }
}
