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
        if (manuteniveis.contains(g)) {
            throw new IllegalArgumentException("Essa garagem já foi adicionada.");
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
}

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
