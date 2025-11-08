package RodrigoMoreira;

import java.util.Scanner;

public class Rml07 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML07 - Triângulo válido *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);

        System.out.print("Lado A: ");
        int a = sc.nextInt();
        System.out.print("Lado B: ");
        int b = sc.nextInt();
        System.out.print("Lado C: ");
        int c = sc.nextInt();

        if (a + b > c && a + c > b && b + c > a)
            System.out.println("Forma um triângulo válido!");
        else
            System.out.println("Não forma um triângulo.");
    }
}
