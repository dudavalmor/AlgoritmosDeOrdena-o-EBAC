import br.com.edvalmor.algoritmosordenacao.InsertionSort;
import br.com.edvalmor.algoritmosordenacao.QuickSort;
import br.com.edvalmor.algoritmosordenacao.SelectionSort;

public class AlgoritmosOrdenacao {
    public static void main(String[] args) {

        int[] arrayTeste = {3, 6, 1, 9, 10, 13, 11, 89, 99, 93, 81};

        new SelectionSort(arrayTeste);

        new InsertionSort(arrayTeste);

        new QuickSort(arrayTeste);
        QuickSort.imprimirArray(arrayTeste);

    }

}
