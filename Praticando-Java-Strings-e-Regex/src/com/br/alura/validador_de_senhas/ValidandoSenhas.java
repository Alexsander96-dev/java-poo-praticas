package com.br.alura.validador_de_senhas;

import java.util.Scanner;
import java.util.regex.Pattern;

public class ValidandoSenhas {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite a senha: ");
        String senha = leitura.nextLine();

        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";

        if (senha.matches(regex)) {
            System.out.println("A senha é válida.");
        } else {
            System.out.println("A senha não é válida.");
        }
    }
}
