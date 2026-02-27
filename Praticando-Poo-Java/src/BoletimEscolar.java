public class BoletimEscolar {
    String nomeAluno;
    double nota1;
    double nota2;


    public void situacaoAluno(){
        double media = (nota1 + nota2) / 2;

        System.out.println("Aluno: " + nomeAluno);
        System.out.println("Nota: " + nota1);
        System.out.println("Nota: " + nota2);
        System.out.printf("Média: %.1f\n", media);

        if (media >= 7){
            System.out.println("Situação: Aprovado.");
        }else {
            System.out.println("Situação: Reprovado.");
        }
    }
}
