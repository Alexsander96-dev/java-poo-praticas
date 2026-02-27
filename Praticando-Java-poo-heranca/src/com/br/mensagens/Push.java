package com.br.mensagens;

public class Push extends Notificacao {
    private String conteudo;

    public Push(String mensagem, String destinatario, String conteudo) {
        super(mensagem, destinatario);
        this.conteudo = conteudo;
    }

    @Override
    public void enviar() {
        System.out.println("Enviando Push para: " + getDestinatario());
        System.out.println("Título: " + getMensagem());
        System.out.println("Conteúdo: " + conteudo);
    }
}
