import java.util.Arrays;
import java.util.Random;

public class MergeSortTeste {
     // ---------- Algoritmo Insertion Sort ----------
    public static void insertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int chave = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > chave) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = chave;
        }
    }

    // ---------- Algoritmo Merge Sort ----------
    public static void mergeSort(int[] array) {
        if (array.length > 1) {
            int meio = array.length / 2;

            int[] esquerda = Arrays.copyOfRange(array, 0, meio);
            int[] direita = Arrays.copyOfRange(array, meio, array.length);

            mergeSort(esquerda);
            mergeSort(direita);

            merge(array, esquerda, direita);
        }
    }

    private static void merge(int[] array, int[] esquerda, int[] direita) {
        int i = 0, j = 0, k = 0;

        while (i < esquerda.length && j < direita.length) {
            if (esquerda[i] <= direita[j]) {
                array[k++] = esquerda[i++];
            } else {
                array[k++] = direita[j++];
            }
        }

        while (i < esquerda.length) {
            array[k++] = esquerda[i++];
        }

        while (j < direita.length) {
            array[k++] = direita[j++];
        }
    }

    // ---------- Geração de vetor aleatório ----------
    public static int[] gerarVetor(int tamanho) {
        Random r = new Random();
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = r.nextInt(10000);
        }
        return vetor;
    }

    // ---------- Testes de desempenho ----------
    public static void main(String[] args) {
        int[] tamanhos = {1000, 5000, 10000, 50000};

        for (int t : tamanhos) {
            int[] vetor1 = gerarVetor(t);
            int[] vetor2 = Arrays.copyOf(vetor1, vetor1.length);
            int[] vetor3 = Arrays.copyOf(vetor1, vetor1.length);

            System.out.println("\n==== Teste com " + t + " elementos ====");

            // Insertion Sort
            long inicio1 = System.currentTimeMillis();
            insertionSort(vetor1);
            long fim1 = System.currentTimeMillis();
            System.out.println("Insertion Sort: " + (fim1 - inicio1) + " ms");

            // Merge Sort
            long inicio2 = System.currentTimeMillis();
            mergeSort(vetor2);
            long fim2 = System.currentTimeMillis();
            System.out.println("Merge Sort: " + (fim2 - inicio2) + " ms");

            // Arrays.sort()
            long inicio3 = System.currentTimeMillis();
            Arrays.sort(vetor3);
            long fim3 = System.currentTimeMillis();
            System.out.println("Arrays.sort(): " + (fim3 - inicio3) + " ms");
        }
    }
}
