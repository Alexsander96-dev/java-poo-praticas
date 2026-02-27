public class Banco {
    private String senha;

    public Banco(String senha) {
        this.senha = senha;
    }

    public void setSenha(String senhaAtual, String novaSenha) {
        if (senhaAtual.equals(this.senha)){
            this.senha = novaSenha;
            System.out.println("Senha alterada com sucesso.");
        }else {
            System.out.println("Senha atual incorreta. A senha não foi alterada");
        }
    }
}
