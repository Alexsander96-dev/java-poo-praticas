package com.br.escola;

public class Docente extends Pessoa{
    private String materia;

    public Docente(String nome, int idade, String materia) {
        super(nome, idade);
        this.materia = materia;
    }

    public void exibirDados(){
        System.out.printf("\nAluno: %s - Idade: %s - Disciplina: %s",
                                nome, idade, materia);
    }
}
