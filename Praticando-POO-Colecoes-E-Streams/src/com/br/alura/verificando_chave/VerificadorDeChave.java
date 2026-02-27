package com.br.alura.verificando_chave;

import java.util.HashMap;
import java.util.Map;

public class VerificadorDeChave {
    static void main(String [] args) {

        Map<Integer, String> clientes = new HashMap<>();

        clientes.put(1, "Maria");
        clientes.put(2, "Marcos");
        clientes.put(3, "Ana");
        clientes.put(4, "Joana");
        clientes.put(5, "Karen");

        int idCliente = 5;

        if (clientes.containsKey(idCliente)){
            String nomeCliente = clientes.get(idCliente);
            System.out.println("O nome do cliente com ID " + idCliente + " é: " + nomeCliente);
        }else {
            System.out.println("Cliente com ID " + idCliente + " não encontrado.");
        }

    }
}
