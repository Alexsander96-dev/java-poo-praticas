public class Pessoa {
    String nome;
    int idade;

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public Pessoa setNome(String nome) {
        this.nome = nome;
        return null;
    }

    @Override
    public String toString() {
        return "Nome: " + getNome() + " Idade: " + getIdade() + " anos";
    }

}
