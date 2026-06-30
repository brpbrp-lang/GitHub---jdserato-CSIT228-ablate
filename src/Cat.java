public class Cat extends Animal {
    public Cat(String name) throws IllegalAgeException {
        super(name);
    }

    public Cat(String name, int age) throws IllegalAgeException {
        super(name, age);
    }

    public void climbTree() {
        System.out.println(name + " is climbing tree");
    }

    // method overloading
    @Override
    public String makeSound() {
        return name + ": Meow";
    }
}
