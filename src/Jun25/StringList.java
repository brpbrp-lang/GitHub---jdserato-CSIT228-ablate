package Jun25;

public class StringList {
    String[] array = new String[10];
    int size = 0;

    void add(String n) {
        array[size++] = n;
    }

    String remove(int index) {
        String n = array[index];
        for (int i = index; i < size; i++) {
            array[i] = array[i+1];
        }
        size--;
        return n;
    }

    String get(int index) {
        return array[index];
    }

    void print() {
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}
