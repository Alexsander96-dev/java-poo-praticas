package com.br.mensagens;

public class Principal {
    static void main(String[] args) {

        Email email = new Email("Promoção especial! ",
                "cliente@exemplo.com ",
                "Aproveite nossos descontos esta semana. ");


        Sms sms = new Sms("Sua fatura foi paga com sucesso. ",
                "(11) 98765-4321");



        Push push = new Push("Novidade!",
                "usuario_app",
                " Você tem uma nova mensagem não lida.");

        email.enviar();
        sms.enviar();
        push.enviar();


    }
}
