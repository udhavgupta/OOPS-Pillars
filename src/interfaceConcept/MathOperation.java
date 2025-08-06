package interfaceConcept;

@FunctionalInterface
public interface MathOperation {
    static int sum(int a , int b){return a+b;}
    int operate(int a , int b);
}
