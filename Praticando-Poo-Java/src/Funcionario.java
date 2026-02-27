public class Funcionario {
    String nomeFuncionario;
    String cargo;
    int nivelDeAcesso;

    public void atualizarDados( String novocargo, int novoAcesso){

        System.out.println("------ ANTES DA ATUALIZAÇÃO ---------");
        System.out.println("Nome: " + nomeFuncionario);
        System.out.println("Cargo atual: " + cargo);
        System.out.println("Nivel de Acesso: " + nivelDeAcesso + "\n");

        cargo = novocargo;
        nivelDeAcesso = novoAcesso;

        System.out.println("------- DEPOIS DA ATUALIZAÇÃO --------");
        System.out.println("Nome: " + nomeFuncionario);
        System.out.println("Novo cargo: " + cargo);
        System.out.println("Nivel de Acesso: " + nivelDeAcesso + "\n");
    }
}
