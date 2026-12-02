package app;

import java.util.Scanner;
import modelo.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Locadora locadora = new Locadora("Locadora de Veículos");

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== Menu Principal ===");
            System.out.println("1. Veículos e Manutenção");
            System.out.println("2. Clientes");
            System.out.println("3. Locações e Relatórios");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            String entrada = scanner.nextLine();

            try {
                opcao = Integer.parseInt(entrada);

                switch (opcao) {
                    case 1:
                        menuVeiculos(scanner, locadora);
                        break;

                    case 2:
                        menuClientes(scanner, locadora);
                        break;

                    case 3:
                        menuLocacoesRelatorios(scanner, locadora);
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema.");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }

    private static void menuVeiculos(Scanner scanner, Locadora locadora) {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== Veículos e Manutenção ===");
            System.out.println("1. Cadastrar veículo");
            System.out.println("2. Listar veículos");
            System.out.println("3. Buscar veículo por placa");
            System.out.println("4. Alterar diária");
            System.out.println("5. Remover veículo");
            System.out.println("6. Enviar para manutenção");
            System.out.println("7. Retornar da manutenção");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine()); // Convertendo diretamente sem o uso de uma variável
                                                              // auxiliar.

                switch (opcao) {
                    case 1:
                        cadastrarVeiculo(scanner, locadora);
                        break;

                    case 2:
                        if (locadora.getVeiculos().isEmpty()) {
                            System.out.println("Nenhum veículo cadastrado.");
                        } else {
                            for (Veiculo veiculo : locadora.getVeiculos()) { // Exemplo de polimorfismo.
                                System.out.println(
                                        veiculo.consultarPlaca() + " - " +
                                                veiculo.consultarModelo() + " - R$ " +
                                                veiculo.consultarDiariaBase());
                            }
                        }

                        break;

                    case 3:
                        buscarVeiculo(scanner, locadora);
                        break;

                    case 4:
                        alterarDiaria(scanner, locadora);
                        break;

                    case 5:
                        removerVeiculo(scanner, locadora);
                        break;

                    case 6:
                        enviarParaManutencao(scanner, locadora);
                        break;

                    case 7:
                        retornarDaManutencao(scanner, locadora);
                        break;

                    case 0:
                        System.out.println("Voltando ao menu principal.");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                        break;

                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void cadastrarVeiculo(Scanner scanner, Locadora locadora) {
        System.out.println("Tipo: 1. Carro  2. Moto  3. Van");
        System.out.print("Escolha o tipo: ");
        int tipo = Integer.parseInt(scanner.nextLine());

        System.out.print("Placa: ");
        String placa = scanner.nextLine();

        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();

        System.out.print("Diária base: ");
        double diaria = Double.parseDouble(scanner.nextLine());

        Veiculo veiculo;

        switch (tipo) {
            case 1:
                System.out.print("Custo mensal de manutenção: ");
                double custoCarro = Double.parseDouble(scanner.nextLine());
                veiculo = new Carro(placa, modelo, diaria, custoCarro);
                break;

            case 2:
                veiculo = new Moto(placa, modelo, diaria);
                break;

            case 3:
                System.out.print("Custo mensal de manutenção: ");
                double custoVan = Double.parseDouble(scanner.nextLine());
                veiculo = new Van(placa, modelo, diaria, custoVan);
                break;

            default:
                System.out.println("Tipo inválido.");
                return;
        }

        locadora.cadastrarVeiculo(veiculo);
        System.out.println("Veículo cadastrado com sucesso.");
    }

    private static void buscarVeiculo(Scanner scanner, Locadora locadora) {
        System.out.print("Digite a placa: ");
        String placa = scanner.nextLine();

        Veiculo veiculo = locadora.buscarVeiculoPorPlaca(placa);

        if (veiculo == null) {
            System.out.println("Veículo não encontrado.");
        } else {
            System.out.println("Placa: " + veiculo.consultarPlaca());
            System.out.println("Modelo: " + veiculo.consultarModelo());
            System.out.println("Diária: R$ " + veiculo.consultarDiariaBase());
            System.out.println("Disponível: " + veiculo.isDisponivel());
            System.out.println("Em manutenção: " + veiculo.isEmManutencao());
        }
    }

    private static void alterarDiaria(Scanner scanner, Locadora locadora) {
        System.out.print("Digite a placa do veículo: ");
        String placa = scanner.nextLine();

        System.out.print("Digite a nova diária: ");
        double novaDiaria = Double.parseDouble(scanner.nextLine());

        locadora.alterarDiariaVeiculo(placa, novaDiaria);
        System.out.println("Diária alterada com sucesso.");
    }

    private static void removerVeiculo(Scanner scanner, Locadora locadora) {
        System.out.print("Digite a placa do veículo: ");
        String placa = scanner.nextLine();

        locadora.removerVeiculo(placa);
        System.out.println("Veículo removido com sucesso.");
    }

    private static void enviarParaManutencao(Scanner scanner, Locadora locadora) {
        System.out.print("Digite a placa do veículo: ");
        String placa = scanner.nextLine();

        locadora.enviarVeiculoParaManutencao(placa);
        System.out.println("Veículo enviado para manutenção.");
    }

    private static void retornarDaManutencao(Scanner scanner, Locadora locadora) {
        System.out.print("Digite a placa do veículo: ");
        String placa = scanner.nextLine();

        locadora.retornarVeiculoDaManutencao(placa);
        System.out.println("Veículo retornou da manutenção.");
    }

    private static void menuClientes(Scanner scanner, Locadora locadora) {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== Menu Clientes ===");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("3. Buscar Cliente por CPF");
            System.out.println("4. Alterar Telefone do Cliente");
            System.out.println("5. Remover Cliente");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        cadastrarCliente(scanner, locadora);
                        break;
                    case 2:
                        if (locadora.getClientes().isEmpty()) {
                            System.out.println("Nenhum cliente cadastrado.");
                        } else {
                            for (Cliente cliente : locadora.getClientes()) {
                                System.out.println(
                                        "CPF: " + cliente.getDocumento() +
                                                ", Nome: " + cliente.getNome() +
                                                ", Telefone: " + cliente.getTelefone() + "\n\n");
                            }
                        }
                    default:
                        System.out.println("Opção inválida.");
                        break;

                    case 3:
                        buscarCliente(scanner, locadora);
                        break;

                    case 4:
                        alterarTelefoneCliente(scanner, locadora);
                        break;

                    case 5:
                        removerCliente(scanner, locadora);
                        break;

                    case 0:
                        System.out.println("Voltando ao menu principal.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void cadastrarCliente(Scanner scanner, Locadora locadora) {
        System.out.println("Tipo: 1. Pessoa Física (CPF)  2. Empresa (CNPJ)");
        System.out.print("Escolha o tipo: ");
        int tipo = Integer.parseInt(scanner.nextLine());

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Documento (digite apenas números): ");
        String documento = scanner.nextLine();

        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        Cliente cliente;

        switch (tipo) {
            case 1:
                cliente = new ClientePessoaFisica(nome, documento, telefone);
                break;

            case 2:
                cliente = new ClienteEmpresa(nome, documento, telefone);
                break;

            default:
                System.out.println("Tipo inválido.");
                return;
        }
        locadora.cadastrarCliente(cliente);
        System.out.println("Cliente cadastrado com sucesso.");

    }

    private static void buscarCliente(Scanner scanner, Locadora locadora) {
        System.out.print("Digite o CPF ou CNPJ do cliente: ");
        String documento = scanner.nextLine();

        Cliente cliente = locadora.buscarClientePorDocumento(documento);

        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
        } else {
            System.out.println("Nome: " + cliente.getNome());
            System.out.println("Documento: " + cliente.getDocumento());
            System.out.println("Telefone: " + cliente.getTelefone());
            System.out.println("Desconto: " + (cliente.percentualDeDesconto() * 100) + "%");
        }
    }

    private static void alterarTelefoneCliente(Scanner scanner, Locadora locadora) {
        System.out.print("Digite o documento do cliente: ");
        String documento = scanner.nextLine();

        System.out.print("Digite o novo telefone: ");
        String novoTelefone = scanner.nextLine();

        locadora.alterarTelefoneCliente(documento, novoTelefone);
        System.out.println("Telefone alterado com sucesso.");
    }

    private static void removerCliente(Scanner scanner, Locadora locadora) {
        System.out.print("Digite o documento do cliente: ");
        String documento = scanner.nextLine();

        locadora.removerCliente(documento);
        System.out.println("Cliente removido com sucesso.");
    }


    private static void menuLocacoesRelatorios(Scanner scanner, Locadora locadora) {
        private static void menuLocacoesRelatorios(Scanner scanner, Locadora locadora) {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== Locações e Relatórios ===");
            System.out.println("1. Alugar veículo");
            System.out.println("2. Devolver veículo");
            System.out.println("3. Estender aluguel");
            System.out.println("4. Adicionar garagem");
            System.out.println("5. Listar veículos disponíveis");
            System.out.println("6. Listar aluguéis em andamento");
            System.out.println("7. Histórico de aluguéis do cliente");
            System.out.println("8. Custo mensal total de manutenção");
            System.out.println("9. Faturamento total da locadora");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        realizarAluguel(scanner, locadora);
                        break;

                    case 2:
                        realizarDevolucao(scanner, locadora);
                        break;

                    case 3:
                        realizarExtensao(scanner, locadora);
                        break;

                    case 4:
                        adicionarGaragem(scanner, locadora);
                        break;

                    case 5:
                        if (locadora.listarVeiculosDisponiveis().isEmpty()) {
                            System.out.println("Nenhum veículo disponível no momento.");
                        } else {
                            for (Veiculo v : locadora.listarVeiculosDisponiveis()) {
                                System.out.println(
                                        v.consultarPlaca() + " - " +
                                                v.consultarModelo() + " - R$ " +
                                                v.consultarDiariaBase());
                            }
                        }
                        break;

                    case 6:
                        if (locadora.listarAlugueisEmAndamento().isEmpty()) {
                            System.out.println("Nenhum aluguel em andamento.");
                        } else {
                            for (Aluguel a : locadora.listarAlugueisEmAndamento()) {
                                System.out.println(
                                        "Código: " + a.getCodigo() +
                                                " | Cliente: " + a.getCliente().getNome() +
                                                " | Veículo: " + a.getVeiculo().consultarPlaca() +
                                                " | Dias: " + a.getDias() +
                                                " | Valor: R$ " + a.getValorPago());
                            }
                        }
                        break;

                    case 7:
                        exibirHistoricoCliente(scanner, locadora);
                        break;

                    case 8:
                        System.out.printf("Custo mensal total de manutenção: R$ %.2f%n",
                                locadora.calcularCustoMensalTotalManutencao());
                        break;

                    case 9:
                        System.out.printf("Faturamento total da locadora: R$ %.2f%n",
                                locadora.getFaturamentoTotal());
                        break;

                    case 0:
                        System.out.println("Voltando ao menu principal.");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void realizarAluguel(Scanner scanner, Locadora locadora) {
        System.out.print("Digite o documento do cliente: ");
        String documento = scanner.nextLine();

        System.out.print("Digite a placa do veículo: ");
        String placa = scanner.nextLine();

        System.out.print("Digite a quantidade de dias: ");
        int dias = Integer.parseInt(scanner.nextLine());

        Aluguel aluguel = locadora.alugarVeiculo(documento, placa, dias);
        System.out.printf("Aluguel realizado! Código: %d | Valor total: R$ %.2f%n",
                aluguel.getCodigo(), aluguel.getValorPago());
    }

    private static void realizarDevolucao(Scanner scanner, Locadora locadora) {
        System.out.print("Código do aluguel: ");
        int codigo = Integer.parseInt(scanner.nextLine());

        System.out.print("Dias de atraso (0 se no prazo): ");
        int diasAtraso = Integer.parseInt(scanner.nextLine());

        double multa = locadora.devolverVeiculo(codigo, diasAtraso);
        System.out.printf("Veículo devolvido! Multa por atraso: R$ %.2f%n", multa);
    }

    private static void realizarExtensao(Scanner scanner, Locadora locadora) {
        System.out.print("Código do aluguel: ");
        int codigo = Integer.parseInt(scanner.nextLine());

        System.out.print("Dias extras: ");
        int diasExtras = Integer.parseInt(scanner.nextLine());

        double valorAdicional = locadora.estenderAluguel(codigo, diasExtras);
        System.out.printf("Aluguel estendido! Valor adicional: R$ %.2f%n", valorAdicional);
    }

    private static void adicionarGaragem(Scanner scanner, Locadora locadora) {
        System.out.print("Nome/Identificação da garagem: ");
        String nome = scanner.nextLine();

        System.out.print("Custo mensal de manutenção da garagem: ");
        double custoMensal = Double.parseDouble(scanner.nextLine());

        Garagem garagem = new Garagem(nome, custoMensal);
        locadora.adicionarGaragem(garagem);
        System.out.println("Garagem adicionada com sucesso.");
    }

    private static void exibirHistoricoCliente(Scanner scanner, Locadora locadora) {
        System.out.print("Documento do cliente: ");
        String documento = scanner.nextLine();

        var historico = locadora.listarHistoricoCliente(documento);
        if (historico.isEmpty()) {
            System.out.println("Nenhum aluguel encontrado para este cliente.");
        } else {
            for (Aluguel a : historico) {
                System.out.println(
                        "Código: " + a.getCodigo() +
                                " | Veículo: " + a.getVeiculo().consultarPlaca() +
                                " | Dias: " + a.getDias() +
                                " | Valor: R$ " + a.getValorPago() +
                                " | Encerrado: " + a.isEncerrado());
            }
        }
    }
    }

}
