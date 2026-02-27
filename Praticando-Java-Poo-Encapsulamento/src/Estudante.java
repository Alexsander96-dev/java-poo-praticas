public class Estudante {
    private String nomeEstudante;
    private int pontos;
    private int nivel;

    public Estudante(String nomeEstudante) {
        this.nomeEstudante = nomeEstudante;
        this.pontos = 0;
        this.nivel = 1;
    }

    public void ganharPontos(int pontosGanhos){
        if (pontosGanhos > 0){
            this.pontos += pontosGanhos;
            atualizarNivel();
        }
    }

    private void atualizarNivel(){
        this.nivel = (this.pontos / 100) + 1;
    }

    public void exibirPontuacao(){
        System.out.println("Estudante: " + nomeEstudante);
        System.out.println("Pontos: " + pontos);
        System.out.println("Nivel: " + nivel);
    }
}
