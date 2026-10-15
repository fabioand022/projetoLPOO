import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Definir variaveis
        int n = 0;
        char p1 = ' ', p2 = ' ';
        char jogadorAtual = ' ';
        String nomeP1, nomeP2;

        System.out.print("Nome do Jogador 1: ");
        nomeP1 = scanner.nextLine();
        System.out.print("Nome do jogador 2: ");
        nomeP2 = scanner.nextLine();

        //// Matriz nxn para representar o tabuleiro (vai de 2x2 até 10x10) /////////////////////
        while (n<2 || n > 9){
            System.out.print("Quantas casas n por n terá o seu tabuleiro? Digite o valor de n: ");
            n = scanner.nextInt();

            if (n<2 || n > 9){
                System.out.println("Valor inválido!!!");
            }
        }
    
        Meio.jogar(scanner, n, jogadorAtual, p1, p2, nomeP1, nomeP2);
   
        
        
}}
