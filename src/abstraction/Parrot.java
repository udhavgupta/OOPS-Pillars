package abstraction;

public class Parrot extends Bird{
    public Parrot(String name) {
        super(name);
    }

    @Override
    void fly() {
        System.out.println(getName()+ " can fly");
    }

    @Override
    public void eat() {
        System.out.println(getName()+ " eats chilles");

    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+ " makes copy Sound");

    }

    @Override
    public void roam() {
        System.out.println(getName()+" stucked in sky");

    }
}
