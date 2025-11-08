package RodrigoMoreira;

import java.util.Scanner;

public class Rml02 {

    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML02 - Par ou Ímpar *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        if (num % 2 == 0)
            System.out.println("O número é par.");
        else
            System.out.println("O número é ímpar.");
    }
}
