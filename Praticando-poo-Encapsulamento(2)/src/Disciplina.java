import java.util.ArrayList;

public class Disciplina {
    private String nomeDisciplina;
    private ArrayList<Double> notas;

    public Disciplina(String nomeDisciplina) {
        this.nomeDisciplina = nomeDisciplina;
        this.notas = new ArrayList<>();
    }

        public void validadorNotas(double nota) {
            if (nota >= 0 && nota <= 10) {
                notas.add(nota);
            } else {
                System.out.println("Nota Inválida ignorada: " + nota);
            }
        }

        public int totalNotas(){
            return notas.size();
        }
        public double calcularMedia() {
            if (notas.isEmpty()) return 0;

            double soma = 0;
            for (double nota : notas) {
                soma += nota;
            }
            return soma / notas.size();
        }
}
