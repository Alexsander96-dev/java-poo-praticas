

public class Livros {
    String titulo;
    String autor;
    int paginas;

    public  void informacoeslivro(){
        System.out.printf("%s de %s com %d paginas.%n",
                titulo, autor, paginas);
    }
}
