public class Bird extends Animal{
    public Bird(String name) throws IllegalAgeException {
        super(name);
    }

    public Bird(String name, int age) throws IllegalAgeException { // propagator
        super(name, age);
    }

    @Override
    public String makeSound() {
        return name + ": tweet tweet";
    }
}
