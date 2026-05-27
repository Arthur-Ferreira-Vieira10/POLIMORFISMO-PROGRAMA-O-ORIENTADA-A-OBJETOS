import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Locadora locadora = new Locadora("AutoLoc", "Rua Central, 200", "64999990000");

        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar veículo");
            System.out.println("2 - Cadastrar cliente");
            System.out.println("3 - Realizar locação");
            System.out.println("4 - Finalizar locação");
            System.out.println("5 - Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.println("Tipo: 1-Popular  2-SUV  3-Luxo");
                int tipo = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Marca: ");
                String marca = scanner.nextLine();
                System.out.print("Modelo: ");
                String modelo = scanner.nextLine();
                System.out.print("Placa: ");
                String placa = scanner.nextLine();
                System.out.print("Ano: ");
                int ano = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Valor locação: ");
                double valorLocacao = scanner.nextDouble();
                scanner.nextLine();
                System.out.print("Valor multa: ");
                double valorMulta = scanner.nextDouble();
                scanner.nextLine();

                if (tipo == 1) {
                    System.out.print("Possui ar-condicionado? (true/false): ");
                    boolean ar = scanner.nextBoolean();
                    scanner.nextLine();
                    locadora.cadastrarCarro(new CarroPopular(marca, modelo, placa, ano, valorLocacao, valorMulta, ar));
                } else if (tipo == 2) {
                    System.out.print("Tamanho porta-malas: ");
                    double portaMalas = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Tipo tração: ");
                    String tracao = scanner.nextLine();
                    System.out.print("Tipo combustível: ");
                    String combustivel = scanner.nextLine();
                    locadora.cadastrarCarro(new CarroSUV(marca, modelo, placa, ano, valorLocacao, valorMulta, portaMalas, tracao, combustivel));
                } else if (tipo == 3) {
                    System.out.print("Qtd airbags: ");
                    int airbags = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Tamanho porta-malas: ");
                    double portaMalas = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Possui GPS? (true/false): ");
                    boolean gps = scanner.nextBoolean();
                    scanner.nextLine();
                    locadora.cadastrarCarro(new CarroLuxo(marca, modelo, placa, ano, valorLocacao, valorMulta, airbags, portaMalas, gps));
                }

            } else if (opcao == 2) {
                System.out.println("Tipo: 1-Pessoa Física  2-Empresa");
                int tipo = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Telefone: ");
                String telefone = scanner.nextLine();
                System.out.print("Endereço: ");
                String endereco = scanner.nextLine();

                if (tipo == 1) {
                    System.out.print("CPF: ");
                    String cpf = scanner.nextLine();
                    locadora.cadastrarCliente(new PessoaFisica(nome, telefone, endereco, cpf));
                } else if (tipo == 2) {
                    System.out.print("CNPJ: ");
                    String cnpj = scanner.nextLine();
                    System.out.print("Representante: ");
                    String representante = scanner.nextLine();
                    locadora.cadastrarCliente(new Empresa(nome, telefone, endereco, cnpj, representante));
                }

            } else if (opcao == 3) {
                if (locadora.getCarros().isEmpty() || locadora.getClientes().isEmpty()) {
                    System.out.println("Cadastre veículos e clientes primeiro.");
                } else {
                    System.out.println("Carros disponíveis:");
                    for (int i = 0; i < locadora.getCarros().size(); i++) {
                        Carro c = locadora.getCarros().get(i);
                        if (c.isDisponivel()) {
                            System.out.println(i + " - " + c.getModelo() + " (" + c.getPlaca() + ")");
                        }
                    }
                    System.out.print("Número do carro: ");
                    int indiceCarro = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Clientes:");
                    for (int i = 0; i < locadora.getClientes().size(); i++) {
                        System.out.println(i + " - " + locadora.getClientes().get(i).getNome());
                    }
                    System.out.print("Número do cliente: ");
                    int indiceCliente = scanner.nextInt();
                    scanner.nextLine();

                    Carro carro = locadora.getCarros().get(indiceCarro);
                    Cliente cliente = locadora.getClientes().get(indiceCliente);
                    locadora.realizarLocacao(carro, cliente);
                }

            } else if (opcao == 4) {
                if (locadora.getLocacoes().isEmpty()) {
                    System.out.println("Nenhuma locação ativa.");
                } else {
                    System.out.println("Locações ativas:");
                    for (int i = 0; i < locadora.getLocacoes().size(); i++) {
                        Locacao l = locadora.getLocacoes().get(i);
                        System.out.println(i + " - " + l.getCarro().getModelo() + " | " + l.getCliente().getNome());
                    }
                    System.out.print("Número da locação: ");
                    int indice = scanner.nextInt();
                    scanner.nextLine();
                    locadora.finalizarLocacao(locadora.getLocacoes().get(indice));
                }
            }
        }
        scanner.close();
        System.out.println("Sistema encerrado.");
    }
}
