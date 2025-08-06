package inheritanceConcepts;

public class Main {
    public static void main(String[] args) {
//        interfaceConcepts.Animal a1=new interfaceConcepts.Animal("nikku");
//        a1.makeNoice();
//        interfaceConcepts.Cat c=new interfaceConcepts.Cat(a1.getName());
//        c.makeNoice();
//
//        interfaceConcepts.Animal a2=new interfaceConcepts.Cat("billi"); //upcasting
//        interfaceConcepts.Cat c2=(interfaceConcepts.Cat)a2;//downcasting
//        c2.jump();
//        c2.sleeps();
//        System.out.println("My cat name is : "+a1.getName()+"❤️");
//        c.jump();
//        a1.display();
        Dog d=new Dog("tisson");
        Cat c=new Cat("bilu");

        AnimalUtils util=new AnimalUtils();
        util.addAnimal(d);
        util.addAnimal(c);



    }
}
