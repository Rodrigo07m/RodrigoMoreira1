package RodrigoMoreira;

import java.util.Scanner;

    	 public class Rml32 {
    	     public static void main(String[] args) {
    	    	 System.out.println("**********************************************");
    	    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	    	 System.out.println("* Classe RML32 - Tabuada de um número *");
    	    	 System.out.println("**********************************************");
    	         Scanner sc = new Scanner(System.in);
    	         System.out.println("Digite um número para ver sua tabuada: ");
    	      
    	         int num = sc.nextInt();
    	         int i = 1;

    	         do {
    	             System.out.println(num + " x " + i + " = " + (num * i));
    	             i++;
    	         } while (i <= 10);
    	     }
    	 }