public class Dog extends Animal{
    public Dog(String name) throws IllegalAgeException {
        super(name);
    }

    public Dog(String name, int age) throws IllegalAgeException {
        super(name, age);
    }

    @Override
    public String makeSound() {
        return name + ": Arf";
    }
}
