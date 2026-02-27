public class ControleLivros {
    String nomeDoLivro;
    int diasDeAtraso;

   double calcularMulta(){
       return  diasDeAtraso * 2.50;
   }

   void exibirDetalhes(){
       double multa = calcularMulta();
       System.out.printf("Livro: %s | Multa por %d dias de atraso: R$ %.2f%n",
               nomeDoLivro, diasDeAtraso, multa);
   }
}

