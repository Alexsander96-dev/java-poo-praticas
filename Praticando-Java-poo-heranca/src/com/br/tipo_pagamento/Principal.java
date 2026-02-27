package com.br.tipo_pagamento;

public class Principal {
    static void main(String[] args) {

        CartaoDeCredito cr = new CartaoDeCredito(250.00);
        cr.confirmarPagamento();

        BoletoBancario boleto = new BoletoBancario(500.00);
        boleto.confirmarPagamento();

        Pix pix = new Pix(300);
        pix.confirmarPagamento();
    }
}
