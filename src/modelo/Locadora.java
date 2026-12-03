package modelo;

import java.util.ArrayList;
import java.util.List;

public class Locadora {
    public static final double MULTA_DIARIA_ATRASO = 50.0;

    private final String nome;
    private final List<Veiculo> veiculos;
    private final List<Cliente> clientes;
    private final List<Aluguel> alugueis;
    private final List<Manutenivel> manuteniveis;
    private double faturamentoTotal;

    public Locadora(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da locadora deve ser informado.");
        }

        this.nome = nome;
        this.veiculos = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.alugueis = new ArrayList<>();
        this.manuteniveis = new ArrayList<>();
        this.faturamentoTotal = 0.0;
    }

    public void cadastrarVeiculo(Veiculo v) {
        if (v == null) {
            throw new IllegalArgumentException("O veículo deve ser informado.");
        }
        if (buscarVeiculoPorPlaca(v.consultarPlaca()) != null) {
            throw new IllegalArgumentException("Já existe um veículo com essa placa.");
        }

        veiculos.add(v);
        if (v instanceof Manutenivel manutenivel) {
            manuteniveis.add(manutenivel);
        }
    }

    public void cadastrarCliente(Cliente c) {
        if (c == null) {
            throw new IllegalArgumentException("O cliente deve ser informado.");
        }
        if (buscarClientePorDocumento(c.getDocumento()) != null) {
            throw new IllegalArgumentException("Já existe um cliente com esse documento.");
        }

        clientes.add(c);
    }

    public void adicionarGaragem(Garagem g) {
        if (g == null) {
            throw new IllegalArgumentException("A garagem deve ser informada.");
        }
        for (Manutenivel item : manuteniveis) {
            if (item instanceof Garagem garagem && garagem.getNome().equalsIgnoreCase(g.getNome())) {
                throw new IllegalArgumentException("Já existe uma garagem com esse nome.");
            }
        }

        manuteniveis.add(g);
    }

    public Veiculo buscarVeiculoPorPlaca(String placa) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.consultarPlaca().equalsIgnoreCase(placa)) {
                return veiculo;
            }
        }
        return null;
    }

    public Cliente buscarClientePorDocumento(String documento) {
        for (Cliente cliente : clientes) {
            if (cliente.getDocumento().equals(documento)) {
                return cliente;
            }
        }
        return null;
    }

    public Aluguel buscarAluguelPorCodigo(int codigo) {
        for (Aluguel aluguel : alugueis) {
            if (aluguel.getCodigo() == codigo) {
                return aluguel;
            }
        }
        return null;
    }

    public List<Veiculo> getVeiculos() {
        return List.copyOf(veiculos);
    }

    public List<Cliente> getClientes() {
        return List.copyOf(clientes);
    }

    public List<Aluguel> getAlugueis() {
        return List.copyOf(alugueis);
    }
    // Continuação james 
    // 1. Realizar aluguel
public Aluguel alugarVeiculo(String documentoCliente, String placaVeiculo, int dias) {
    if (dias <= 0) {
        throw new IllegalArgumentException("O número de dias deve ser positivo.");
    }

    Cliente cliente = buscarClientePorDocumento(documentoCliente);

    if (cliente == null) {
        throw new IllegalArgumentException("Cliente não encontrado.");
    }

    Veiculo veiculo = buscarVeiculoPorPlaca(placaVeiculo);

    if (veiculo == null) {
        throw new IllegalArgumentException("Veículo não encontrado.");
    }

    if (!veiculo.isDisponivel() || veiculo.isEmManutencao()) {
        throw new IllegalStateException("Veículo indisponível para aluguel.");
    }

    double valorBruto = veiculo.calcularAluguel(dias);
    double desconto = cliente.percentualDeDesconto();
    double valorFinal = valorBruto * (1 - desconto);

    Aluguel aluguel = new Aluguel(cliente, veiculo, dias, valorFinal);

    alugueis.add(aluguel);
    veiculo.alterarDisponivel(false);
    faturamentoTotal += valorFinal;

    return aluguel;
}

// 2. Devolver veículo
public double devolverVeiculo(int codigoAluguel, int diasAtraso) {
    if (diasAtraso < 0) {
        throw new IllegalArgumentException("Os dias de atraso não podem ser negativos.");
    }

    Aluguel aluguel = buscarAluguelPorCodigo(codigoAluguel);

    if (aluguel == null) {
        throw new IllegalArgumentException("Aluguel não encontrado.");
    }

    if (aluguel.isEncerrado()) {
        throw new IllegalStateException("O aluguel já foi encerrado.");
    }

    double multa = diasAtraso * MULTA_DIARIA_ATRASO;

    aluguel.encerrar(diasAtraso, multa);
    aluguel.getVeiculo().alterarDisponivel(true);

    faturamentoTotal += multa;

    return multa;
}

// 3. Estender aluguel
public double estenderAluguel(int codigoAluguel, int diasExtras) {
    if (diasExtras <= 0) {
        throw new IllegalArgumentException("Os dias extras devem ser positivos.");
    }

    Aluguel aluguel = buscarAluguelPorCodigo(codigoAluguel);

    if (aluguel == null) {
        throw new IllegalArgumentException("Aluguel não encontrado.");
    }

    if (aluguel.isEncerrado()) {
        throw new IllegalStateException("O aluguel já foi encerrado.");
    }

    Cliente cliente = aluguel.getCliente();
    Veiculo veiculo = aluguel.getVeiculo();

    double valorBruto = veiculo.calcularAluguel(diasExtras);
    double desconto = cliente.percentualDeDesconto();
    double valorAdicional = valorBruto * (1 - desconto);

    aluguel.adicionarDias(diasExtras, valorAdicional);

    faturamentoTotal += valorAdicional;

    return valorAdicional;
}

// 4. Listar veículos disponíveis
public List<Veiculo> listarVeiculosDisponiveis() {
    List<Veiculo> disponiveis = new ArrayList<>();

    for (Veiculo veiculo : veiculos) {
        if (veiculo.isDisponivel()) {
            disponiveis.add(veiculo);
        }
    }

    return disponiveis;
}

// 5. Listar aluguéis em andamento
public List<Aluguel> listarAlugueisEmAndamento() {
    List<Aluguel> emAndamento = new ArrayList<>();

    for (Aluguel aluguel : alugueis) {
        if (!aluguel.isEncerrado()) {
            emAndamento.add(aluguel);
        }
    }

    return emAndamento;
}

// 6. Histórico de aluguéis do cliente
public List<Aluguel> listarHistoricoCliente(String documento) {
    if (documento == null || documento.isBlank()) {
        throw new IllegalArgumentException("O documento deve ser informado.");
    }

    List<Aluguel> historico = new ArrayList<>();

    for (Aluguel aluguel : alugueis) {
        if (aluguel.getCliente().getDocumento().equals(documento)) {
            historico.add(aluguel);
        }
    }

    return historico;
}

// 7. Calcular custo mensal total de manutenção
public double calcularCustoMensalTotalManutencao() {
    double total = 0.0;

    for (Manutenivel item : manuteniveis) {
        total += item.custoMensalDeManutencao();
    }

    return total;
}

// 8. Consultar faturamento total
public double getFaturamentoTotal() {
    return faturamentoTotal;
}

    // Codigo do Iago S.
    
    public void alterarDiariaVeiculo(String placa, double novaDiaria) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("A placa deve ser informada.");
        }
        if (novaDiaria <= 0) {
            throw new IllegalArgumentException("A nova diária deve ser maior que zero.");
        }

        Veiculo veiculo = buscarVeiculoPorPlaca(placa);
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo não encontrado com a placa informada.");
        }

        veiculo.alterarDiariaBase(novaDiaria);
    }

    public void removerVeiculo(String placa) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("A placa deve ser informada.");
        }

        Veiculo veiculo = buscarVeiculoPorPlaca(placa);
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo não encontrado com a placa informada.");
        }
        if (!veiculo.isDisponivel()) {
            throw new IllegalStateException("Não é possível remover um veículo alugado ou indisponível.");
        }

        veiculos.remove(veiculo);
        if (veiculo instanceof Manutenivel manutenivel) {
            manuteniveis.remove(manutenivel);
        }
    }

    public void alterarTelefoneCliente(String documento, String novoTelefone) {
        if (documento == null || documento.isBlank()) {
            throw new IllegalArgumentException("O documento deve ser informado.");
        }

        Cliente cliente = buscarClientePorDocumento(documento);
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não encontrado com o documento informado.");
        }

        cliente.alterarTelefone(novoTelefone);
    }

    public void removerCliente(String documento) {
        if (documento == null || documento.isBlank()) {
            throw new IllegalArgumentException("O documento deve ser informado.");
        }

        Cliente cliente = buscarClientePorDocumento(documento);
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não encontrado com o documento informado.");
        }

        for (Aluguel aluguel : alugueis) {
            if (aluguel.getCliente().equals(cliente) && !aluguel.isEncerrado()) {
                throw new IllegalStateException("Não é possível remover um cliente com aluguel em andamento.");
            }
        }

        clientes.remove(cliente);
    }

    public void enviarVeiculoParaManutencao(String placa) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("A placa deve ser informada.");
        }

        Veiculo veiculo = buscarVeiculoPorPlaca(placa);
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo não encontrado com a placa informada.");
        }
        if (veiculo.isEmManutencao()) {
            throw new IllegalStateException("O veículo já está em manutenção.");
        }
        if (!veiculo.isDisponivel()) {
            throw new IllegalStateException("O veículo não está disponível no momento.");
        }

        veiculo.alterarEmManutencao(true);
        veiculo.alterarDisponivel(false);
    }

    public void retornarVeiculoDaManutencao(String placa) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("A placa deve ser informada.");
        }

        Veiculo veiculo = buscarVeiculoPorPlaca(placa);
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo não encontrado com a placa informada.");
        }
        if (!veiculo.isEmManutencao()) {
            throw new IllegalStateException("O veículo não está em manutenção.");
        }

        veiculo.alterarEmManutencao(false);
        veiculo.alterarDisponivel(true);
    }

    public String getNome() {
        return nome;
    }
}
