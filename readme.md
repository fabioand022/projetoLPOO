# Jogo da Velha Dinâmico em Java

Um jogo da velha feito em Java para terminal, com suporte a tabuleiros customizáveis ($n \times n$), pontuação entre partidas e suporte para dois jogadores locais.

## Sobre o Projeto

Este projeto consiste em uma implementação do clássico **Jogo da Velha** via console. A aplicação foi estruturada em classes distintas para separar as responsabilidades do fluxo de jogo, exibição de interface e validações.

### Destaques
- **Tabuleiro Dinâmico:** Escolha tamanhos de $2 \times 2$ até $9 \times 9$.
- **Personalização:** Definição dos nomes dos jogadores e escolha do ícone (`X` ou `O`).
- **Placar e Partidas:** Controle de pontuação contínuo com opção de jogar novamente.
- **Validação de Jogadas:** Detecção automática de linhas, colunas e diagonais vitoriosas para qualquer tamanho de matriz $n \times n$.

---

## Arquitetura do Projeto

O código-fonte é dividido em 4 classes principais:

1. **`Main.java`**
   - Ponto de entrada do programa (`main`).
   - Coleta os nomes dos dois jogadores e valida a dimensão $n$ do tabuleiro.
   - Gerencia a instância principal do `Scanner`.

2. **`Inicio.java`**
   - Responsável pela renderização visual do tabuleiro e das marcações das coordenadas no terminal.

3. **`Meio.java`**
   - Contém o loop principal da partida e a lógica da mecânica de jogo.
   - Trata a alternância de turnos, leitura das posições informadas pelos jogadores e atualização de pontuação.

4. **`Fim.java`**
   - Fornece métodos utilitários de encerramento e validação:
     - Limpeza do tabuleiro.
     - Verificação das condições de vitória (linhas, colunas, diagonal principal e secundária).
     - Confirmação de nova partida.

---

## Requisitos

- **Java JDK:** Versão 11 ou superior (devido ao uso do método `String.repeat()`).

---

## Como Executar

1. **Clonar ou baixar o repositório:**
   Certifique-se de que todos os arquivos (`Main.java`, `Inicio.java`, `Meio.java`, `Fim.java`) estejam na mesma pasta.

2. **Compilar os arquivos:**
   Abra o terminal no diretório do projeto e execute:
   ```bash
   javac *.java
   ```

3. **Iniciar o jogo:**
   ```bash
   java Main
   ```

---

## Como Jogar

1. Digite o nome do **Jogador 1** e do **Jogador 2**.
2. Defina o tamanho do tabuleiro $n$ (de 2 a 9).
3. O Jogador 1 escolhe o ícone inicial (`X` ou `O`).
4. A cada turno, informe o número da **linha** e da **coluna** onde deseja posicionar sua jogada.
5. O jogo encerra quando um jogador completar uma linha, coluna ou diagonal, ou quando o tabuleiro ficar cheio (empate).
6. Responda com `S` (Sim) ou `N` (Não) para definir se deseja iniciar uma nova partida com o mesmo placar.
