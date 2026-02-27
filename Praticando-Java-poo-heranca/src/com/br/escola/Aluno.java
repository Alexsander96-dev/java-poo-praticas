package com.br.escola;

public class Aluno extends Pessoa {
    private double nota;

    public Aluno(String nome, int idade, double nota) {
        super(nome, idade);
        this.nota = nota;
    }

    public void exibirDados(){
        System.out.printf("\nAluno: %s - Idade: %s - Nota: %.1f",
                nome, idade, nota);
    }
}
