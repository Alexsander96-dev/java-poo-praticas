import java.util.ArrayList;

public class Filme {
    private String nomeDoFilme;
    private ArrayList<Integer> avaliacoes;

    public String getNomeDoFilme() {
        return nomeDoFilme;
    }

    public Filme(String nomeDoFilme) {
        this.nomeDoFilme = nomeDoFilme;
        this.avaliacoes = new ArrayList<>();
    }

    public void adicionaNota( int nota){
        if (nota >= 1 && nota <= 5){
            avaliacoes.add(nota);
        }else {
            System.out.println("Nota inválida. Por favor adicione uma nota entre 1 e 5");
        }
    }
    public double calcularMedia(){
        int soma = 0;
        for (int nota: avaliacoes){
            soma += nota;
        }
        return (double) soma / avaliacoes.size();
    }
}
