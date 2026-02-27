package com.br.notificacoes;

public class Notificacao {
    private String nome;
    private String Mensagem;
    private int quantidade;


    //Metodo polimorfismo de sobrecarga(Overload)

    public void enviarMensagem(String mensagem){
        System.out.println("Mensagem enviada para todos: " + mensagem);
    }

    public void enviarMensagem(String nome, String mensagem){
        System.out.println("Mensagem enviada para " + nome + ": " + mensagem);
    }

    public void enviarMensagem(String nome, String mensagem, int quantidade){
        for (int i = 0; i < quantidade; i++) {
            System.out.println("Mensagem para " + nome + ": " + mensagem);
        }
    }
}
