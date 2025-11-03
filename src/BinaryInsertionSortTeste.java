import java.util.Arrays;
import java.util.Random;

public class BinaryInsertionSortTeste {

    // ---------- Algoritmo Insertion Sort tradicional ----------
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

    // ---------- Algoritmo Binary Insertion Sort ----------
    public static void binaryInsertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int chave = array[i];
            int posicao = buscaBinaria(array, chave, 0, i - 1);

            // Move os elementos para abrir espaço
            for (int j = i - 1; j >= posicao; j--) {
                array[j + 1] = array[j];
            }
            array[posicao] = chave;
        }
    }

    // Busca binária para encontrar posição correta de inserção
    private static int buscaBinaria(int[] array, int chave, int inicio, int fim) {
        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            if (chave == array[meio])
                return meio + 1;
            else if (chave > array[meio])
                inicio = meio + 1;
            else
                fim = meio - 1;
        }
        return inicio;
    }

    // ---------- Função para gerar vetor aleatório ----------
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
        int[] tamanhos = {1000, 5000, 10000};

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
            

            // Binary Insertion Sort
            long inicio2 = System.currentTimeMillis();
            binaryInsertionSort(vetor2);
            long fim2 = System.currentTimeMillis();
            System.out.println("Binary Insertion Sort: " + (fim2 - inicio2) + " ms");
            


            // Arrays.sort()
            long inicio3 = System.currentTimeMillis();
            Arrays.sort(vetor3);
            long fim3 = System.currentTimeMillis();
            System.out.println("Arrays.sort(): " + (fim3 - inicio3) + " ms");
            

        }
    }
}

