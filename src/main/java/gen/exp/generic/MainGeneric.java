package gen.exp.generic;

import java.util.ArrayList;
import java.util.List;

public class MainGeneric {
    public static void main(String[] args) {
        List<Cat> cats = getCats();
        List<Dog> dogs = getDogs();
        callMethod(cats);
        callMethod(dogs);
    }

    private static void callMethod(List<? extends Animal> animals) {
        for(Animal animal:animals)
            animal.makeSound();
    }
    private static List<Dog> getDogs() {
        List<Dog> dogs = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            dogs.add(new Dog());
        }
        return dogs;
    }

    private static List<Cat> getCats() {
        List<Cat> cats = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            cats.add(new Cat());
        }
        return cats;
    }
}
