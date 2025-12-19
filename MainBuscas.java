package org.example;

import java.util.Arrays;
import java.util.Random;

public class MainBuscas {

    private static final int EXECUCOES = 20;
    private static final int WARMUP = 5;

    public static void main(String[] args) {

        int[] tamanhos = {200, 20_000, 200_000};

        for (int tamanho : tamanhos) {
            System.out.println("\n==============================");
            System.out.println("BENCHMARK DE BUSCAS");
            System.out.println("TAMANHO DO VETOR: " + tamanho);
            System.out.println("==============================");

            // Gera e ordena o vetor (pré-requisito para busca binária)
            Estudante[] vetor = gerarEstudantes(tamanho);
            Arrays.sort(vetor);

            // Chaves
            Estudante existente = vetor[vetor.length / 2];
            Estudante inexistente =
                    new Estudante(99, "Inexistente", -1);

            System.out.println("\n--- Busca de elemento EXISTENTE ---");
            testarBuscas(vetor, existente);

            System.out.println("\n--- Busca de elemento INEXISTENTE ---");
            testarBuscas(vetor, inexistente);
        }
    }

    // ===================== TESTES =====================

    private static void testarBuscas(Estudante[] vetor, Estudante chave) {

        benchmark("Linear Iterativa",
                () -> BuscaEstudante.buscaLinearIterativa(vetor, chave));

        benchmark("Linear Recursiva",
                () -> BuscaEstudante.buscaLinearRecursiva(vetor, chave, 0));

        benchmark("Linear Duas Pontas",
                () -> BuscaEstudante.buscaLinearDuasPontas(vetor, chave));

        benchmark("Binária Iterativa",
                () -> BuscaEstudante.buscaBinariaIterativa(vetor, chave));

        benchmark("Binária Recursiva",
                () -> BuscaEstudante.buscaBinariaRecursiva(
                        vetor, chave, 0, vetor.length - 1));
    }

    // ===================== BENCHMARK =====================

    private static void benchmark(String nome, Runnable busca) {

        long soma = 0;

        for (int i = 0; i < EXECUCOES; i++) {
            long inicio = System.nanoTime();
            busca.run();
            long fim = System.nanoTime();

            if (i >= WARMUP) {
                soma += (fim - inicio);
            }
        }

        long media = soma / (EXECUCOES - WARMUP);
        System.out.printf("%-25s -> %8.3f µs%n",
                nome, media / 1_000.0);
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
}
