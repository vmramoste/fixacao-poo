public class LogarIgualdade implements Logar{
    @Override
    public boolean login(String userName, String password) {
        return (userName.equals(password));
    }
}
