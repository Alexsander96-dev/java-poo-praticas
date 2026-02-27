package com.br.alura.nome_sem_espacos;

import java.util.Scanner;

public class RemovendoEspacos {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite um nome: ");
        String nome = leitura.nextLine();

        System.out.println("nome sem espaços: " + nome.trim());
    }
}

