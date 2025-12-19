package org.example;
import java.util.Arrays;
import java.util.Random;

public class MainPerformance {

    private static final int EXECUCOES = 20;
    private static final int WARMUP = 5;

    public static void main(String[] args) {

        int[] tamanhos = {200, 20_000, 200_000};

        for (int tamanho : tamanhos) {
            System.out.println("\n==============================");
            System.out.println("TAMANHO DO VETOR: " + tamanho);
            System.out.println("==============================");

            Estudante[] baseAleatoria = gerarEstudantes(tamanho);
            Estudante[] baseOrdenada = baseAleatoria.clone();
            Arrays.sort(baseOrdenada);

            Estudante[] baseInversa = baseOrdenada.clone();
            inverter(baseInversa);

            testarCenario("Aleatório", baseAleatoria);
            testarCenario("Ordenado", baseOrdenada);
            testarCenario("Inverso", baseInversa);
        }
    }

    // ===================== CENÁRIOS =====================

    private static void testarCenario(String nome, Estudante[] base) {
        System.out.println("\nCenário: " + nome);

        benchmark("BubbleSort", base, OrdenacaoEstudante::bubbleSort);
        benchmark("BubbleSort Optimized", base, OrdenacaoEstudante::bubbleSortOptimized);
        benchmark("SelectionSort", base, OrdenacaoEstudante::selectionSort);
        benchmark("Stable SelectionSort", base, OrdenacaoEstudante::stableSelectionSort);
        benchmark("InsertionSort", base, OrdenacaoEstudante::insertionSort);
        benchmark("MergeSort", base,
                v -> OrdenacaoEstudante.mergeSort(v, 0, v.length - 1));
        benchmark("TimSort (Java)", base, Arrays::sort);
        benchmark("QuickSort", base,
                v -> OrdenacaoEstudante.quickSort(v, 0, v.length - 1));
        benchmark("QuickSort + Shuffle", base,
                v -> OrdenacaoEstudante.quickSortSS(v, 0, v.length - 1));
        benchmark("Java Arrays.sort (Dual-Pivot)", base, Arrays::sort);
        benchmark("CountingSort", base, OrdenacaoEstudante::countingSort);
    }

    // ===================== BENCHMARK =====================

    private static void benchmark(String nome, Estudante[] base, SortFunction algoritmo) {

        long soma = 0;

        for (int i = 0; i < EXECUCOES; i++) {
            Estudante[] copia = base.clone();

            long inicio = System.nanoTime();
            algoritmo.sort(copia);
            long fim = System.nanoTime();

            if (i >= WARMUP) {
                soma += (fim - inicio);
            }
        }

        long media = soma / (EXECUCOES - WARMUP);
        System.out.printf("%-25s -> %8.3f ms%n", nome, media / 1_000_000.0);
    }

    // ===================== SUPORTE =====================

    private static Estudante[] gerarEstudantes(int n) {
        Random rand = new Random();
        Estudante[] v = new Estudante[n];

        for (int i = 0; i < n; i++) {
            int nota = rand.nextInt(11); // 0 a 10
            String nome = "Aluno" + rand.nextInt(n);
            int matricula = i + 1;

            v[i] = new Estudante(nota, nome, matricula);
        }
        return v;
    }

    private static void inverter(Estudante[] v) {
        int i = 0, j = v.length - 1;
        while (i < j) {
            Estudante tmp = v[i];
            v[i] = v[j];
            v[j] = tmp;
            i++;
            j--;
        }
    }

    // Interface funcional para usar lambda
    @FunctionalInterface
    interface SortFunction {
        void sort(Estudante[] v);
    }
}
