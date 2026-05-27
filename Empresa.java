import java.util.ArrayList;

public class Empresa extends Cliente {
    private String cnpj;
    private String representante;
    ArrayList<Locacao> locacoes;

    public Empresa(String nome, String telefone, String endereco, String cnpj, String representante) {
        super(nome, telefone, endereco);
        this.cnpj = cnpj;
        this.representante = representante;
        this.locacoes = new ArrayList<>();
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getRepresentante() {
        return representante;
    }

    public void setRepresentante(String representante) {
        this.representante = representante;
    }

    @Override
    public boolean podeAlugar() {
        return true;
    }
}
