package Jun25;

public class ObjectList {
    Object[] array = new Object[10];
    int size = 0;

    void add(Object n) {
        array[size++] = n;
    }

    Object remove(int index) {
        Object n = array[index];
        for (int i = index; i < size; i++) {
            array[i] = array[i+1];
        }
        size--;
        return n;
    }

    Object get(int index) {
        return array[index];
    }

    void print() {
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}
