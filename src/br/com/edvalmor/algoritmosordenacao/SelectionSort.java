package br.com.edvalmor.algoritmosordenacao;

public class SelectionSort {

    public SelectionSort(int[] array){

        for (int i = 0; i < array.length; i++) {
            int minIndice = i;

            for(int j = i+1; j < array.length; j++){
                if (array[j] < array[minIndice]){
                    minIndice = j;
                }
            }

            int aux = array[minIndice];
            array[minIndice] = array[i];
            array[i] = aux;
        }

        imprimirArray(array);
    }

    private void imprimirArray(int[] array) {
        for (int num : array) {
            System.out.println(num + " ");
        }

        System.out.println();
    }
}
