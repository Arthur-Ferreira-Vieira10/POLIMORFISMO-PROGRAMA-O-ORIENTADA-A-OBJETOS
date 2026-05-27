public class CarroSUV extends Carro {
    private double tamanhoPortaMalas;
    private String tipTracao;
    private String tipoCombustivel;

    public CarroSUV(String marca, String modelo, String placa, int ano, double valorLocacao, double valorMulta, double tamanhoPortaMalas, String tipTracao, String tipoCombustivel) {
        super(marca, modelo, placa, ano, valorLocacao, valorMulta);
        this.tamanhoPortaMalas = tamanhoPortaMalas;
        this.tipTracao = tipTracao;
        this.tipoCombustivel = tipoCombustivel;
    }

    public double getTamanhoPortaMalas() { return tamanhoPortaMalas; }
    public String getTipTracao() { return tipTracao; }
    public String getTipoCombustivel() { return tipoCombustivel; }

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
