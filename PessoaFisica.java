import java.util.ArrayList;

public class PessoaFisica extends Cliente {
    private String cpf;
    ArrayList<Locacao> locacoes;

    public PessoaFisica(String nome, String telefone, String endereco, String cpf) {
        super(nome, telefone, endereco);
        this.cpf = cpf;
        this.locacoes = new ArrayList<>();
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    @Override
    public boolean podeAlugar() {
        return locacoes.size() == 0;
    }
}
