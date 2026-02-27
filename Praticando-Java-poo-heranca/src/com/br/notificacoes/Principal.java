package com.br.notificacoes;

public class Principal {
    static void main(String[] args) {

        Notificacao not = new Notificacao();

        not.enviarMensagem("Olá");
        not.enviarMensagem("João", "Bom dia");
        not.enviarMensagem("Maria", "Atenção", 2);
    }
}
