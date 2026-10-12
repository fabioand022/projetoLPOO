import java.util.Scanner;

public class MainJogoDaVelha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ///// Declaração de variáveis
        char jogadorAtual = 'Z', jogarNovamente = 'Z';   
        int n = 0, n_2 = (n*n), jogadas = 0, numDePartidas = 1;
        boolean jogoEmAndamento = true;

        ///// Título em cima do jogo
        System.out.println("=== JOGO DA VELHA EM JAVA ===\n");

        //// Matriz nxn para representar o tabuleiro /////////////////////
        while (n<2 || n > 10){
            System.out.print("Quantas casas n por n terá o seu tabuleiro? Digite o valor de n: ");
            n = scanner.nextInt();

            if (n<2 || n > 10){
                System.out.println("Valor inválido!!!");
            }
        }

        char [][] tabuleiro = new char [n][n];

        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                tabuleiro[i][j] = ' ';}
            }
        
        //////////////////////////////////////////////
        
        // Escolher o ícone /////////////////////////
        while (jogadorAtual != 'X' && jogadorAtual != 'O') {
            System.out.print("Escolha seu ícone: X ou O: ");
            jogadorAtual = Character.toUpperCase(scanner.next().charAt(0));
            if (jogadorAtual != 'X' && jogadorAtual != 'O'){
                System.out.println("Ícone indisponível para o jogo, escolha novamente\n");};
        };
        /////////////////////////////////////
        


        
        while (jogoEmAndamento) {
            // Mostra o tabuleiro atual
            System.out.println("\n== PARTIDA "+numDePartidas+" ==\n");
            JogoDaVelha.exibirTabuleiro(tabuleiro);

            
            // Vez do jogadorAtual
            System.out.println("\nVez do jogador " + jogadorAtual);
            System.out.print("Digite a linha (1, 2 ou 3): "); ////////// PROBLEMAAAAAAAAAAA
            int linha = scanner.nextInt()-1;
            System.out.print("Digite a coluna (1, 2 ou 3): "); ////////// PROBLEMAAAAAAAAAAA
            int coluna = scanner.nextInt()-1;
            
            // Valida se a jogada é válida
            if (linha >= 0 && linha < n && coluna >= 0 && coluna < n) {
                if (tabuleiro[linha][coluna] == ' ') {
                    tabuleiro[linha][coluna] = jogadorAtual;
                    jogadas++;
                    
                    // Verifica se alguém ganhou (linhas, colunas e diagonais)
                    boolean ganhou = (JogoDaVelha.verificarVitoria(tabuleiro, n, linha, coluna, jogadorAtual) );
                    
                    if (ganhou) {
                        JogoDaVelha.exibirTabuleiro(tabuleiro);
                        System.out.println("\nParabéns! O jogador " + jogadorAtual + " venceu!");
                        jogarNovamente = JogoDaVelha.resetarPartida();
                    }

                    else if (jogadas == (n_2)) {
                        JogoDaVelha.exibirTabuleiro(tabuleiro);
                        System.out.println("\nDeu velha! O jogo empatou.");
                        jogarNovamente = JogoDaVelha.resetarPartida();
                    }

                    else if (ganhou == false && jogadas != (n_2)) {
                    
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
