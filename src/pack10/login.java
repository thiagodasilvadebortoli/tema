package pack10;

import java.util.Scanner;

public class login {
	
	public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        String senha = teclado.nextLine();

        if (senhaValida(senha) == false) {
            System.out.println("senha invalida");
        } else {
            System.out.println("senha valida");
        }

        teclado.close();
    }

    public static Boolean senhaValida(String senha) {

        boolean upper_case = false;
        boolean lower_case = false;
        boolean numero = false;

        if (senha.length() < 8) {
            return false;
        }

        char[] vetor = senha.toCharArray();

        for (int i = 0; i < senha.length(); i++) {

            if (Character.isUpperCase(vetor[i])) {
                upper_case = true;
            }

            if (Character.isLowerCase(vetor[i])) {
                lower_case = true;
            }

            if (Character.isDigit(vetor[i])) {
                numero = true;
            }
        }

        if (!upper_case) {
            return false;
        }

        if (!lower_case) {
            return false;
        }

        if (!numero) {
            return false;
        }

        return true;
    }
}
