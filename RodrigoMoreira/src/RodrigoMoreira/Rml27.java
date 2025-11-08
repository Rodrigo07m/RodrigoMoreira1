package RodrigoMoreira;

import java.util.Scanner;

public class Rml27 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML27 - Quantidade de números ímpares digitados *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        int i = 1;
        int impares = 0;

        while (i <= 10) {
            System.out.print("Digite o " + i + "º número: ");
            int num = sc.nextInt();
            if (num % 2 != 0) {
                impares++;
            }
            i++;
        }

        System.out.println("Quantidade de números ímpares: " + impares);
    }
}
