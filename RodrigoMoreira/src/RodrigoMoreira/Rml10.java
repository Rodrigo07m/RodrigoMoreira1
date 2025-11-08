package RodrigoMoreira;

import java.util.Scanner;

public class Rml10 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML10 - Ano Bissexto *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o ano: ");
        int ano = sc.nextInt();

        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0))
            System.out.println("Ano bissexto!");
        else
            System.out.println("Não é bissexto.");
    }
}
