import java.util.Scanner;

public class MainJogoDaVelha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        char jogadorAtual = 'Z';    
        int n = 0;
        System.out.println("=== JOGO DA VELHA EM JAVA ===\n");

        // Matriz 3x3 para representar o tabuleiro
        
        char [][] tabuleiro = new char [3][3];

        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                tabuleiro[i][j] = ' ';}
            }
        
        while (jogadorAtual != 'X' && jogadorAtual != 'O') {
            System.out.print("Escolha seu ícone: X ou O: ");
            jogadorAtual = Character.toUpperCase(scanner.next().charAt(0));
            if (jogadorAtual != 'X' && jogadorAtual != 'O'){
                System.out.println("Ícone indisponível para o jogo, escolha novamente\n");};
        };
        
        boolean jogoEmAndamento = true;
        int jogadas = 0, numDePartidas = 1;
        char jogarNovamente = 'Z';

        
        while (jogoEmAndamento) {
            // Mostra o tabuleiro atual
            System.out.println("\n== PARTIDA "+numDePartidas+" ==\n");
            JogoDaVelha.exibirTabuleiro(tabuleiro);

            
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
                        JogoDaVelha.exibirTabuleiro(tabuleiro);
                        System.out.println("\nParabéns! O jogador " + jogadorAtual + " venceu!");
                        jogarNovamente = JogoDaVelha.resetarPartida();
                    }

                    else if (jogadas == 9) {
                        JogoDaVelha.exibirTabuleiro(tabuleiro);
                        System.out.println("\nDeu velha! O jogo empatou.");
                        jogarNovamente = JogoDaVelha.resetarPartida();
                    }

                    else if (ganhou == false && jogadas != 9) {
                    
                        // Troca de jogador
                        jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
                    }

                    
                    if (jogarNovamente == 'N' || jogarNovamente == 'S'){

                        JogoDaVelha.limparTabuleiro(tabuleiro);
                        ganhou = false;
                        jogadas = 0; 
                        
                        if (jogarNovamente == 'N'){ // Não quer jogar de novo
                        jogoEmAndamento = false;
                        scanner.close();
                        break;
                        }

                        else if (jogarNovamente == 'S') { // Quer jogar de novo
                        numDePartidas++; 
                        jogarNovamente = 'Z';
                        }
                    }
                    
                } else {
                    System.out.println("\n[Erro] Essa posição já está ocupada! Tente de novo.");
                }
            } else {
                System.out.println("\n[Erro] Posição inválida! Digite valores entre 1 e 3.");
            }
        }
    }
}
