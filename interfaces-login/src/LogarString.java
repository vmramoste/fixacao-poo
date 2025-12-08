public class LogarString implements Logar{
    private final String senha = "Senha";
    private final String userName = "Usuário";

    @Override
    public boolean login(String userName, String senha){
       return this.userName.equals(userName) && this.senha.equals(senha);
    }
}
