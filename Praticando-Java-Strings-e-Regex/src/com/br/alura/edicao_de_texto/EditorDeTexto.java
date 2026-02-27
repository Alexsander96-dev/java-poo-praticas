package com.br.alura.edicao_de_texto;

import java.util.Scanner;

public class EditorDeTexto {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite o texto: ");
        String frase = leitura.nextLine();

        System.out.println("Digite a palavra a ser substituida: ");
        String palavra = leitura.nextLine();

        if (!frase.contains(palavra)){
            System.out.println("Palavra não encontrada");
            leitura.close();
            return;
        }
        System.out.println("Digite a nova palavra: ");
        String novaPalavra = leitura.nextLine();

        String textoModificado = frase.replace(palavra, novaPalavra);
        System.out.println("Teto modificado: " + textoModificado);

        leitura.close();
    }
}
