package com.br.biblioteca;

public class Ebook extends Midia {
    private String formato;

    public Ebook(String titulo, int ano, String formato) {
        super(titulo, ano);
        this.formato = formato;
    }

    public void exibirInfo(){
        System.out.println(codigoLivro() + "Ebook: " + getTitulo() +
                "- Formato: " + formato);
    }
}
