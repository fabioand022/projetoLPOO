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
        
        char jogadorAtual = 'X';
        boolean jogoEmAndamento = true;
        int jogadas = 0;
        
        System.out.println("=== JOGO DA VELHA EM JAVA ===");
        
        while (jogoEmAndamento) {
            // Mostra o tabuleiro atual
            System.out.println("
  0   1   2");
            for (int i = 0; i < 3; i++) {
                System.out.print(i + " ");
                for (int j = 0; j < 3; j++) {
                    System.out.print(" " + tabuleiro[i][j] + " ");
                    if (j < 2) System.out.print("|");
                }
                System.out.println();
                if (i < 2) System.out.println(" ---+---+---");
            }
            
            // Vez do jogador
            System.out.println("
Vez do jogador " + jogadorAtual);
            System.out.print("Digite a linha (0, 1 ou 2): ");
            int linha = scanner.nextInt();
            System.out.print("Digite a coluna (0, 1 ou 2): ");
            int coluna = scanner.nextInt();
            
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
                        jogoEmAndamento = false;
                    } else if (jogadas == 9) {
                        exibirTabuleiro(tabuleiro);
                        System.out.println("\nDeu velha! O jogo empatou.");
                        jogoEmAndamento = false;
                    } else {
                        // Troca de jogador
                        jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
                    }
                    
                } else {
                    System.out.println("\n[Erro] Essa posição já está ocupada! Tente de novo.");
                }
            } else {
                System.out.println("\n[Erro] Posição inválida! Digite valores entre 0 e 2.");
            }
        }
        
        scanner.close();
    }
    
    // Método auxiliar para exibir o tabuleiro
    public static void exibirTabuleiro(char[][] tabuleiro) {
        System.out.println("\n  0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + tabuleiro[i][j] + " ");
                if (j < 2) System.out.print("|");
            }
            System.out.println();
            if (i < 2) System.out.println(" ---+---+---");
        }
    }
}
