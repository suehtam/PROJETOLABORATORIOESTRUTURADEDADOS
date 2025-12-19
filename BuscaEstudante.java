package org.example;

public class BuscaEstudante {

    //busca linear iterativa
    public static int buscaLinearIterativa(Estudante[] arr, Estudante chave) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].compareTo(chave) == 0) {
                return i;
            }
        }
        return -1;
    }

    //busca linear recursiva
    public static int buscaLinearRecursiva(Estudante[] arr, Estudante chave, int indice) {
        if (indice >= arr.length) {
            return -1;
        }
        if (arr[indice].compareTo(chave) == 0) {
            return indice;
        }
        return buscaLinearRecursiva(arr, chave, indice + 1);
    }


    //busca binária iterativa
    public static int buscaBinariaIterativa(Estudante[] arr, Estudante chave) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            int cmp = arr[mid].compareTo(chave);

            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }


    //busca binária recursiva
    public static int buscaBinariaRecursiva(Estudante[] arr, Estudante chave, int left, int right) {
        if (left > right) {
            return -1;
        }

        int mid = left + (right - left) / 2;
        int cmp = arr[mid].compareTo(chave);

        if (cmp == 0) {
            return mid;
        } else if (cmp < 0) {
            return buscaBinariaRecursiva(arr, chave, mid + 1, right);
        } else {
            return buscaBinariaRecursiva(arr, chave, left, mid - 1);
        }
    }


    //busca linear duas pontas
    public static int buscaLinearDuasPontas(Estudante[] arr, Estudante chave) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            if (arr[left].compareTo(chave) == 0) {
                return left;
            }
            if (arr[right].compareTo(chave) == 0) {
                return right;
            }
            left++;
            right--;
        }
        return -1;
    }

}
