package gen.exp.generic;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FunctionIdentityExample {
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob", "Charlie");

        // Convert the list to a map where the key is the name itself
        Map<Integer, String> nameMap = names.stream()
                .collect(Collectors.toMap(String::length, Function.identity()));

        System.out.println(nameMap + " : and :" + nameMap.get(3));
    }
}

