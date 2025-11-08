package RodrigoMoreira;

import java.util.Scanner;

import java.util.Scanner;

public class Rml34 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
      	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
      	 System.out.println("* Classe RML34 - Pedir senha até acertar *");
      	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        int senha;

        do {
            System.out.print("Digite a senha: ");
            senha = sc.nextInt();
        } while (senha != 1111);

        System.out.println("Acesso liberado!");
    }
}