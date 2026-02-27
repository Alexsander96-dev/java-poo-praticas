package com.br.reservas;

public class Principal {
    static void main(String[] args) {

        Reserva r = new Reserva();
        r.reservar();
        r.reservar("21/12/2026");
        r.reservar("25/05/2026", 5);

        ReservaVip r2 = new ReservaVip();
        r2.reservar();
    }
}
