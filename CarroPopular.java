public class CarroPopular extends Carro {
    private boolean arCondicionado;

    public CarroPopular(String marca, String modelo, String placa, int ano, double valorLocacao, double valorMulta, boolean arCondicionado) {
        super(marca, modelo, placa, ano, valorLocacao, valorMulta);
        this.arCondicionado = arCondicionado;
    }

    public boolean isArCondicionado() {
        return arCondicionado;
    }

    public void setArCondicionado(boolean arCondicionado) {
        this.arCondicionado = arCondicionado;
    }

    @Override
    public double calcularTotal(int renovacoes) {
        int renovacoesGratis = 0;
        double multa = 0;
        if (renovacoes > renovacoesGratis) {
            multa = (renovacoes - renovacoesGratis) * getValorMulta();
        }
        return getValorLocacao() + multa;
    }
}
