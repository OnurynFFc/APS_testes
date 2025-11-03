import java.util.Arrays;
import java.util.Random;

public class InsertionSortTeste {
    // Algoritmo de Insertion Sort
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

    // Gera vetor aleatório
    public static int[] gerarVetor(int tamanho) {
        Random r = new Random();
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = r.nextInt(10000); // números aleatórios até 9999
        }
        return vetor;
    }

    public static void main(String[] args) {
        int[] tamanhos = {1000, 5000, 10000};

        for (int t : tamanhos) {
            int[] vetor1 = gerarVetor(t);
            int[] vetor2 = Arrays.copyOf(vetor1, vetor1.length);

            System.out.println("\n==== Teste com " + t + " elementos ====");

            // Teste Insertion Sort
            long inicio1 = System.currentTimeMillis();
            insertionSort(vetor1);
            long fim1 = System.currentTimeMillis();
            System.out.println("Insertion Sort: " + (fim1 - inicio1) + " ms");

            // Teste Arrays.sort()
            long inicio2 = System.currentTimeMillis();
            Arrays.sort(vetor2);
            long fim2 = System.currentTimeMillis();
            System.out.println("Arrays.sort(): " + (fim2 - inicio2) + " ms");
        }
    }
}
