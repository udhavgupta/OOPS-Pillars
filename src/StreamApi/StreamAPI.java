package StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPI {
    public void findEven() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> even = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toUnmodifiableList());
        System.out.println(even);
    }

    public void countWord() {
        List<String> names = Arrays.asList("Asha", "lata", "Ashmita", "pandey", "Ananaya");
        names.stream()
                .filter(n -> n.startsWith("A"))
                .map(String::toUpperCase)
                .sorted()
                .forEach(System.out::println);

    }

}
