package inheritanceConcepts;

public class Dog extends Animal {

        public  Dog( String name){
            super(name);

        }
        public void makeNoise()
        {
            System.out.println("bhow bhow");
        }
        void sleep(){
            System.out.println("my DOg sleeps zzzzzzzzz");
        }

        void roam(){
            System.out.println("my dog roamming!");
        }

        public void play(){
            System.out.println( getName()+ "plays alot ");
        }
    }


