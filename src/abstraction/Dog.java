package abstraction;

import interfaceConcept.Swimable;

public class Dog extends Animal implements Swimable {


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

    @Override
    public void swim() {
        System.out.println(getName()+ " can swim");
    }
    public void addNum(int... a){
        int sum=0;
        System.out.println();
        for(int num: a){
            sum+=num;
        }
        System.out.println("Sum of numbers are :"+ sum);

//ONE ANOTHER WAY
//        public void addNum(String... a){
//            int sum=0;
//            System.out.println();
//            for(String num: a){
//                sum+=Integer.parseInt(String.valueOf(num));
//            }
//            System.out.println(sum);
    }
}
