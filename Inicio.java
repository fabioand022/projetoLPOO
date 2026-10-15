public class Inicio {

    ///////// MÉTODO pra exibir o tabuleiro \\\\\\\\\\\\\\\\\\
    public static void exibirTabuleiro(char[][] tabuleiro,int n) {
    
    //Diz qunatos "_" vai ter pra delimitar vizualmente cada linha do tabuleiro
    int numFatorLinha = (5+4*(n-1)); 
    String stringFatorLinha = "_".repeat(numFatorLinha); 


    //Cria a numeracao de linhas e colunas e todo o visual do tabuleiro no terminal 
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

    
}