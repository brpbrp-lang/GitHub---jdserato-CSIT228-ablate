package Jun23;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        while (true) {
            System.out.print("Enter age: ");
            try {
                int age = sc.nextInt();
                if (age < 0) {
                    throw new IllegalArgumentException("Input cannot be negative");
                }
                System.out.println("Your age is " + age);
                return;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer");
                sc.nextLine();
            } finally {
                System.out.println("PROGRAM DONE");
            }
        }
    }

    public static void foo() {

    }
}
