package Jun25;

public class IntegerList {
    int[] array = new int[10];
    int size = 0;

    void add(int n) {
        array[size++] = n;
    }

    int remove(int index) {
        int n = array[index];
        for (int i = index; i < size; i++) {
            array[i] = array[i+1];
        }
        size--;
        return n;
    }

    int get(int index) {
        return array[index];
    }

    void print() {
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}
