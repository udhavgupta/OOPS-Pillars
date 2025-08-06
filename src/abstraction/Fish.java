package abstraction;

public class Fish extends Animal{

    public Fish(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+ " is grunting");
    }

    @Override
    public void roam() {
        System.out.println();

    }

    @Override
    public void eat() {

    }
}
