package abstraction;

import interfaceConcept.Flyable;

public class Ostrich extends Bird implements Flyable {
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


    @Override
    public void flying(String a) {
        System.out.println(getName()+ " can fly very high");
    }
}
