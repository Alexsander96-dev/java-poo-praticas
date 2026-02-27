package com.br.alura.calculando_raiz;

import java.util.List;
import java.util.stream.Collectors;

public class CalculandoRaiz {
    static void main(String[] args) {

        List<Integer> numeros = List.of(2,3,5,7,11);

        List<Integer> raizQuadrada = numeros.stream().
                map(numero -> numero * numero)
                .collect(Collectors.toList());

        System.out.println("Quadrados dos números: " + raizQuadrada);

    }
}
