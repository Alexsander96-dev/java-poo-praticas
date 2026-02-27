package com.br.banco_digital;

public class Principal {
    static void main(String[] args) {

       Deposito d1 = new Deposito(200);
       Saque s1 = new Saque(50.5);
       d1.executar();
       s1.executar();
    }
}
