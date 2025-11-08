package RodrigoMoreira;

import java.util.Scanner;

public class Rml30 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML30 - Menu até escolher sair *");
    	 System.out.println("**********************************************");
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Dizer Olá");
            System.out.println("2 - Mostrar Data Atual");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Olá, mundo!");
            } else if (opcao == 2) {
                System.out.println("Data atual: " + java.time.LocalDate.now());
            } else if (opcao == 3) {
                System.out.println("Saindo...");
            } else {
                System.out.println("Opção inválida!");
            }
        }
    }
}
