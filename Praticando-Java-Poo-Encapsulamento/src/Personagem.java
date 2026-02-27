public class Personagem {
    private  String nomePersonagem;
    private int energiaPersonagem;
    private int nivelPersonagem;

    public Personagem(String nomePersonagem) {
        this.nomePersonagem = nomePersonagem;
        this.energiaPersonagem = 777;
        this.nivelPersonagem = 99;
    }

    public void usarEnergia(int custo){
        if (custo > energiaPersonagem){
            System.out.println("Erro.");
        }else {
            energiaPersonagem -= custo;
            nivelatual();
        }
    }
        public void descansar(int energiaRecuperada){
            this.energiaPersonagem += energiaRecuperada;
            System.out.println("Entrou no descansar");
            if (energiaPersonagem > 200){
                energiaPersonagem = 200;
                System.out.println("Energia máxima recuperada.");
            }
            nivelatual();
        }


        private void nivelatual(){
        this.nivelPersonagem = (this.energiaPersonagem / 50) + 1;
        }

        public void exibirStatus(){
            System.out.println("Nome do Personagem: " + nomePersonagem);
            System.out.println("energia atual: " + energiaPersonagem);
            System.out.println("Nivel atual: " + nivelPersonagem);
        }
}
