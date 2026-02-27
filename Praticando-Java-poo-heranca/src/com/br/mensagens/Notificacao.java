package com.br.mensagens;

public class Notificacao {
    private String destinatario;
    private String Mensagem;


    public Notificacao(String mensagem, String destinatario) {
        Mensagem = mensagem;
        this.destinatario = destinatario;
    }

    public String getMensagem() {
        return Mensagem;
    }

    public String getDestinatario() {
        return destinatario;
    }

    void enviar(){}
}
