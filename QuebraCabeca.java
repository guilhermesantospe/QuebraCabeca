import java.util.Random;
import java.util.Scanner;

public class QuebraCabeca {
    public int[][] tabuleiro;
    public int movimentos;

    public QuebraCabeca() {
        tabuleiro = new int[3][3];
        movimentos = 0;
        inicializarTabuleiro();
    }

    public void inicializarTabuleiro() {
        int[] valores = {1, 2, 3, 4, 5, 6, 7, 8, 0};
        Random rand = new Random();
        for (int i = 0; i < valores.length; i++) {
            int j = rand.nextInt(valores.length);
            int temp = valores[i];
            valores[i] = valores[j];
            valores[j] = temp;
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tabuleiro[i][j] = valores[i * 3 + j];
            }
        }
    }

    public void imprimirTabuleiro() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tabuleiro[i][j] == 0) {
                    System.out.print("   ");
                } else {
                    System.out.printf("%2d ", tabuleiro[i][j]);
                }
            }
            System.out.println();
        }
    }

    public boolean moverPeca(int valor) {
        int linha = -1, coluna = -1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tabuleiro[i][j] == valor) {
                    linha = i;
                    coluna = j;
                }
            }
        }

        if (linha != -1 && coluna != -1) {
            int temp = tabuleiro[linha][coluna];
            if (linha > 0 && tabuleiro[linha - 1][coluna] == 0) {
                tabuleiro[linha][coluna] = 0;
                tabuleiro[linha - 1][coluna] = temp;
            } else if (linha < 2 && tabuleiro[linha + 1][coluna] == 0) {
                tabuleiro[linha][coluna] = 0;
                tabuleiro[linha + 1][coluna] = temp;
            } else if (coluna > 0 && tabuleiro[linha][coluna - 1] == 0) {
                tabuleiro[linha][coluna] = 0;
                tabuleiro[linha][coluna - 1] = temp;
            } else if (coluna < 2 && tabuleiro[linha][coluna + 1] == 0) {
                tabuleiro[linha][coluna] = 0;
                tabuleiro[linha][coluna + 1] = temp;
            } else {
                return false;
            }
            movimentos++;
            return true;
        }
        return false;
    }

    public boolean verificarResolvido() {
        int contador = 1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == 2 && j == 2) {
                    return tabuleiro[i][j] == 0;
                }
                if (tabuleiro[i][j] != contador) {
                    return false;
                }
                contador++;
            }
        }
        return true;
    }

    public void jogar() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            imprimirTabuleiro();
            System.out.print("Escolha uma peça para mover (1-8) ou 0 para sair: ");
            int escolha = scanner.nextInt();

            if (escolha == 0) {
                System.out.println("Saindo do jogo.");
                break;
            }
            if (moverPeca(escolha)) {
                if (verificarResolvido()) {
                    imprimirTabuleiro();
                    System.out.println("Parabéns, você resolveu o quebra-cabeça!");
                    System.out.println("Movimentos realizados: " + movimentos);
                    break;
                }
            } else {
                System.out.println("Movimento inválido! Tente novamente.");
            }
        }
    }

    public static void main(String[] args) {
        QuebraCabeca jogo = new QuebraCabeca();
        jogo.jogar();
    }
}
