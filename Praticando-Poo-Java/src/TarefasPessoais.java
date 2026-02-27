public class TarefasPessoais {
    String descricao;
    boolean concluida = false;

    public void statusTarefa(){
        if (concluida == true){
            System.out.println("Tarefa: " + descricao + " - Status: Concluída.");
        }else {
            System.out.println("Tarefa: " + descricao + " - Status: Pendente.");
        }
    }
}
