package com.br.biblioteca;

public class Midia {
    private String titulo;
    private int ano;

    public Midia(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
    }

    public String codigoLivro(){
        return "LIB-" + titulo.substring(0,3) + ano + "| ";
    }

    public String getTitulo() {
        return titulo;
    }

}
