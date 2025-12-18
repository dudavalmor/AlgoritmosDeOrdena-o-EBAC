package br.com.edvalmor.algoritmosordenacao;

public class QuickSort {

    public QuickSort(int[] array) {
        quickSort(array, 0, array.length -1);
    }

    private void quickSort(int[] array, int inicio, int fim){

        if (inicio < fim){

            int indicePivot = particionar(array, inicio, fim);

            quickSort(array, inicio, indicePivot - 1);
            quickSort(array, indicePivot + 1, fim);
        }
    }

    private int particionar(int[] array, int inicio, int fim) {

        int pivot = array[fim];
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {
            if(array[j] <= pivot){
                i++;
                int aux = array[i];
                array[i] = array[j];
                array[j] = aux;
            }
        }

        int aux = array[i+1];
        array[i+1] = array[fim];
        array[fim] = aux;

        return i+1;
    }

    public static void imprimirArray(int[] array){
        for (int num : array){
            System.out.println(num + " ");
        }
    }
}
