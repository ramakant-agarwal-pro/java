package org.example;

import org.mapdb.DB;
import org.mapdb.DBMaker;
import java.util.concurrent.ConcurrentMap;

public class MapDBExample {

    public static void main(String[] args) {
        // Create or open a database
        DB db = DBMaker.fileDB("example.db").make();

        // Open a collection (Map) from the database
        ConcurrentMap<String, String> map = (ConcurrentMap<String, String>) db.hashMap("exampleMap").createOrOpen();

        // Add some entries
        map.put("key1", "value1");
        map.put("key2", "value2");

        // Access entries
        System.out.println("key1 = " + map.get("key1"));

        // Commit and close the database
        db.commit();
        db.close();
    }
}

