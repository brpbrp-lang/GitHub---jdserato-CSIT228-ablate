package Jun25;

public class GenericList<T> {
    T[] array = (T[]) new Object[10];
    int size = 0;

    public int getSize() {
        return size;
    }

    void add(T n) {
        array[size++] = n;
    }

    T remove(int index) {
        T n = array[index];
        for (int i = index; i < size; i++) {
            array[i] = array[i+1];
        }
        size--;
        return n;
    }

    T get(int index) {
        return array[index];
    }

    void print() {
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}
