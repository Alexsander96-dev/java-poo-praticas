package com.br.tipo_pagamento;

public class Pix extends Pagamento{

    public Pix(double valor) {
        super(valor);
    }

    public void confirmarPagamento(){

        System.out.printf("\nPagamento via Pix de R$%.2f Confirmado", getValor());
    }
}
