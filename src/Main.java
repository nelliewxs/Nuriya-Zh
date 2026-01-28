import java.util.*;

public class Main {
    public static void main(String[] args) {

        // 1. Merge Unique Elements
        ArrayList<String> books1 = new ArrayList<>(List.of("Harry Potter", "1984"));
        ArrayList<String> books2 = new ArrayList<>(List.of("1984", "The Hobbit"));

        Set<String> uniqueBooks = new HashSet<>();
        uniqueBooks.addAll(books1);
        uniqueBooks.addAll(books2);
        System.out.println("1. " + uniqueBooks);

        // 2. Find Maximum Element
        ArrayList<String> movies = new ArrayList<>(List.of("Avatar", "Interstellar", "Up"));

        String longest = movies.get(0);
        for (String movie : movies) {
            if (movie.length() > longest.length()) {
                longest = movie;
            }
        }
        System.out.println("2. " + longest);

        // 3. Count Occurrences
        ArrayList<String> foods = new ArrayList<>(List.of("Pizza", "Burger", "Pizza"));

        int count = 0;
        for (String food : foods) {
            if (food.equals("Pizza")) {
                count++;
            }
        }
        System.out.println("3. " + count);

        // 4. Remove All Matching Elements
        ArrayList<String> fruits = new ArrayList<>(List.of("Apple", "Banana", "Orange", "Banana"));
        fruits.removeIf(fruit -> fruit.equals("Banana"));
        System.out.println("4. " + fruits);

        // 5. Replace All Elements
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Blue", "Green"));
        Collections.fill(colors, "Black");
        System.out.println("5. " + colors);

        // 6. Check Sublist Presence
        ArrayList<String> sports = new ArrayList<>(List.of("Football", "Tennis", "Basketball"));
        ArrayList<String> subSports = new ArrayList<>(List.of("Football", "Tennis"));

        boolean contains = sports.containsAll(subSports);
        System.out.println("6. " + contains);

        // 7. Find Index of Element
        ArrayList<String> flowers = new ArrayList<>(List.of("Rose", "Tulip", "Rose"));
        System.out.println("7. First: " + flowers.indexOf("Rose"));
        System.out.println("7. Last: " + flowers.lastIndexOf("Rose"));

        // 8. Remove Duplicates
        ArrayList<String> animals = new ArrayList<>(List.of("Cat", "Dog", "Cat"));
        Set<String> uniqueAnimals = new LinkedHashSet<>(animals);
        animals = new ArrayList<>(uniqueAnimals);
        System.out.println("8. " + animals);

        // 9. Convert ArrayList to Array
        ArrayList<String> cities = new ArrayList<>(List.of("Paris", "London"));
        String[] cityArray = cities.toArray(new String[0]);
        System.out.println("9. " + Arrays.toString(cityArray));

        // 10. Convert Array to ArrayList
        Integer[] numbers = {1, 2, 3};
        ArrayList<Integer> numberList = new ArrayList<>(Arrays.asList(numbers));
        System.out.println("10. " + numberList);
    }
}