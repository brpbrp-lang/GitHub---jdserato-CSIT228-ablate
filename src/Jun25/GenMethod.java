package Jun25;

import java.util.Scanner;

public class GenMethod {
    public static void main(String[] args) {
        displayElement(5);
        displayElement(9.25);
        displayElement("Hello");
        displayElement(new Scanner(System.in));
        displayElement(new int[]{9,8,7,6});
        System.out.println(addNumbers(1, 2));
        System.out.println(addNumbers(4.1, 0.3));
        System.out.println(addNumbers(40L, 31L));
//        System.out.println(addNumbers("hello" , "world"));
    }

    public static <T extends Number> double addNumbers(T a, T b) {
        double first = a.doubleValue();
        double second = b.doubleValue();
        return first+second;
    }

    public static <T> void displayElement(T elem) {
        System.out.println(elem.getClass().getName() + " = " + elem);
    }
}
