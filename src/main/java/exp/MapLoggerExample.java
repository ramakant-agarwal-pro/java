package exp;

import java.util.Map;
import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MapLoggerExample {
    private static final Logger logger = LoggerFactory.getLogger(MapLoggerExample.class);

    public static void main(String[] args) {
        Map<String, String> myMap = new HashMap<>();
        myMap.put("key1", "value1");
        myMap.put("key2", "value2");

        logger.info(myMap.toString());
        System.out.println("MapLoggerExample.main:" + myMap);

    }
}
