package RodrigoMoreira;

public class Rml28 {
    public static void main(String[] args) {
    	 System.out.println("**********************************************");
    	 System.out.println("* Aluno: Rodrigo Moreira de Lucena - 0023846 *");
    	 System.out.println("* Classe RML28 - Soma dos pares entre 1 e 100 *");
    	 System.out.println("**********************************************");
        int soma = 0;
        int i = 2;

        while (i <= 100) {
            soma += i;
            i += 2;
        }

        System.out.println("Soma dos números pares entre 1 e 100: " + soma);
    }
}
