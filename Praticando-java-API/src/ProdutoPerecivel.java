public class ProdutoPerecivel extends Produto {
    String dataDeValidade;


    public ProdutoPerecivel(String nome, float preco, int quantidade, String dataDeValidade) {
        super(nome, preco, quantidade);
        this.dataDeValidade = dataDeValidade;
    }

    @Override
    public String toString() {
        return super.toString() + " | Validade: " + dataDeValidade;
    }
}
