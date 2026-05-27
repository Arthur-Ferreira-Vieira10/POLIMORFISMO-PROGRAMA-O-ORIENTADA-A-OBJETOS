import java.util.ArrayList;

public class Locadora {
    private String nome;
    private String endereco;
    private String telefone;
    private ArrayList<Carro> carros;
    private ArrayList<Cliente> clientes;
    private ArrayList<Locacao> locacoes;

    public Locadora(String nome, String endereco, String telefone) {
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.carros = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.locacoes = new ArrayList<>();
    }

    public void cadastrarCarro(Carro carro) {
        carros.add(carro);
        System.out.println("Carro cadastrado: " + carro.getModelo());
    }

    public void cadastrarCliente(Cliente cliente) {
        clientes.add(cliente);
        System.out.println("Cliente cadastrado: " + cliente.getNome());
    }

    public Locacao realizarLocacao(Carro carro, Cliente cliente) {
        if (!cliente.podeAlugar()) {
            System.out.println("Cliente não pode realizar mais locações.");
            return null;
        }
        Locacao locacao = new Locacao(carro, cliente);
        if (cliente instanceof PessoaFisica) {
            ((PessoaFisica) cliente).locacoes.add(locacao);
        } else if (cliente instanceof Empresa) {
            ((Empresa) cliente).locacoes.add(locacao);
        }
        System.out.println("Locação realizada: " + carro.getModelo() + " para " + cliente.getNome());
        return locacao;
    }

    public void finalizarLocacao(Locacao locacao) {
        double total = locacao.devolver();
        locacoes.add(locacao);
        if (locacao.getCliente() instanceof PessoaFisica) {
            ((PessoaFisica) locacao.getCliente()).locacoes.remove(locacao);
        } else if (locacao.getCliente() instanceof Empresa) {
            ((Empresa) locacao.getCliente()).locacoes.remove(locacao);
        }
        System.out.println("Locação finalizada. Total cobrado: R$ " + total);
    }

    public ArrayList<Carro> getCarros() { return carros; }
    public ArrayList<Cliente> getClientes() { return clientes; }
    public ArrayList<Locacao> getLocacoes() { return locacoes; }
}
