package com.br.alura.validador_cpf;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidandoCpf {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite o CPF: ");
        String cpf = leitura.nextLine();

        String regex = "^[\\d{3}]-[\\d{3}]-[\\d{3}].[\\d{2}]$";

        if (cpf.matches(regex)){
            System.out.println("O CPF " + cpf + " está no formato válido");
        }else {
            System.out.println("O CPF " + cpf + " não está no formatdo válido");
        }

    }
}
