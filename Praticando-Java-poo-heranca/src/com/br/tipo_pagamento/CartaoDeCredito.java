package com.br.tipo_pagamento;

public class CartaoDeCredito extends Pagamento {

    public CartaoDeCredito(double valor) {
        super(valor);
    }

    public void confirmarPagamento(){
        double taxa = 0.03;
        double novoValor = getValor() * taxa;

        System.out.printf("\nPagamento de R$%.2f confirmado" +
                " no cartão de crédito" +
                " (Taxa: R$%.2f)", getValor(), novoValor);
    }
}
