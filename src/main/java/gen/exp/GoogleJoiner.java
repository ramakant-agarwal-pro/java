package gen.exp;

import com.google.common.base.Joiner;

import java.util.ArrayList;
import java.util.List;

// performs various tests with Joiner class of Guava
public class GoogleJoiner {
    public static void main(String[] args) {
        List<String> someStrs = new ArrayList<>();
        System.out.println("1- GoogleJoiner.main: " + Joiner.on(",").join(someStrs));
        someStrs = List.of("ram","shyam");
        System.out.println("2- GoogleJoiner.main: " + Joiner.on(",").join(someStrs));
        someStrs = null;
        System.out.println("3- GoogleJoiner.main: " + Joiner.on(",").join(someStrs));
    }
}
