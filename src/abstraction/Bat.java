package abstraction;

public class Bat extends Animal{

    public Bat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+ " is chirping");
    }

    @Override
    public void roam() {
        System.out.println(getName()+ " is fliying");
    }

    @Override
    public void eat() {
        System.out.println(getName()+ " eats wood");

    }
}
