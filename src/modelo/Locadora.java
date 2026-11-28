package modelo;

import java.util.ArrayList;
import java.util.List;

public class Locadora {
    // Valor provisório até o grupo definir a multa diária.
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
