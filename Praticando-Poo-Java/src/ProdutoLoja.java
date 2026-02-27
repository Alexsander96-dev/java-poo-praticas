


public class ProdutoLoja {
    String nome;
    double preco;
    int quantidade;

    public void informacoesFormatada(){
        System.out.printf("Produto: %s%nPreço: R$%.2f%nQuantidade em estoque: %s%n",
                nome, preco, quantidade);
    }
}
