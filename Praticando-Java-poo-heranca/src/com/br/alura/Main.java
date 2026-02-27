package com.br.alura;

public class Main{
     static void main(String[] args) {

         Aluno aluno1 = new Aluno("Carlos", "Regular");
         Bolsista aluno2 = new Bolsista("Fernanda");
         aluno1.identificar();
         aluno2.identificar();
    }
}