package RodrigoMoreira;

import java.util.Scanner;

public class Rml05 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML05 - Notas e aprovação *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite sua nota: ");
        double nota = sc.nextDouble();

        if (nota >= 7)
            System.out.println("Aprovado!");
        else if (nota >= 5)
            System.out.println("Recuperação.");
        else
            System.out.println("Reprovado.");
    }
}