package RodrigoMoreira;

import java.util.Scanner;

public class Rml40 {
    public static void main(String[] args) {
    	System.out.println("**********************************************");
     	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
     	 System.out.println("* Classe RML40 - Ler números e mostrar o maior (até digitar negativo)*");
     	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        int numero, maior = Integer.MIN_VALUE;

        do {
            System.out.print("Digite um número (negativo para sair): ");
            numero = sc.nextInt();

            if (numero >= 0 && numero > maior) {
                maior = numero;
            }

        } while (numero >= 0);

        if (maior != Integer.MIN_VALUE) {
            System.out.println("Maior número digitado: " + maior);
        } else {
            System.out.println("Nenhum número positivo foi digitado.");
        }
    }
}
