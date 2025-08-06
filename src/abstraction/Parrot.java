package abstraction;

import interfaceConcept.Flyable;

public class Parrot extends Bird implements Flyable {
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


    @Override
    public void flying(String a) {
        System.out.println(getName()+ " cant fly high");
    }
}
