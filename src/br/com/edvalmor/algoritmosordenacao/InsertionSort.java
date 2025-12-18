package br.com.edvalmor.algoritmosordenacao;

public class InsertionSort {

    public InsertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int elementoASerInserido = array[i];
            int j = i - 1;

            while (i >= 0 && array[j] > elementoASerInserido){
                array[j+1] = array[j];
                j--;
            }

            array[j+1] = elementoASerInserido;
        }

        imprirArray(array);
    }

    private void imprirArray(int[] array) {

        for(int num : array)
            System.out.println(num + " ");

    }
}
