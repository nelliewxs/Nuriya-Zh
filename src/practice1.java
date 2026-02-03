import java.util.*;

public class practice1 {

    public static void main(String[] args) {

        // 1. Merge Unique Elements (books)
        ArrayList<String> books1 = new ArrayList<>(Arrays.asList("Harry Potter", "1984", "Dune"));
        ArrayList<String> books2 = new ArrayList<>(Arrays.asList("Anna Karenina", "Crime and punishment", "Dune"));
        Set<String> uniqueBooks = new LinkedHashSet<>(books1);
        uniqueBooks.addAll(books2);
        System.out.println("1. Unique books: " + uniqueBooks);

        // 2. Find Maximum Element (movie titles by length)
        ArrayList<String> movies = new ArrayList<>(Arrays.asList("Titanic", "Avatar", "Interstellar"));
        String longestMovie = Collections.max(movies, Comparator.comparingInt(String::length));
        System.out.println("2. Longest movie: " + longestMovie);

        // 3. Count Occurrences ("Pizza")
        ArrayList<String> foods = new ArrayList<>(Arrays.asList("Pizza", "Beshbarmak", "Pizza", "Pasta"));
        int pizzaCount = Collections.frequency(foods, "Pizza");
        System.out.println("3. Pizza count: " + pizzaCount);

        // 4. Remove All Matching Elements ("Banana")
        ArrayList<String> fruits = new ArrayList<>(Arrays.asList("Apple", "Banana", "Orange", "Banana"));
        fruits.removeIf(f -> f.equals("Banana"));
        System.out.println("4. Fruits without Banana: " + fruits);

        // 5. Replace All Elements with "Black"
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Blue", "White"));
        Collections.fill(colors, "Black");
        System.out.println("5. Colors replaced: " + colors);

        // 6. Check Sublist Presence
        ArrayList<String> sports = new ArrayList<>(Arrays.asList("Swimming", "Basketball", "Tennis"));
        ArrayList<String> subSports = new ArrayList<>(Arrays.asList("Swimming", "Tennis"));
        System.out.println("6. Contains sublist: " + sports.containsAll(subSports));

        // 7. Find Index of Element ("Rose")
        ArrayList<String> flowers = new ArrayList<>(Arrays.asList("Rose", "Lily", "Rose", "Tulip"));
        System.out.println("7. First index: " + flowers.indexOf("Rose"));
        System.out.println("   Last index: " + flowers.lastIndexOf("Rose"));

        // 8. Remove Duplicates (animals)
        ArrayList<String> animals = new ArrayList<>(Arrays.asList("Cat", "Dog", "Cat", "Bird"));
        animals = new ArrayList<>(new LinkedHashSet<>(animals));
        System.out.println("8. Unique animals: " + animals);

        // 9. Convert ArrayList to Array (cities)
        ArrayList<String> cities = new ArrayList<>(Arrays.asList("Bishkek", "Osh", "Naryn"));
        String[] cityArray = cities.toArray(new String[0]);
        System.out.println("9. Cities array: " + Arrays.toString(cityArray));

        // 10. Convert Array to ArrayList (numbers)
        Integer[] numbersArray = {1, 2, 3, 4};
        ArrayList<Integer> numbersList = new ArrayList<>(Arrays.asList(numbersArray));
        System.out.println("10. Numbers list: " + numbersList);

        // 11. Find Common Elements (countries)
        ArrayList<String> countries1 = new ArrayList<>(Arrays.asList("USA", "France", "Italy"));
        ArrayList<String> countries2 = new ArrayList<>(Arrays.asList("Italy", "Germany", "USA"));
        countries1.retainAll(countries2);
        System.out.println("11. Common countries: " + countries1);

        // 12. Remove Even-Length Strings (names)
        ArrayList<String> names = new ArrayList<>(Arrays.asList("Diana", "Fatima", "Nuriya", "Samina"));
        names.removeIf(n -> n.length() % 2 == 0);
        System.out.println("12. Odd length names: " + names);

        // 13. Find Smallest Element (songs by length)
        ArrayList<String> songs = new ArrayList<>(Arrays.asList("Hello", "Sky", "Wonderful"));
        String shortestSong = Collections.min(songs, Comparator.comparingInt(String::length));
        System.out.println("13. Shortest song: " + shortestSong);

        // 14. Replace All Vowels with "*"
        ArrayList<String> words = new ArrayList<>(Arrays.asList("Apple", "Orange"));
        ArrayList<String> replacedWords = new ArrayList<>();
        for (String w : words) {
            replacedWords.add(w.replaceAll("[AEIOUaeiou]", "*"));
        }
        System.out.println("14. Words without vowels: " + replacedWords);

        // 15. Partition ArrayList (even & odd)
        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();
        for (int n : nums) {
            if (n % 2 == 0) even.add(n);
            else odd.add(n);
        }
        System.out.println("15. Even: " + even + ", Odd: " + odd);

        // 16. Rotate Elements (days)
        ArrayList<String> days = new ArrayList<>(Arrays.asList(
                "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"));
        Collections.rotate(days, 2);
        System.out.println("16. Rotated days: " + days);

        // 17 Remove Null Values (student names)
        ArrayList<String> students = new ArrayList<>(Arrays.asList("Aida", null, "Nuriya", null));
        students.removeIf(Objects::isNull);
        System.out.println("17. Students without null: " + students);

        // 18. Find Second Largest Element (movie titles by length)
        ArrayList<String> movieTitles = new ArrayList<>(Arrays.asList("Up", "Avatar", "Titanic"));
        movieTitles.sort(Comparator.comparingInt(String::length).reversed());
        System.out.println("18. Second longest movie: " + movieTitles.get(1));

        // 19. Replace Elements with Lengths (fruits)
        ArrayList<String> fruits2 = new ArrayList<>(Arrays.asList("Apple", "Kiwi", "Banana"));
        ArrayList<Integer> lengths = new ArrayList<>();
        for (String f : fruits2) {
            lengths.add(f.length());
        }
        System.out.println("19. Fruit lengths: " + lengths);

        // 20 Create Nested ArrayList (departments)
        ArrayList<ArrayList<String>> departments = new ArrayList<>();
        departments.add(new ArrayList<>(Arrays.asList("Aruuke", "Sanchik")));
        departments.add(new ArrayList<>(Arrays.asList("Azhara", "Saku")));
        System.out.println("20. Departments:");
        for (ArrayList<String> dept : departments) {
            System.out.println(dept);
        }
    }
}
