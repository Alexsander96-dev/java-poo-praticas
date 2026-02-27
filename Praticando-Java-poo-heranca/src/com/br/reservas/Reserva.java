package com.br.reservas;

public class Reserva {


    public void reservar(){
        System.out.println("Reserva realizada.");
    }

    public void reservar(String data){
        System.out.println("Reserva realizada para o dia " + data);
    }

    public void reservar(String data, int numeroPessoas){
        System.out.println("Reserva realizada para o dia " + data + " para "
        + numeroPessoas + " pessoas.");
    }
}
