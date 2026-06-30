package Jun25;

public class AnimalList {
    Animal[] array = new Animal[10];
    int size = 0;

    void add(Animal n) {
        array[size++] = n;
    }

    Animal remove(int index) {
        Animal n = array[index];
        for (int i = index; i < size; i++) {
            array[i] = array[i+1];
        }
        size--;
        return n;
    }

    Animal get(int index) {
        return array[index];
    }

    void print() {
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}
