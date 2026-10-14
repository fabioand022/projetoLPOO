import java.util.Scanner;


public class JogoDaVelha {
    static Scanner scanner = new Scanner(System.in);

     
    // Método pra exibir o tabuleiro
    public static void exibirTabuleiro(char[][] tabuleiro,int n) {
    
    //Diz qunatos "_" vai ter pra delimitar vizualmente cada linha do tabuleiro
    int numFatorLinha = (5+4*(n-1)); 
    String stringFatorLinha = "_".repeat(numFatorLinha); 


    //Cria a numeracao de linhas e colunas e todo o visual do tabuleiro no terminal ^-^ ~-~ {`_´}
    System.out.print("    ");
    
    for (int i=0;i<n;i++){
        System.out.print((i+1)+"   ");
    }
    
    System.out.println("\n  "+stringFatorLinha);

    for (int i = 0; i < n; i++) {
        System.out.print((i+1) + " |");
        
        for (int j = 0; j < n; j++) {
                System.out.print(" " + tabuleiro[i][j] + " ");
                System.out.print("|");
            }
        System.out.println();
        if (i < n){
             System.out.println("  "+stringFatorLinha);}
    }
    }

    //Método pra limpar o tabuleiro
    public static void limparTabuleiro (char[][] tabuleiro,int n){
    
    for (int i=0;i<n;i++){
        for (int j=0;j<n;j++){

            tabuleiro[i][j] = ' ';

            }}}


    //Reseta ou finaliza a partida dependendo do jogador
    public static char resetarPartida(){
    
        char escolha = 'Z';
        while (escolha != 'S' && escolha != 'N'){
                            System.out.println("Deseja ir outra partida? 'S' ou 'N' ");
                            escolha = Character.toUpperCase(scanner.next().charAt(0));
                            
                        }

                        if (escolha != 'S' && escolha != 'N'){
                        System.out.println("Opção inválida, escolha novamente\n");};
                        
        return escolha;
    }

    //Verifica a vitória a cada jogada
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
