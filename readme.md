# ❌⭕ Jogo da Velha Personalizável em Java

Uma implementação flexível e em linha de comando (CLI) do clássico **Jogo da Velha**, desenvolvida em Java. O diferencial deste projeto é permitir a escolha do tamanho do tabuleiro (de 2x2 até 9x9) e a contagem de pontuação em partidas consecutivas.

---

## 📌 Sumário

- [Funcionalidades](#-funcionalidades)
- [Estrutura do Projeto](#-estrutura-do-projeto)
- [Pré-requisitos](#-pré-requisitos)
- [Como Executar](#-como-executar)
- [Como Jogar](#-como-jogar)
- [Lógica de Verificação de Vitória](#-lógica-de-verificação-de-vitória)

---

## ✨ Funcionalidades

- 📏 **Tamanho Dinâmico do Tabuleiro:** O jogador pode escolher dimensões de **2x2 até 9x9**.
- 🔀 **Escolha de Ícones:** Permite escolher entre jogar com `X` ou `O`.
- 📊 **Placar da Sessão:** Acompanhamento contínuo da pontuação entre as partidas.
- ⚡ **Detecção Eficiente de Vitória:** Verificação imediata por linha, coluna e diagonais (principal e secundária).
- 🧹 **Reinício de Partida:** Opção para jogar novamente mantendo o placar atualizado e limpando o tabuleiro.

---

## 📁 Estrutura do Projeto

O código-fonte está dividido em duas classes principais:

```text
.
├── JogoDaVelha.java      # Métodos Utilitários (exibição, limpeza, verificação de vitória)
└── MainJogoDaVelha.java  # Fluxo principal do jogo, gerenciamento de turnos e pontuação
```

### Detalhes dos Arquivos:

- **`JogoDaVelha.java`**:
  - `exibirTabuleiro(char[][] tabuleiro, int n)`: Renderiza o tabuleiro com numeração de linhas/colunas e divisores adaptativos.
  - `limparTabuleiro(char[][] tabuleiro, int n)`: Reseta todas as posições para espaço em branco.
  - `verificarVitoria(...)`: Checa dinamicamente se a última jogada completou uma sequência vitoriosa.
  - `resetarPartida()`: Pergunta aos jogadores se desejam iniciar um novo confronto.

- **`MainJogoDaVelha.java`**:
  - Captura as preferências iniciais (dimensão $n$, ícone inicial).
  - Executa o loop principal de partidas e alternância de turnos.
  - Trata validação de entradas e contagem do placar.

---

## 🛠️ Pré-requisitos

Para rodar o projeto você precisará apenas do **JDK (Java Development Kit)** instalado em sua máquina (versão 11 ou superior recomendada).

Para verificar se o Java está instalado, rode no terminal:
```bash
java -version
```

---

## 🚀 Como Executar

1. **Clone ou baixe o repositório** contendo os arquivos `JogoDaVelha.java` e `MainJogoDaVelha.java`.
2. **Abra o terminal** na pasta do projeto.
3. **Compile** os arquivos Java:
   ```bash
   javac JogoDaVelha.java MainJogoDaVelha.java
   ```
4. **Execute** a classe principal:
   ```bash
   java MainJogoDaVelha
   ```

---

## 🎮 Como Jogar

1. **Defina a Dimensão ($n$):** Digite um número inteiro entre $2$ e $9$ para definir o tamanho da grade ($n \times n$).
2. **Escolha o Símbolo:** Escolha se o Jogador 1 será `X` ou `O`.
3. **Faça as Jogadas:**
   - Em seu turno, informe o **número da linha** (baseado nos números indicados nas margens).
   - Informe o **número da coluna**.
4. **Condição de Fim de Jogo:**
   - Ganha quem preencher primeiro uma linha, coluna ou diagonal completa.
   - Caso o tabuleiro encha sem vencedores, será declarada "Velha" (empate).
5. **Próxima Partida:** Ao final de uma rodada, responda com `S` (Sim) para jogar novamente mantendo o placar, ou `N` (Não) para encerrar.

---

## 🧠 Lógica de Verificação de Vitória

A checagem do vencedor ocorre em tempo $O(n)$ a cada jogada com base na última posição preenchida (`linha`, `coluna`):

1. **Linha:** Checa todos os elementos de `tabuleiro[linha][i]`.
2. **Coluna:** Checa todos os elementos de `tabuleiro[i][coluna]`.
3. **Diagonal Principal:** Verificada apenas se $i == j$.
4. **Diagonal Secundária:** Verificada para elementos onde $j = n - i - 1$.