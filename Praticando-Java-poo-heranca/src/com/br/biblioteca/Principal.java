package com.br.biblioteca;

public class Principal {
    static void main(String[] args) {
        Livro livro1 = new Livro("O Guia do Mochileiro Das Galáxias", 1979,
                "Douglas Adams");

        Revista revista = new Revista("National Geographic", 2023, 245);

        Ebook ebook = new Ebook("Clean Code", 2008, "PDF");

        livro1.exibirInfo();
        revista.exibirInfo();
        ebook.exibirInfo();

    }
}
