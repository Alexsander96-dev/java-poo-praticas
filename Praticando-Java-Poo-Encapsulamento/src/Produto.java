public class Produto {
    private String nomeProduto;
    private double preco;

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0){
           this.preco = preco;
        }else {
            System.out.println("Valor inválido.");
        }

    }
}
