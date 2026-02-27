package com.br.controle_dispositivos;

public class ArCondicionado  implements Controlavel{
    private boolean ligado = false;


    @Override
    public void ligar() {
        if (!ligado){ // usa o ! pois o if ja comeca com uma condição verdadeira
            ligado = true;
            System.out.println("Ar-Condicionado ligado.");
        }else {
            System.out.println("Ar-Condicionado já está ligado.");
        }
    }

    @Override
    public void desligar() {
        if (ligado){
            ligado = false;
            System.out.println("Ar-Condicionado desligado.");
        }else {
            System.out.println("Ar-Condicionado ja esta desligado.");
        }
    }
}
