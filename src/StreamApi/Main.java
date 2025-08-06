package StreamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Main{
    public static void main(String[] args) {
        //PREDICATE USE CASE
        Predicate<Integer> EVEN=(n)->n%2==0;

        System.out.println(EVEN.test(10));
        System.out.println(EVEN.test(7));

        Function<Integer,String> concatInt=(n)->"Number - "+n;
        System.out.println(concatInt.apply(110));

        //Supplier<Double> getRandomNo =()->Math.random();
        Supplier<Double> getRandomNo =Math::random;

        System.out.println(getRandomNo.get());

        //COLLECTION FRAMEWORK USCASE
        List<String> name=List.of("Bheem","Raju","Jaggu","Chutki","Kaalia","Bhollu");

        name.stream().filter(n-> n.startsWith("B"))
                .map(String::toUpperCase) //Or  .map(n->n.toUpperCase())
                .sorted()
                .forEach(System.out::println);

        //List<nuNames> name=List.of("b","b");
        List<String> nuNames=name.stream()
                .filter(n-> n.startsWith("B"))
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());

        System.out.println(nuNames.size());

        //Filter even number Using Stream API
        StreamAPI s1=new StreamAPI();
        s1.findEven();


        //Employee

        List<Employee> employee= Arrays.asList(
                new Employee("Udhav","developer",100000),
                new Employee("Shivam","Senior Architect",200000),
                new Employee("Niharika","Sr. Magarer",450000)
        );

        List<String> developer=employee.stream()
                .filter(n->n.getRole().equalsIgnoreCase("Developer"))
                .map(Employee::getName)
                .collect(Collectors.toUnmodifiableList());
        System.out.println(developer);

        employee.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .forEach(System.out::println);


        //Similiar First Letter
        s1.countWord();


    }

}


