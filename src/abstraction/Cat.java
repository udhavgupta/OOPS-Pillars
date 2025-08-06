package abstraction;

public class Cat extends Animal{

    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+ " is chirping");
    }

    @Override
    public void roam() {
        System.out.println(getName() + " is lazy");
    }

    @Override
    public void eat() {

        System.out.println(getName()+ " eats rats");

    }
}
