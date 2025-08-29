package exp.redis;

import redis.clients.jedis.Jedis;

public class RedisExample {
    public static void main(String[] args) {
        // Connect to Redis running on localhost at default port 6379
        try (Jedis jedis = new Jedis("localhost", 6379)) {
            System.out.println("Connected to Redis!");

            // Set a key-value pair
            jedis.set("user:1001", "John Doe");

            // Retrieve the value
            String value = jedis.get("user:1001");
            System.out.println("Stored in Redis: " + value);

            // Check if a key exists
            System.out.println("Key exists: " + jedis.exists("user:1001"));

            // Delete the key
            jedis.del("user:1001");

            // Verify deletion
            System.out.println("Key exists after deletion: " + jedis.exists("user:1001"));
            jedis.hset("user:1002", "name", "Alice");
            jedis.hset("user:1002", "age", "30");
            System.out.println(jedis.hgetAll("user:1002"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
