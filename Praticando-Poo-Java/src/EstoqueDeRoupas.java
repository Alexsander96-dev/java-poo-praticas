public class EstoqueDeRoupas {
    String nomeProduto;
    int quantidadeProduto;



    public void vender(int quantVendida){

        if (quantVendida <= quantidadeProduto ){
            quantidadeProduto -= quantVendida;
            System.out.printf("Venda realizada. Estoque restante de %s:  %d%n",
                    nomeProduto, quantidadeProduto );
        }else {
            System.out.println("Estoque insuficiente");
        }
    }
}
