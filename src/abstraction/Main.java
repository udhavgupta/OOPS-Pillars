package abstraction;

public class Main {
    public static void main(String[] args) {
        Dog d1=new Dog("dogesh");
        Cat c1=new Cat("billiMassi");
        Bat b1=new Bat("kallu");
        Parrot p1=new Parrot("parrot");
        Ostrich o1=new Ostrich("Ostrich");
        Fish f1=new Fish("Fish");
        o1.fly();o1.makeNoise();o1.eat();o1.roam();
        System.out.println();
        p1.fly();p1.makeNoise();p1.eat();p1.roam();p1.flying("");
        System.out.println();
        b1.makeNoise();b1.eat();b1.roam();
        System.out.println();
        c1.makeNoise();c1.eat();c1.roam();
        System.out.println();
        d1.makeNoise();d1.eat();d1.roam();d1.swim();

        d1.addNum(10,20,20);
        //Add arguments More Run/Debug -> Modify Run Configuration -> Program, Arguments
        //d1.addNum(args)

    }
}
