public class Bateria {
    private int nvBateria;

    public int getNvBateria() {
        return nvBateria;
    }

    public void setNvBateria(int nvBateria) {
        if (nvBateria >= 0 && nvBateria <= 100) {
            this.nvBateria = nvBateria;
        }
    }

    public String exibirBateria(){
        if (nvBateria <=20){
            return "Bateria Fraca.";
        } else if (nvBateria <= 80) {
            return "Bateria ok";
        }else {
            return "Bateria Cheia";
        }
    }
}
