package gen.exp;

import com.sun.security.jgss.InquireType;

import java.util.function.BiConsumer;
import java.util.Map;
import java.util.HashMap;

public class BiConsumerExample {

    public static void main(String[] args) {
        Map<String, Integer> prices = new HashMap<>();
        prices.put("Apple", 109);
        prices.put("Banana", 40);
        prices.put("Orange", 60);

        // BiConsumer to increase prices by 10%
        BiConsumer<String, Integer> increasePrice = (item, price) -> {
            Integer newPrice = (int) (price*1.1);
            System.out.println("Increasing the price for " + item + " from " + price + " to " + newPrice);
            prices.put(item, newPrice);
        };

        prices.forEach(increasePrice);

      /*  // Print updated prices
        prices.forEach((item, price) ->
                System.out.println(item + ": $" + price));*/
    }
}

