import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var scanner = new java.util.Scanner(System.in);
        String senha;
        String usuario;
        boolean logado;

        System.out.println("Digite o usuário: ");
        usuario = scanner.next();
        System.out.println("Digite a senha: ");
        senha = scanner.next();
        if(usuario.equals(senha)){
            LogarIgualdade logar = new LogarIgualdade();
            logado = logar.login(usuario, senha);
        }else{
            LogarString logar = new LogarString();
            logado = logar.login(usuario, senha);
        }

        if (logado) {
            System.out.println("Usuário autenticado com sucesso!");
        }else{
            System.out.println("Login ou senha inválidos.");
        }

    }
}
