package ua.opnu;

import java.util.Arrays;

public class Main {

    // -------------------- Завдання 4: Узагальнений filter() --------------------
    public static <T> T[] filter(T[] input, java.util.function.Predicate<T> predicate) {
        T[] temp = (T[]) new Object[input.length];
        int counter = 0;

        for (T item : input) {
            if (predicate.test(item)) {
                temp[counter++] = item;
            }
        }

        T[] result = (T[]) new Object[counter];
        System.arraycopy(temp, 0, result, 0, counter);

        return result;
    }

    // -------------------- Завдання 5: Узагальнений contains() --------------------
    public static <T extends Comparable<T>, V extends T> boolean contains(T[] array, V element) {
        for (T item : array) {
            if (item.compareTo(element) == 0) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------ MAIN ---------------------------------------
    public static void main(String[] args) {

        System.out.println("========= Завдання 1: MyOptional =========");

        MyOptional<String> empty = new MyOptional<>();
        System.out.println(empty);                               // MyOptional[empty]
        System.out.println("isPresent: " + empty.isPresent());   // false
        System.out.println("orElse: " + empty.orElse("немає"));  // "немає"

        MyOptional<String> name = new MyOptional<>("admin");
        System.out.println(name);                                // MyOptional[value=admin]
        System.out.println("get(): " + name.get());              // admin

        try {
            empty.get();
        } catch (Exception ex) {
            System.out.println("Очікуваний виняток: " + ex.getMessage());
        }

        try {
            MyOptional<String> fail = new MyOptional<>(null);
        } catch (Exception ex) {
            System.out.println("Не дозволив null: " + ex.getMessage());
        }



        System.out.println("\n========= Завдання 2: BookData (Comparable) =========");

        BookData b1 = new BookData("Harry Potter", "Rowling", 100, 450);
        BookData b2 = new BookData("Witcher", "Sapkowski", 200, 700);
        BookData b3 = new BookData("Metro", "Glukhovsky", 0, 0);

        BookData[] books = {b1, b2, b3};

        Arrays.sort(books);

        for (BookData b : books) {
            System.out.println(b);
        }



        System.out.println("\n========= Завдання 3: Printer.printArray() =========");

        Printer printer = new Printer();

        Integer[] intArr = {1, 2, 3};
        String[] strArr = {"Hello", "World"};

        printer.printArray(intArr);
        printer.printArray(strArr);



        System.out.println("\n========= Завдання 4: Узагальнений filter() =========");

        String[] words = {"car", "apple", "cat", "dog", "cup"};
        String[] filtered = filter(words, s -> s.startsWith("c"));

        System.out.println(Arrays.toString(filtered));  // ["car", "cat", "cup"]



        System.out.println("\n========= Завдання 5: Узагальнений contains() =========");

        Integer[] nums = {1, 2, 3, 4, 5};

        System.out.println(contains(nums, 3)); // true
        System.out.println(contains(nums, 7)); // false



        System.out.println("\n========= Завдання 6: GenericTwoTuple і GenericThreeTuple =========");

        GenericTwoTuple<String, Integer> t1 =
                new GenericTwoTuple<>("Age", 21);

        System.out.println(t1); // (Age, 21)

        GenericThreeTuple<String, Integer, Boolean> t2 =
                new GenericThreeTuple<>("Score", 95, true);

        System.out.println(t2); // (Score, 95, true)
    }
}
