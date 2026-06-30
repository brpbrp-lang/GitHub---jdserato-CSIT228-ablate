import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) { // catcher
        ArrayList<String> strings = new ArrayList<>();
        strings.add("Jay");
        strings.add("Vince");
        strings.add("Serato");
        Collections.sort(strings);
        for (String s : strings) {
            System.out.println(s);
        }
        ArrayList<Integer> integers = new ArrayList<>();
        integers.add(9);
        integers.add(7);
        integers.add(5);
        Collections.sort(integers);
        for (int i : integers) {
            System.out.println(i);
        }
//        String name = null;
//        System.out.println(name.charAt(1));

        List<Animal> animals = new ArrayList<>();
//        try {
//            int n = 3/0;
//        } catch (Exception e) {
//            System.out.println("Hello");
//        } catch (Throwable e) {
//            System.out.println(e.getMessage());
//        }
        try {

        Animal a = new Cat("A", 5);
//        Dog dog = (Dog) a;
        Animal b = new Bird("B", 2);
        System.out.println(a.name);
        System.out.println(b.name);
        Dog c = new Dog("C", -6);
        Animal d = new Dog("D", 1);
        Cat e = new Cat("Cathy", 3);
        animals.add(a);
        animals.add(b);

//        Animal[] animals = {a, b, c, e, d};
        for (Animal animal : animals) {
            if (animal instanceof Cat cat) {
                cat.climbTree();
            }
            System.out.println(animal);
        }
        System.out.println(Animal.count);

        } catch (IllegalAgeException e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
    }
}
