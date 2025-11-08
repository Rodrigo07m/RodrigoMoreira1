package RodrigoMoreira;

import java.util.Scanner;

public class Rml38 {
    public static void main(String[] args) {
     System.out.println("**********************************************");
   	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
   	 System.out.println("* Classe RML38 -  Confirmar saída com 's' *");
   	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        String resposta;

        do {
            System.out.println("Executando o programa...");
            System.out.print("Deseja sair? (s/n): ");
            resposta = sc.next().toLowerCase();
        } while (!resposta.equals("s"));

        System.out.println("Programa encerrado!");
    }
}
