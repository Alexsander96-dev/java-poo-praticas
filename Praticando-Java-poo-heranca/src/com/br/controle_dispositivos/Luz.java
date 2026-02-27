package com.br.controle_dispositivos;

public class Luz implements Controlavel{
    private boolean ligado = false;

    @Override
    public void ligar() {
      if (!ligado){ // usa o ! pois o if ja comeca com uma condição verdadeira
          ligado = true;
          System.out.println("Luz ligada.");
      }else {
          System.out.println("Luz já está ligada.");
      }

    }

    @Override
    public void desligar() {
        if (ligado){
            ligado = false;
            System.out.println("Luz desligada.");
        }else {
            System.out.println("Luz ja esta desligada.");
        }
    }
}

