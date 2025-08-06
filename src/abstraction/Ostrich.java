package abstraction;

public class Ostrich extends Bird{
    public Ostrich(String name) {
        super(name);
    }

    @Override
    void fly() {
        System.out.println(getName()+ " cant fly");

    }

    @Override
    public void eat() {
        System.out.println(getName()+ " is omnivorous");

    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+ " makes sharp Sound");

    }

    @Override
    public void roam() {
        System.out.println(getName()+" roams the whole sky");

    }
}
