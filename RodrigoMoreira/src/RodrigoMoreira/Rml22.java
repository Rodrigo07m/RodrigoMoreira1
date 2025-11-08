package RodrigoMoreira;

import java.util.Scanner;

public class Rml22 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML22 - Soma de números até digitar zero *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        int num;
        int soma = 0;

        System.out.println("Digite números (0 para sair):");
        num = sc.nextInt();

        while (num != 0) {
            soma += num;
            num = sc.nextInt();
        }

        System.out.println("Soma total = " + soma);
    }
}
