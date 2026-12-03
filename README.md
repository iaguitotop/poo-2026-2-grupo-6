# Projeto POO - Grupo 6 - Locadora de veículos
## Integrantes
1. iaguitotop - iaguitosdev.for@gmail.com
2. hansel-oliveira - hanseloliveira27@gmail.com
3. jamesexesilva-hash - jamesexesilva@gmail.com
4. kirliepoc - iagosales96171@gmail.com
5. nicolascpessoal-stack - nicolascpessoal@gmail.com

## 1. Como executar
1. Clone o repositório: `git clone <https://github.com/iaguitotop/poo-2026-2-grupo-6>`
2. Abra o projeto na sua IDE (IntelliJ / Eclipse / VS Code) configurado com **Java 17+**.
3. Execute o método `main` da classe `app.Main`.

## 2. Diagrama de Classes
![alt text](image.png)
## 3. Divisão de Tarefas (Quem fez o quê)
> Organizado de acordo com o histórico de commits do repositório.

### Iago A. (iaguitotop)
**Classes:** Cliente (abstrata) e Aluguel

**Contribuições:**
- Criação e organização do repositório: README, diagrama de classes, `.gitignore` e `CODEOWNERS`.
- Classe abstrata `Cliente` (nome, documento, telefone e `percentualDeDesconto()` abstrato).
- Classe `Aluguel` (código automático, ligação com Cliente e Veiculo, `adicionarDias` e `encerrar`).
- Ajustes nas regras de cálculo: acréscimo de 20% na Van, desconto na Moto, percentual de desconto de `ClienteEmpresa` e correção do cálculo de desconto na `Locadora`.
- Menu de **Clientes** no `Main` (CRUD completo).
- Revisão e merge dos Pull Requests, correção de conflitos e de código duplicado.

### Iago S. (kirliepoc)
**Classes:** ClientePessoaFisica e ClienteEmpresa

**Contribuições:**
- `ClientePessoaFisica` e `ClienteEmpresa`, herdando de `Cliente` e implementando `percentualDeDesconto()`.
- Método `alterarTelefone` em `Cliente`.
- Métodos de gerenciamento na `Locadora`: `alterarDiariaVeiculo`, `removerVeiculo`, `alterarTelefoneCliente`, `removerCliente`, `enviarVeiculoParaManutencao` e `retornarVeiculoDaManutencao`.

### Hansel (hansel-oliveira)
**Classes:** Veiculo (abstrata) e Moto

**Contribuições:**
- Classe abstrata `Veiculo` (placa, modelo, diária, disponibilidade, manutenção e `calcularAluguel(int dias)`).
- Classe `Moto`, com seu cálculo de aluguel.
- Menu de **Veículos e Manutenção** no `Main` (cadastrar, listar, buscar, alterar diária, remover, enviar e retornar da manutenção).

### James (jamesexesilva-hash)
**Classes:** Carro e Van

**Contribuições:**
- `Carro` e `Van`, herdando de `Veiculo` e implementando `Manutenivel`.
- Operações e relatórios da `Locadora`: `alugarVeiculo`, `devolverVeiculo` (com multa por atraso), `estenderAluguel`, `listarVeiculosDisponiveis`, `listarAlugueisEmAndamento`, `listarHistoricoCliente`, `calcularCustoMensalTotalManutencao` e `getFaturamentoTotal`.

### Nicolas (nicolascpessoal-stack)
**Classes:** Manutenivel (interface), Garagem e estrutura base da Locadora

**Contribuições:**
- Interface `Manutenivel` com `custoMensalDeManutencao()`.
- Classe `Garagem` (nome e custo mensal), implementando a interface.
- Estrutura base da `Locadora`: listas, `cadastrarVeiculo`, `cadastrarCliente`, `adicionarGaragem` e as buscas por placa, documento e código.
- Menu de **Locações e Relatórios** no `Main`.

## 4. Declaração de Uso de IA
O grupo utilizou ferramentas de Inteligência Artificial apenas como **suporte ao estudo**: para tirar dúvidas, entender melhor a estrutura do código e os conceitos de Programação Orientada a Objetos (herança, classes abstratas, interfaces, polimorfismo e encapsulamento) e revisar o código em busca de erros. A implementação das classes, as regras de negócio e as decisões de projeto foram feitas pelos integrantes do grupo.
