import java.util.Scanner;
    
public class Meio {

    // Escolher o ícone /////////////////////////
    public static void jogar(Scanner scanner, int n, char jogadorAtual, char p1, char p2, String nomeP1, String nomeP2) {
        
    
        while (jogadorAtual != 'X' && jogadorAtual != 'O') {
            System.out.print(nomeP1+" escolha seu ícone: X ou O: ");
            jogadorAtual = Character.toUpperCase(scanner.next().charAt(0));

            
            if (jogadorAtual != 'X' && jogadorAtual != 'O'){
                System.out.println("Ícone indisponível para o jogo, escolha novamente\n");};
        };
        
        p1 = jogadorAtual;
        p2 = (jogadorAtual == 'X') ? 'O' : 'X';

        System.out.println(nomeP1 + " (" + p1 + ") vs " + nomeP2 + " (" + p2 + ")");


        ////// Começar o jogo \\\\\\
        
        
        /// Definir variáveis
        boolean jogoEmAndamento = true;
        int numDePartidas = 1, jogadas = 0;
        char jogarNovamente = 'Z';
        int pontuacao1 = 0, pontuacao2 = 0;
        int n_2 = (n*n);


        /// Criar tabuleiro n x n
        char [][] tabuleiro = new char [n][n];

        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                tabuleiro[i][j] = ' ';}
            }
        
        
        ///// Título em cima do jogo
        System.out.println("=== JOGO DA VELHA EM JAVA ===\n");

        
        //Aqui o jogo começa de fato
        while (jogoEmAndamento) {

            // Mostra o tabuleiro atual
            System.out.println("\n== PARTIDA "+numDePartidas+" ==\n");
            Inicio.exibirTabuleiro(tabuleiro,n);

            
            // Vez do jogadorAtual
            System.out.println("\nVez do jogador " + jogadorAtual);
            System.out.print("Digite o número da linha: "); ////////// PROBLEMAAAAAAAAAAA
            int linha = scanner.nextInt()-1;
            System.out.print("Digite o número da coluna: "); ////////// PROBLEMAAAAAAAAAAA
            int coluna = scanner.nextInt()-1;
            
            // Valida se a jogada é válida
            if (linha >= 0 && linha < n && coluna >= 0 && coluna < n) {
                if (tabuleiro[linha][coluna] == ' ') {
                    tabuleiro[linha][coluna] = jogadorAtual;
                    jogadas++;
                    
                    // Verifica se alguém ganhou (linhas, colunas e diagonais)
                    boolean ganhou = (Fim.verificarVitoria(tabuleiro, n, linha, coluna, jogadorAtual) );
                    
                    if (ganhou) {
                        Inicio.exibirTabuleiro(tabuleiro,n);
                        System.out.println("\nParabéns! O jogador " + jogadorAtual + " venceu!");

                        //Soma 1 de pontuacao ao vencedor
                        if (jogadorAtual == p1) {
                            pontuacao1++;
                        }
                        else {
                            pontuacao2++;
                        }

                        System.out.println("Pontuação final: Jogador 1 | "+pontuacao1+" pontos -- Jogador 2 | "+pontuacao2+" pontos");
                        jogarNovamente = Fim.resetarPartida(scanner);
                    }

                    else if (jogadas == (n_2)) {
                        Inicio.exibirTabuleiro(tabuleiro,n);
                        System.out.println("\nDeu velha! O jogo empatou.");
                        jogarNovamente = Fim.resetarPartida(scanner);
                    }

                    else if (ganhou == false && jogadas != (n_2)) {
                    
                        // Troca de jogador
                        jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
                    }

                    
                    if (jogarNovamente == 'N' || jogarNovamente == 'S'){ //Verifica se quer jogar novamente

                        Fim.limparTabuleiro(tabuleiro,n);
                        ganhou = false;
                        jogadas = 0; 
                        
                        if (jogarNovamente == 'N'){ // Não quer jogar de novo
                            jogoEmAndamento = false;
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
                System.out.println("\n[Erro] Posição inválida! Digite valores entre 1 e " + n + ".");
            }
        } 
    }
}
