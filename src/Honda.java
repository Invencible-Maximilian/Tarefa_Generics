public class Honda extends Veiculo {

    private boolean painelMultimidia;

    public Honda(String modelo, int ano, String placa, String cor, boolean painelMultimidia) {
        super(modelo, ano, placa, cor);
        this.painelMultimidia = painelMultimidia;
    }
    public boolean isPainelMultimidia() {
        return painelMultimidia;
    }
    public void setPainelMultimidia(boolean painelMultimidia) {
        this.painelMultimidia = painelMultimidia;
    }

    @Override
    public String toString() {
        return "Honda{" +
                "painelMultimidia=" + painelMultimidia +
                "modelo='" + getModelo() + '\'' +
                ", ano=" + getAno() +
                ", placa='" + getPlaca() + '\'' +
                ", cor='" + getCor() + '\'' +
                '}';
    }


    }

