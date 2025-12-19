package org.example;

public class Busca {
    //busca linear iterativa
    public static int buscaLinearIterativa(int[] arr, int chave) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == chave) {
                return i;
            }
        }
        return -1;
    }

    //busca linear recursiva
    public static int buscaLinearRecursiva(int[] arr, int chave, int indice) {
        if (indice >= arr.length) {
            return -1;
        }
        if (arr[indice] == chave) {
            return indice;
        }
        return buscaLinearRecursiva(arr, chave, indice + 1);
    }

    //busca binária iterativa
    public static int buscaBinariaIterativa(int[] arr, int chave) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == chave) {
                return mid;
            } else if (arr[mid] < chave) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    //busca binária recursiva
    public static int buscaBinariaRecursiva(int[] arr, int chave, int left, int right) {
        if (left > right) {
            return -1;
        }

        int mid = left + (right - left) / 2;

        if (arr[mid] == chave) {
            return mid;
        } else if (arr[mid] < chave) {
            return buscaBinariaRecursiva(arr, chave, mid + 1, right);
        } else {
            return buscaBinariaRecursiva(arr, chave, left, mid - 1);
        }
    }

    //busca linear iterativa duas pontas
    public static int buscaLinearDuasPontas(int[] arr, int chave) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            if (arr[left] == chave) {
                return left;
            }
            if (arr[right] == chave) {
                return right;
            }
            left++;
            right--;
        }

        return -1;
    }
}
