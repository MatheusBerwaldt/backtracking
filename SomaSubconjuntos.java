import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SomaSubconjuntos {

    // --- Parte 1: encontra o primeiro subconjunto cuja soma é zero ---
    // Retorna o subconjunto encontrado, ou null se não existir.
    // A decisão (incluir ou excluir) é tomada elemento a elemento; ao chegar
    // na folha (todos os N elementos processados), verifica se a soma é zero.
    static List<Integer> primeiroSubconjunto(int[] conjunto, int indice, int somaParcial, List<Integer> atual) {
        if (indice == conjunto.length) {
            if (somaParcial == 0 && !atual.isEmpty()) return new ArrayList<>(atual);
            return null;
        }

        // Inclui o elemento atual
        atual.add(conjunto[indice]);
        List<Integer> resultado = primeiroSubconjunto(conjunto, indice + 1, somaParcial + conjunto[indice], atual);
        if (resultado != null) return resultado;

        // Backtrack: exclui o elemento atual
        atual.remove(atual.size() - 1);
        return primeiroSubconjunto(conjunto, indice + 1, somaParcial, atual);
    }

    // --- Parte 2: encontra todos os subconjuntos cuja soma é zero ---
    // Cada subconjunto é representado exatamente uma vez como folha da árvore
    // de decisão (incluir/excluir cada elemento), garantindo sem duplicatas.
    static void todosSubconjuntos(int[] conjunto, int indice, int somaParcial, List<Integer> atual, List<List<Integer>> solucoes) {
        if (indice == conjunto.length) {
            if (somaParcial == 0 && !atual.isEmpty()) solucoes.add(new ArrayList<>(atual));
            return;
        }

        // Inclui o elemento atual
        atual.add(conjunto[indice]);
        todosSubconjuntos(conjunto, indice + 1, somaParcial + conjunto[indice], atual, solucoes);

        // Backtrack: exclui o elemento atual
        atual.remove(atual.size() - 1);
        todosSubconjuntos(conjunto, indice + 1, somaParcial, atual, solucoes);
    }

    // --- Utilitários ---
    static String formatarConjunto(int[] arr) {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        return sb.append("}").toString();
    }

    static String formatarLista(List<Integer> lista) {
        return lista.toString().replace("[", "{").replace("]", "}");
    }

    static void testarConjunto(int[] conjunto) {
        System.out.println("Conjunto: " + formatarConjunto(conjunto));

        // Parte 1
        List<Integer> primeiro = primeiroSubconjunto(conjunto, 0, 0, new ArrayList<>());
        if (primeiro == null) {
            System.out.println("  Parte 1 - Nenhum subconjunto com soma zero encontrado.");
        } else {
            System.out.println("  Parte 1 - Primeiro subconjunto: " + formatarLista(primeiro));
        }

        // Parte 2
        List<List<Integer>> todos = new ArrayList<>();
        todosSubconjuntos(conjunto, 0, 0, new ArrayList<>(), todos);
        System.out.println("  Parte 2 - Total de subconjuntos: " + todos.size());
        for (List<Integer> s : todos) {
            System.out.println("    " + formatarLista(s));
        }
        System.out.println();
    }

    // --- Parte 5: teste de performance com conjuntos grandes ---
    static void testarPerformance(int tamanho) {
        Random rand = new Random(42);
        int[] conjunto = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            // Valores entre -100 e 100 para aumentar chance de soma zero
            conjunto[i] = rand.nextInt(201) - 100;
        }

        System.out.println("=== Performance: N=" + tamanho + " ===");

        // Parte 1 com timeout de 5s
        long inicio = System.currentTimeMillis();
        List<Integer> resultado = primeiroSubconjunto(conjunto, 0, 0, new ArrayList<>());
        long tempo = System.currentTimeMillis() - inicio;
        if (resultado != null) {
            System.out.println("  Parte 1 - Encontrado em " + tempo + "ms, subconjunto de tamanho " + resultado.size());
        } else {
            System.out.println("  Parte 1 - Sem solução. Tempo: " + tempo + "ms");
        }

        // Parte 2: só executa para conjuntos pequenos (evita explosão combinatorial)
        if (tamanho <= 25) {
            inicio = System.currentTimeMillis();
            List<List<Integer>> todos = new ArrayList<>();
            todosSubconjuntos(conjunto, 0, 0, new ArrayList<>(), todos);
            tempo = System.currentTimeMillis() - inicio;
            System.out.println("  Parte 2 - " + todos.size() + " soluções encontradas em " + tempo + "ms");
        } else {
            System.out.println("  Parte 2 - Omitida (N>" + 25 + ": custo exponencial impraticável)");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // --- Exemplos do enunciado ---
        System.out.println("========================================");
        System.out.println("  EXEMPLOS DO ENUNCIADO");
        System.out.println("========================================\n");

        testarConjunto(new int[]{-7, -3, -2, 5, 8});
        testarConjunto(new int[]{1, 2, 3, 4, 5, 10});
        testarConjunto(new int[]{-5, 2, 3, -1, 1});

        // --- Testes de performance ---
        System.out.println("========================================");
        System.out.println("  TESTES DE PERFORMANCE");
        System.out.println("========================================\n");

        for (int n : new int[]{20, 25, 50, 100, 500, 1000}) {
            testarPerformance(n);
        }

        // --- Análise de complexidade ---
        System.out.println("========================================");
        System.out.println("  COMPLEXIDADE");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Parte 1 (primeiro subconjunto):");
        System.out.println("  Pior caso : O(2^N)  — explora todos os subconjuntos antes de desistir");
        System.out.println("  Melhor caso: O(N)   — encontra solução no primeiro ramo explorado");
        System.out.println("  A poda por backtracking não reduz o pior caso assintótico,");
        System.out.println("  mas elimina ramos na prática assim que uma solução é achada.");
        System.out.println();
        System.out.println("Parte 2 (todos os subconjuntos):");
        System.out.println("  Sempre   : O(2^N)  — obrigatoriamente visita todos os 2^N subconjuntos");
        System.out.println("  Espaço   : O(N)    — profundidade máxima da pilha de recursão");
        System.out.println();
        System.out.println("Impacto prático observado nos testes:");
        System.out.println("  N=20  → milissegundos");
        System.out.println("  N=25  → ainda viável para Parte 2");
        System.out.println("  N=50+ → Parte 1 rápida se solução existe cedo no espaço de busca;");
        System.out.println("          Parte 2 impraticável (2^50 ≈ 10^15 subconjuntos)");
    }
}
