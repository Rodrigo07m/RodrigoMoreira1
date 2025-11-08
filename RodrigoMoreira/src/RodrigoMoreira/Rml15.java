package RodrigoMoreira;

import java.util.Scanner;

public class Rml15 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML15 - Fatorial de um número *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número para calcular o fatorial: ");
        int n = sc.nextInt();
        int fatorial = 1;

        for (int i = 1; i <= n; i++) {
            fatorial *= i;
        }

        System.out.println("O fatorial de " + n + " é " + fatorial);
    }
}
