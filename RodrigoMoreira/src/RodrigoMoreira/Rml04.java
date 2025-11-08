package RodrigoMoreira;

import java.util.Scanner;

public class Rml04 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML04 - Pode votar? *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        if (idade >= 16)
            System.out.println("Você pode votar!");
        else
            System.out.println("Você ainda não pode votar.");
    }
}
