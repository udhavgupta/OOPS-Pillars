package inheritanceConcepts;

public class AnimalUtils {
    public void addAnimal(Animal animal){
        System.out.println("interfaceConcepts.Animal added- " +animal.getName());
        animal.makeNoice();

        if(animal instanceof Cat){
            Cat cat =(Cat) animal;
            cat.jump();
        }
        else if(animal instanceof Dog){
            Dog dog=(Dog) animal;
            dog.play();

        }
    }
}
