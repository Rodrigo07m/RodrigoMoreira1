package RodrigoMoreira;

import java.util.Scanner;

public class Rml29 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML29 - Contar dígitos de um número *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número positivo: ");
        int num = sc.nextInt();

        int digitos = 0;
        while (num > 0) {
            num /= 10;
            digitos++;
        }

        System.out.println("O número tem " + digitos + " dígitos.");
    }
}
