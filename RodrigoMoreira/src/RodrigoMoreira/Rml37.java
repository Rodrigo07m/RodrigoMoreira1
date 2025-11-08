package RodrigoMoreira;

import java.util.Scanner;

public class Rml37 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML37 -  Soma até o número ser múltiplo de 10 *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        int numero, soma = 0;

        do {
            System.out.print("Digite um número: ");
            numero = sc.nextInt();
            soma += numero;
        } while (numero % 10 != 0);

        System.out.println("Soma total: " + soma);
    }
}
