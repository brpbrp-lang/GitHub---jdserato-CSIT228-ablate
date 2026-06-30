package Jun25;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GenericList<String> list = new GenericList<>();
        list.add("jay");
        list.add("vince");
        list.add("serato");
        list.print();
        System.out.println("Remove index 0: " + list.remove(0));
        list.print();
        System.out.println("Get index 0: " + list.get(0));
        for (int i = 0; i < list.getSize(); i++) {
            System.out.println(list.get(i).charAt(0));
        }

        GenericList<Integer> intlist = new GenericList<>();
        intlist.add(5);
        intlist.add(7);
        intlist.add(12);
        int sum = 0;
        for (int i = 0; i < intlist.getSize(); i++) {
            sum += intlist.get(i);
        }
        System.out.println("Sum = " + sum);

        GenericList<Character> charList = new GenericList<>();
        charList.add('j');
        charList.add('a');
        charList.add('y');
        charList.add('v');
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < charList.getSize(); i++) {
            str.append(charList.get(i));
        }
        System.out.println(str.toString());
    }
}
