public class CarroLuxo extends Carro {
    private int quantidadeAirbags;
    private double tamanhoPortaMalas;
    private boolean gpsIntegrado;

    public CarroLuxo(String marca, String modelo, String placa, int ano, double valorLocacao, double valorMulta, int quantidadeAirbags, double tamanhoPortaMalas, boolean gpsIntegrado) {
        super(marca, modelo, placa, ano, valorLocacao, valorMulta);
        this.quantidadeAirbags = quantidadeAirbags;
        this.tamanhoPortaMalas = tamanhoPortaMalas;
        this.gpsIntegrado = gpsIntegrado;
    }

    public int getQuantidadeAirbags() { return quantidadeAirbags; }
    public double getTamanhoPortaMalas() { return tamanhoPortaMalas; }
    public boolean isGpsIntegrado() { return gpsIntegrado; }

    @Override
    public double calcularTotal(int renovacoes) {
        int renovacoesGratis = 3;
        double multa = 0;
        if (renovacoes > renovacoesGratis) {
            multa = (renovacoes - renovacoesGratis) * getValorMulta();
        }
        return getValorLocacao() + multa;
    }
}
