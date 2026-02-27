public class ContaDigital {
    private String titular;
    private double deposito;

    public double getDeposito() {
        return deposito;
    }

    public ContaDigital(String titular) {
        this.titular = titular;
    }

    public void setDeposito(double depositar) {
        if (deposito < 0){
            System.out.println("Erro ao depositar. Valor menor que zero.");
        }else {
        this.deposito = depositar;
        }
    }

    public void sacar( double saque){
        if (deposito < saque){
            System.out.println("Saldo insuficiente para saque.");
        }else {
            deposito -= saque;
        }
    }
        public void exibirSaldo(){
            System.out.printf("Saldo atual de %s: %.2f\n", titular, getDeposito());
        }
}

