public class Audi extends Veiculo{
    private String motor;

    public Audi(String modelo, int ano, String placa, String cor, String motor){
        super(modelo, ano, placa, cor);
        this.motor = motor;
    }

    public String getMotor() {
        return motor;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    @Override
    public String toString() {
        return "Veiculo{" +
                "modelo='" + getModelo() + '\'' +
                ", ano=" + getAno() +
                ", placa='" + getPlaca() + '\'' +
                ", cor='" + getCor() + '\'' +
                ", motor='" + getMotor() + '\'' +
                '}';
    }

}
