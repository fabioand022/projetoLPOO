import java.util.Scanner;

public class Fim {

///////// MÉTODO pra limpar o tabuleiro \\\\\\\\\\\\\\\\\
    public static void limparTabuleiro (char[][] tabuleiro,int n){
    
    for (int i=0;i<n;i++){
        for (int j=0;j<n;j++){

            tabuleiro[i][j] = ' ';

            }}}

    //Reseta ou finaliza a partida dependendo do jogador
    public static char resetarPartida(Scanner scanner){
    
        char escolha = 'Z';
        while (escolha != 'S' && escolha != 'N'){
                            System.out.println("Deseja ir outra partida? 'S' ou 'N' ");
                            escolha = Character.toUpperCase(scanner.next().charAt(0));
                            
                        }

                        if (escolha != 'S' && escolha != 'N'){
                        System.out.println("Opção inválida, escolha novamente\n");};
                        
        return escolha;
    }

  ///////// MÉTODO pra verificar a vitoria a cada jogada \\\\\\\\\\\\\\\\\
    public static boolean verificarVitoria(char[][] tabuleiro, int n, int linha, int coluna, char jogadorAtual) {

    // 1. Verifica a linha
    boolean linhaCompleta = true;

    for (int i = 0; i < n; i++){
        if (tabuleiro[linha][i] != jogadorAtual){
            linhaCompleta = false;
            break;
        }
    }

    // 2. Verifica a coluna
    
   boolean colunaCompleta = true;

    for (int i = 0; i < n; i++){
        if (tabuleiro[i][coluna] != jogadorAtual){
            colunaCompleta = false;
            break;
        }
    }

    // 3. Verifica a diagonal principal
    boolean diagonalPrincipalCompleta = true;

    for (int i = 0; i < n; i++){
        if (tabuleiro[i][i] != jogadorAtual){
            diagonalPrincipalCompleta = false;
            break;
        }
    }

    // 4. Verifica a diagonal secundária

    boolean diagonalSecundariaCompleta = true;
        for (int i = 0; i < n; i++){
        if (tabuleiro[i][n-i-1] != jogadorAtual){
            diagonalSecundariaCompleta = false;
            break;
        }
    }

    // 5. Retorno do método

    if (linhaCompleta == true || colunaCompleta == true || diagonalPrincipalCompleta == true || diagonalSecundariaCompleta == true){
        return true;
    }
    else{
        return false;
    }
    
}
}