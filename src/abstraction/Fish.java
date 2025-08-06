package abstraction;

import interfaceConcept.Swimable;

public class Fish extends Animal implements Swimable {

    public Fish(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+ " is grunting");
    }

    @Override
    public void roam() {
        System.out.println(getName()+ " roams in water");

    }

    @Override
    public void eat() {
        System.out.println(getName()+" eats fishiee food");
    }

    @Override
    public void swim() {
        System.out.println(getName()+" can swim");
    }
}
