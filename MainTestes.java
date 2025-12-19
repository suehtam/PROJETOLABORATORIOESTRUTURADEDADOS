package org.example;

public class MainTestes {
    public static void main(String[] args) {

        Estudante[] alunos = {
                new Estudante(10, "Arthur", 1),
                new Estudante(7, "Matheus", 2),
                new Estudante(8, "Carlos", 3),
                new Estudante(5, "Bruno", 4),
                new Estudante(10, "Daniel", 5),
                new Estudante(7, "Marcela", 6)
        };

//        int [] ordenado = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};
        int [] aleatorio = {3, 1, 4, 8, 2, 7, 13, 9, 15, 20, 12, 6, 14, 5, 16, 17, 10, 19, 18, 11};
//        int [] inverso = {20, 19, 18, 17, 16, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1};

        OrdenacaoEstudante.bubbleSort(alunos);
//        OrdenacaoEstudante.bubbleSortOptimized(alunos.clone());
//        OrdenacaoEstudante.selectionSort(alunos.clone());
//        OrdenacaoEstudante.stableSelectionSort(alunos.clone());
//        OrdenacaoEstudante.insertionSort(alunos.clone());
//        OrdenacaoEstudante.mergeSort(alunos.clone(), 0, alunos.length - 1);
//        OrdenacaoEstudante.timSort(alunos.clone());
//        OrdenacaoEstudante.quickSort(alunos.clone(), 0, alunos.length - 1);
//        OrdenacaoEstudante.quickSortSS(alunos.clone(), 0, alunos.length - 1);
//        Arrays.sort(alunos.clone());
//        OrdenacaoEstudante.countingSort(alunos.clone());

        for (Estudante a : alunos) {
            System.out.println(a);
        }

        //teste de busca
        Estudante chave = new Estudante(5, "Bruno", 4);
        int posicao = BuscaEstudante.buscaLinearIterativa(alunos, chave);
//        int posicao = BuscaEstudante.buscaLinearRecursiva(alunos, chave, 0);
//        int posicao = BuscaEstudante.buscaBinariaIterativa(alunos, chave);
//        int posicao = BuscaEstudante.buscaBinariaRecursiva(alunos, chave,0, alunos.length - 1);

        System.out.println("Encontrado na posição: " + (posicao - 1));

//       Ordenacao.bubbleSort(ordenado);
//       for (int i : ordenado) {
//           System.out.println(i);
//        }
        Ordenacao.bubbleSort(aleatorio);
        for (int i : aleatorio) {
            System.out.println(i);
        }
//        Ordenacao.bubbleSort(inverso);
//        for (int i : inverso) {
//            System.out.println(i);
//        }

    }
}
