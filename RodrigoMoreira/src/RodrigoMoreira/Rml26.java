package RodrigoMoreira;

import java.util.Scanner;

public class Rml26 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML26 - Número primo com while *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        boolean primo = true;
        int i = 2;

        if (num <= 1) {
            primo = false;
        } else {
            while (i <= num / 2) {
                if (num % i == 0) {
                    primo = false;
                    break;
                }
                i++;
            }
        }

        if (primo)
            System.out.println(num + " é primo!");
        else
            System.out.println(num + " não é primo.");
    }
}
