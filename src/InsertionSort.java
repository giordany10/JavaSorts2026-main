import java.util.Comparator;

public class InsertionSort<T extends Comparable<T>> {
    private long contaComparacoes;
    private long contaTrocas;

    public long getContaComparacoes() {
        return contaComparacoes;
    }

    public long getContaTrocas() {
        return contaTrocas;
    }

    private void troca(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
        this.contaTrocas++;
    }

    public T[] sort(T[] array, Comparator<T> comparator) {

        for (int i = 1; i < array.length; i++) {
            int j = i;
            while (j > 0) {
                this.contaComparacoes++;
                if (comparator.compare(array[j - 1], array[j]) <= 0) {
                    break;
                }
                troca(array, j - 1, j);
                j--;
            }
        }
        return array;
    }

    public T[] sort(T[] array) {
        return sort(array, (a, b) -> ((Comparable<T>) a).compareTo(b));
    }
}
