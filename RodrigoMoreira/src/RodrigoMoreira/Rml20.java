package RodrigoMoreira;

import java.util.Scanner;

public class Rml20 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML20 - Números de Fibonacci *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos termos da sequência de Fibonacci você quer ver? ");
        int n = sc.nextInt();

        int a = 0, b = 1;
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int proximo = a + b;
            a = b;
            b = proximo;
        }
    }
}
