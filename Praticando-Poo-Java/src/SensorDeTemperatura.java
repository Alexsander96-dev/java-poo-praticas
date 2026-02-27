public class SensorDeTemperatura {
    String local;
    double temperaturaAtual;

    public void informacoesEstufa(){
        System.out.printf("Sensor do local: %s%nTemperatura: %.1f°C%n",
                local, temperaturaAtual);

        if (temperaturaAtual > 37.5){
            System.out.printf("Sensor no local: %s%nTemperatura: %.1f°C%nAlerta: Temperatura acima do limite%n",
                    local, temperaturaAtual);
        }
    }
}
