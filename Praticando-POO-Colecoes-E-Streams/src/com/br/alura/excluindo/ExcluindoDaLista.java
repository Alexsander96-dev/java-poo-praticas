package com.br.alura.excluindo;

import java.util.ArrayList;
import java.util.List;

public class ExcluindoDaLista {
    static void main(String[] args) {

        List<String> alunos = new ArrayList<>();

        alunos.add("Joana");
        alunos.add("Lucas");
        alunos.add("Pedro");
        alunos.add("Ântonio");

        System.out.println("Lista inicial: " + alunos);

        alunos.remove("Pedro");

        System.out.println("Lista após a exclusão: " + alunos);
    }
}