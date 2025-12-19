package org.example;

import java.util.ArrayList;
import java.util.List;

public class OrdenacaoEstudante {
    //bubbleSort
    public static void bubbleSort(Estudante[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    Estudante temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }


    //bubbleSortOtimizado
    public static void bubbleSortOptimized(Estudante[] arr) {
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    Estudante temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }


    //selectionSort
    public static void selectionSort(Estudante[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].compareTo(arr[minIdx]) < 0) {
                    minIdx = j;
                }
            }
            Estudante temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    //selectionSortEstável
    public static void stableSelectionSort(Estudante[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j].compareTo(arr[minIdx]) < 0) {
                    minIdx = j;
                }
            }
            Estudante minValue = arr[minIdx];
            while (minIdx > i) {
                arr[minIdx] = arr[minIdx - 1];
                minIdx--;
            }
            arr[i] = minValue;
        }
    }


    //insertionSort
    public static void insertionSort(Estudante[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            Estudante key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].compareTo(key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }


    //mergeSort
    public static void mergeSort(Estudante[] array, int left, int right) {
        if (left < right) {
            int middle = (left + right) / 2;
            //Ordena a primeira metade
            mergeSort(array, left, middle);
            //Ordena a segunda metade
            mergeSort(array, middle + 1, right);
            //Mescla as duas metades ordenadas
            merge(array, left, middle, right);
        }
    }
    //Método para mesclar dois subarrays ordenados
    private static void merge(Estudante[] array, int left, int middle, int right) {
        int n1 = middle - left + 1;
        int n2 = right - middle;

        Estudante[] L = new Estudante[n1];
        Estudante[] R = new Estudante[n2];

        for (int i = 0; i < n1; i++)
            L[i] = array[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = array[middle + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i].compareTo(R[j]) <= 0) {
                array[k++] = L[i++];
            } else {
                array[k++] = R[j++];
            }
        }

        while (i < n1) array[k++] = L[i++];
        while (j < n2) array[k++] = R[j++];
    }


    //insertionSort Adaptado
    public static void insertionSortAdapted(Estudante[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            Estudante key = arr[i];
            int j = i - 1;

            while (j >= left && arr[j].compareTo(key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    //timSort
    private static final int RUN = 32;

    public static void timSort(Estudante[] arr) {
        int n = arr.length;

        //Ordena pequenos blocos com insertionSort
        for (int i = 0; i < n; i += RUN) {
            insertionSortAdapted(arr, i, Math.min(i + RUN - 1, n - 1));
        }
        //Faz os merges (igual ao MergeSort)
        for (int size = RUN; size < n; size *= 2) {
            for (int left = 0; left < n; left += 2 * size) {
                int mid = left + size - 1;
                int right = Math.min(left + 2 * size - 1, n - 1);

                if (mid < right) {
                    merge(arr, left, mid, right);
                }
            }
        }
    }


    //quicksSort
    public static void quickSort(Estudante[] arr, int left, int right) {
        if (left < right) {
            int pivotIndex = partition(arr, left, right);
            quickSort(arr, left, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, right);
        }
    }

    private static int partition(Estudante[] arr, int left, int right) {
        Estudante pivot = arr[left];
        int i = left + 1;
        int j = right;

        while (true) {
            while (i <= j && arr[i].compareTo(pivot) <= 0) i++;
            while (i <= j && arr[j].compareTo(pivot) > 0) j--;
            if (i > j) break;

            swap(arr, i, j);
        }
        swap(arr, left, j);
        return j;
    }

    private static void swap(Estudante[] arr, int i, int j) {
        Estudante temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


    //quickSortSS
    public static void quickSortSS(Estudante[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partitionSS(arr, low, high);
            quickSortSS(arr, low, pivotIndex - 1);
            quickSortSS(arr, pivotIndex + 1, high);
        }
    }

    private static int partitionSS(Estudante[] arr, int low, int high) {
        Estudante pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j].compareTo(pivot) <= 0) {
                i++;
                swapSS(arr, i, j);
            }
        }
        swapSS(arr, i + 1, high);
        return i + 1;
    }

    private static void swapSS(Estudante[] arr, int i, int j) {
        Estudante temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    //quickSort do java = dual-pivot quicksort (Arrays.sort)

    //countingSort
    public static void countingSort(Estudante[] arr) {
        if (arr.length == 0) return;

        int max = arr[0].getNota();
        for (Estudante e : arr) {
            if (e.getNota() > max) max = e.getNota();
        }

        List<Estudante>[] count = new ArrayList[max + 1];
        for (int i = 0; i <= max; i++) {
            count[i] = new ArrayList<>();
        }

        for (Estudante e : arr) {
            count[e.getNota()].add(e);
        }

        int index = 0;
        for (int i = max; i >= 0; i--) { // nota decrescente
            for (Estudante e : count[i]) {
                arr[index++] = e;
            }
        }
    }

}
