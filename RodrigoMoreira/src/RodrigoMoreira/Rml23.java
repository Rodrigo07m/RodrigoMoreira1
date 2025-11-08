package RodrigoMoreira;

import java.util.Scanner;

public class Rml23 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML23 - Senha correta *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        String senha = "";

        while (!senha.equals("1234")) {
            System.out.print("Digite a senha: ");
            senha = sc.next();
        }

        System.out.println("Acesso liberado!");
    }
}
