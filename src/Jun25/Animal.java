package Jun25;

public abstract class Animal {
    // instance variable
    public String name;
    public int age;

    // class variable?
    public static int count;
    // 2
    public Animal(String name) throws IllegalAgeException {
        // constructor chaining
            this(name, 0); // calls constructor 3
    }
    // 3
    // full parameterized constructor
    public Animal(String name, int age) throws IllegalAgeException {
        this.name = name;
        setAge(age);
        count++;
    }

    public void setAge(int age) throws IllegalAgeException {
        if (age < 0) {
            throw new IllegalAgeException(age); //2
        }
        this.age = age;
    }

    // instance method
    public abstract String makeSound();
    public String makeSound(int n) { // method overloading
        String sound = name + " is making animal noises\n";
        String ret = "";
        for (int i = 0; i < n; i++) {
            ret += sound;
        }
        return ret;
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}
