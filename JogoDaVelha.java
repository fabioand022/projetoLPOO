import java.util.Scanner;


// Método pra exibir o tabuleiro
public class JogoDaVelha {

    static Scanner scanner = new Scanner(System.in);

    public static void exibirTabuleiro(char[][] tabuleiro) {

    System.out.println("    1   2   3");
    System.out.print("  _____________\n");

    for (int i = 0; i < 3; i++) {
        System.out.print((i+1) + " |");
        for (int j = 0; j < 3; j++) {
                System.out.print(" " + tabuleiro[i][j] + " ");
                System.out.print("|");
            }
        System.out.println();
        if (i < 3) System.out.print("  _____________\n");
    }
    }

    public static void limparTabuleiro (char[][] tabuleiro){

    //Reseta o tabuleiro para casas em branco
    
    for (int i=0;i<3;i++){
        for (int j=0;j<3;j++){

            tabuleiro[i][j] = ' ';

            }}}


    public static char resetarPartida(){
    
    //Reseta ou finaliza a partida dependendo do jogador
        char escolha = 'Z';
        while (escolha != 'S' && escolha != 'N'){
                            System.out.println("Deseja ir outra partida? 'S' ou 'N' ");
                            escolha = Character.toUpperCase(scanner.next().charAt(0));
                            
                        }

                        if (escolha != 'S' && escolha != 'N'){
                        System.out.println("Opção inválida, escolha novamente\n");};
                        
        return escolha;
    }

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
