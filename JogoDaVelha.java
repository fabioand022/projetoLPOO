import java.util.Scanner;

public class JogoDaVelha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Matriz 3x3 para representar o tabuleiro
        char[][] tabuleiro = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };
        
        System.out.println("=== JOGO DA VELHA EM JAVA ===\n");

        char jogadorAtual = 'Z';
       
        while (jogadorAtual != 'X' && jogadorAtual != 'O') {
            System.out.print("Escolha seu ícone: X ou O: ");
            jogadorAtual = Character.toUpperCase(scanner.next().charAt(0));
            if (jogadorAtual != 'X' && jogadorAtual != 'O'){
                System.out.println("Ícone indisponível para o jogo, escolha novamente\n");};
        };
        
        boolean jogoEmAndamento = true;
        int jogadas = 0, q = 0;
        char jogarNovamente = 'Z';

        
        while (jogoEmAndamento) {
            // Mostra o tabuleiro atual
            System.out.println("\n== PARTIDA "+q+" ==\n");
            exibirTabuleiro(tabuleiro);

            
            // Vez do jogadorAtual
            System.out.println("\nVez do jogador " + jogadorAtual);
            System.out.print("Digite a linha (1, 2 ou 3): ");
            int linha = scanner.nextInt()-1;
            System.out.print("Digite a coluna (1, 2 ou 3): ");
            int coluna = scanner.nextInt()-1;
            
            // Valida se a jogada é válida
            if (linha >= 0 && linha < 3 && coluna >= 0 && coluna < 3) {
                if (tabuleiro[linha][coluna] == ' ') {
                    tabuleiro[linha][coluna] = jogadorAtual;
                    jogadas++;
                    
                    // Verifica se alguém ganhou (linhas, colunas e diagonais)
                    boolean ganhou = (
                        (tabuleiro[linha][0] == jogadorAtual && tabuleiro[linha][1] == jogadorAtual && tabuleiro[linha][2] == jogadorAtual) ||
                        (tabuleiro[0][coluna] == jogadorAtual && tabuleiro[1][coluna] == jogadorAtual && tabuleiro[2][coluna] == jogadorAtual) ||
                        (tabuleiro[0][0] == jogadorAtual && tabuleiro[1][1] == jogadorAtual && tabuleiro[2][2] == jogadorAtual) ||
                        (tabuleiro[0][2] == jogadorAtual && tabuleiro[1][1] == jogadorAtual && tabuleiro[2][0] == jogadorAtual)
                    );
                    
                    if (ganhou) {
                        exibirTabuleiro(tabuleiro);
                        System.out.println("\nParabéns! O jogador " + jogadorAtual + " venceu!");
                    } else if (jogadas == 9) {
                        exibirTabuleiro(tabuleiro);
                        System.out.println("\nDeu velha! O jogo empatou.");
                    } else {
                        // Troca de jogador
                        jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
                    }

                    

                    
                } else {
                    System.out.println("\n[Erro] Essa posição já está ocupada! Tente de novo.");
                }
            } else {
                System.out.println("\n[Erro] Posição inválida! Digite valores entre 1 e 3.");
            }
        }
        
        while (jogarNovamente != 'S' && jogarNovamente != 'N'){
        System.out.println("Deseja ir outra partida? 'S' ou 'N' ");
        jogarNovamente = Character.toUpperCase(scanner.next().charAt(0));

        if (jogarNovamente != 'S' && jogarNovamente != 'N'){
            System.out.println("Opção inválida, escolha novamente\n");};
        }

        if (jogarNovamente == 'N'){
            jogoEmAndamento = false;
        }
        else { q++;
        }

        scanner.close();
    }
    
    // Método pra exibir o tabuleiro
    public static void exibirTabuleiro(char[][] tabuleiro) {
    System.out.println("    0   1   2");
    System.out.print("  _____________\n");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " |");
            for (int j = 0; j < 3; j++) {
                    System.out.print(" " + tabuleiro[i][j] + " ");
                    System.out.print("|");
                }
            System.out.println();
            if (i < 3) System.out.print("  _____________\n");
        }
    }
}
