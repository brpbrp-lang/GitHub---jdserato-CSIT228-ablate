package Jun25;

public class IllegalAgeException extends Exception {
    public IllegalAgeException(String message) {
        super(message);
    }
    public IllegalAgeException(int age) {
        super("Cannot have negative age: " + age);
    }
}
