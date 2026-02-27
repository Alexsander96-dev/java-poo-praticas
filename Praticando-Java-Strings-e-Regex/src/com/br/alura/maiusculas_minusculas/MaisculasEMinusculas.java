package com.br.alura.maiusculas_minusculas;

import java.util.Scanner;

public class MaisculasEMinusculas {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite o texto: ");
        String texto = leitura.nextLine();

        System.out.println("Texto em letra maiúscula: " + texto.toUpperCase());
        System.out.println("Texto em letra minúscula: "+ texto.toLowerCase());

    }
}
