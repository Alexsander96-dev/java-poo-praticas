package com.br.mensagens;

public class Email extends Notificacao {
    private String corpo;

    public Email(String mensagem, String destinatario, String corpo) {
        super(mensagem, destinatario);
        this.corpo = corpo;
    }

    @Override
    public void enviar(){
        System.out.println("Enviando Email para: " + getDestinatario());
        System.out.println("Assunto: " + getMensagem());
        System.out.println("Corpo: " + corpo );
    }
}
