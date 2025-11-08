package RodrigoMoreira;

import java.util.Scanner;

public class Rml08 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML08 -  Login simples *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);

        System.out.print("Login: ");
        String login = sc.next();
        System.out.print("Senha: ");
        String senha = sc.next();

        if (login.equals("admin") && senha.equals("1234"))
            System.out.println("Acesso permitido!");
        else
            System.out.println("Login ou senha incorretos.");
    }
}
