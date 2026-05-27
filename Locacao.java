public class Locacao {
    private Carro carro;
    private Cliente cliente;
    private int renovacoes;

    public Locacao(Carro carro, Cliente cliente) {
        this.carro = carro;
        this.cliente = cliente;
        this.renovacoes = 0;
        carro.setDisponivel(false);
    }

    public Carro getCarro() { return carro; }
    public Cliente getCliente() { return cliente; }
    public int getRenovacoes() { return renovacoes; }

    public void renovar() {
        renovacoes++;
        System.out.println("Renovação realizada. Total: " + renovacoes);
    }

    public double devolver() {
        double total = carro.calcularTotal(renovacoes);
        carro.setDisponivel(true);
        System.out.println("Carro devolvido. Valor total: R$ " + total);
        return total;
    }
}
