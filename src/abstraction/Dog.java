package abstraction;

public class Dog extends Animal{


    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+ " is barking");
    }

    @Override
    public void roam() {
        System.out.println(getName()+" is running");
    }

    @Override
    public void eat() {
        System.out.println(getName()+ " eats pedigree");

    }
}
