import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class NRainhas {

    static int n;

    // Verifica se é seguro colocar uma rainha na posição (linha, col)
    static boolean seguro(int[] tabuleiro, int linha, int col) {
        for (int i = 0; i < linha; i++) {
            int outraCol = tabuleiro[i];
            if (outraCol == col) return false;                        // mesma coluna
            if (Math.abs(outraCol - col) == Math.abs(i - linha)) return false; // mesma diagonal
        }
        return true;
    }

    // --- Parte 1: encontra a primeira solução ---
    static int[] primeiraSolucao(int[] tabuleiro, int linha) {
        if (linha == n) return Arrays.copyOf(tabuleiro, n);
        for (int col = 0; col < n; col++) {
            if (seguro(tabuleiro, linha, col)) {
                tabuleiro[linha] = col;
                int[] resultado = primeiraSolucao(tabuleiro, linha + 1);
                if (resultado != null) return resultado;
            }
        }
        return null;
    }

    // --- Parte 3: encontra todas as soluções com backtracking ---
    static void todasSolucoes(int[] tabuleiro, int linha, List<int[]> solucoes) {
        if (linha == n) {
            solucoes.add(Arrays.copyOf(tabuleiro, n));
            return;
        }
        for (int col = 0; col < n; col++) {
            if (seguro(tabuleiro, linha, col)) {
                tabuleiro[linha] = col;
                todasSolucoes(tabuleiro, linha + 1, solucoes);
                // backtrack: não é necessário resetar tabuleiro[linha]
                // porque ele é sobrescrito na próxima iteração
            }
        }
    }

    static void imprimirTabuleiro(int[] solucao) {
        for (int linha = 0; linha < n; linha++) {
            for (int col = 0; col < n; col++) {
                System.out.print(solucao[linha] == col ? "Q " : ". ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor de N (>= 2): ");
        n = sc.nextInt();
        sc.close();

        if (n < 2) {
            System.out.println("N deve ser >= 2.");
            return;
        }

        int[] tabuleiro = new int[n];

        // Parte 1: primeira solução
        System.out.println("\n=== Parte 1: Primeira solução ===");
        int[] primeira = primeiraSolucao(tabuleiro, 0);
        if (primeira == null) {
            System.out.println("Nenhuma solução encontrada.");
        } else {
            imprimirTabuleiro(primeira);
        }

        // Parte 3: todas as soluções
        System.out.println("\n=== Parte 3: Todas as soluções (backtracking) ===");
        List<int[]> solucoes = new ArrayList<>();
        todasSolucoes(new int[n], 0, solucoes);
        System.out.println("Total de soluções: " + solucoes.size());
        for (int i = 0; i < solucoes.size(); i++) {
            System.out.println("\nSolução " + (i + 1) + ":");
            imprimirTabuleiro(solucoes.get(i));
        }
    }
}
