package com.br.alura.extraindo_arquivo;

import java.util.Scanner;

public class ExtraindoNomeArquivo {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite o nome do arquivo: ");
        String arquivo = leitura.nextLine();

        int posicaoDoPonto = arquivo.lastIndexOf(".");
        if (posicaoDoPonto != -1){
             String nomeSemExtensao = arquivo.substring(0,posicaoDoPonto);
            System.out.println("Nome do arquivo sem extensão: " + nomeSemExtensao);
        }else {
            System.out.println("Arquivo não possui extensão.");
        }
    }
}
