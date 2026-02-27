public class ContaBancaria {
    double saldo;

    public  void exibirSaldo(){
        System.out.printf("Saldo Atual: R$ %s%n", saldo);
    }

    public void zerarSaldo(){
        saldo = 0.0;
    }
}
