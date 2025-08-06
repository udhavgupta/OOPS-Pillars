package interfaceConcept;

import StreamApi.Employee;
import StreamApi.StreamAPI;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Main {

    // Normal Usuage
    public static void main(String[] args) {
        MathOperationImpl sum1=new MathOperationImpl();
        int sum=sum1.operate(5,5);
        System.out.println("Addition is : "+sum);

        //FUNCTIONAL INTERFACE USUAGE
        MathOperation multi1=new MathOperation() {
            @Override
            public int operate(int a, int b) {
                return a*b;
            }
        };
        System.out.println("Result of multiplication :"+ multi1.operate(10,20));

        // FUNCTIONAL INTERFACE WITH LAMBDA EXPRESSION USUAGE
        MathOperation divi1=(int a, int b)-> a/b;
        System.out.println("division : "+ divi1.operate(10,10));

        Flyable fly1=(a)->System.out.println(a+ " can fly high");
        fly1.flying("Mighty Raju");

       // MathOperation add=MathOperation::sum;
        System.out.println("Addition :" + MathOperation.sum(10,20));







    }
}
