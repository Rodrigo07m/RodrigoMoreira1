package RodrigoMoreira;

import java.util.Scanner;

public class Rml24 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML24 - Verificar se um número é positivo *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        int num = -1;

        while (num <= 0) {
            System.out.print("Digite um número positivo: ");
            num = sc.nextInt();
        }

        System.out.println("Número positivo aceito: " + num);
    }
}
