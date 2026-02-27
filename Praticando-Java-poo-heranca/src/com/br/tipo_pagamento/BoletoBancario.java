package com.br.tipo_pagamento;

public class BoletoBancario extends Pagamento{
    public BoletoBancario(double valor) {
        super(valor);
    }

    public void confirmarPagamento(){
        double taxa = 0.01;
        double novoValor = getValor() * taxa;

        System.out.printf("\nBoleto de R$%.2f" +
                " gerado com sucesso" +
                " (Taxa: R$%.2f)", getValor(), novoValor);
    }
}

