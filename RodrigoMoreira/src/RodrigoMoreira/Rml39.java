package RodrigoMoreira;

import java.util.Scanner;

public class Rml39 {
    public static void main(String[] args) {
    	System.out.println("**********************************************");
      	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
      	 System.out.println("* Classe RML39 -   Validar número entre 1 e 5\r\n *");
      	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número entre 1 e 5: ");
            numero = sc.nextInt();
        } while (numero < 1 || numero > 5);

        System.out.println("Número válido: " + numero);
    }
}
