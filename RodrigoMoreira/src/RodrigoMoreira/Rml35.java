package RodrigoMoreira;

import java.util.Scanner;

import java.util.Scanner;

public class Rml35 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
     	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
     	 System.out.println("* Classe RML35 - Número positivo obrigatório *");
     	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número positivo: ");
            numero = sc.nextInt();
        } while (numero <= 0);

        System.out.println("Número aceito: " + numero);
    }
}
