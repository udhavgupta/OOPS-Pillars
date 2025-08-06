package inheritanceConcepts;

public class Animal {

    private String name;
    public Animal(){

    }

    public Animal(String name) {
        this.name = name;
    }
    void eat(){
        System.out.println(name+ " eats brain 🧠");
    }

    void makeNoice(){
        System.out.println(getName()+" produce Meow sound  😸");
    }

    void rome(){
        System.out.println(getName()+" rome on ✌️feet");
    }

    void sleeps(){
        System.out.println("Nikku sleeps everytime 💤");

    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void display(){
        sleeps();
        rome();
        makeNoice();
        eat();
    }



}
