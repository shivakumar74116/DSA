import java.util.Arrays;

// Section 5: Generic methods. The <T> before the return type declares the method's own type parameter.
public class Section5_GenericMethods {

    static <T> void printAll(T[] items) {
        for (T item : items) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    static <T> T getFirst(T[] items) {
        if (items == null || items.length == 0) {
            return null;
        }
        T firstItem = items[0];
        return firstItem;
    }

    static <T> void swap(T[] items, int first, int second) {
        T temporary = items[first];
        items[first] = items[second];
        items[second] = temporary;
    }

    static <T> int countOccurrences(T[] items, T target) {
        int count = 0;
        for (T item : items) {
            boolean matches = (item == null) ? (target == null) : item.equals(target);
            if (matches) {
                count++;
            }
        }
        return count;
    }

    static <K, V> Pair<K, V> makePair(K key, V value) {
        Pair<K, V> pair = new Pair<>(key, value);
        return pair;
    }

    public static void main(String[] args) {
        Integer[] marks = {67, 91, 45, 91};
        String[] names = {"Asha", "Ravi", "Kiran"};

        printAll(marks);                                   // 67 91 45 91
        printAll(names);                                   // Asha Ravi Kiran

        String firstName = getFirst(names);                // T inferred as String
        System.out.println(firstName);                     // Asha
        System.out.println(getFirst(new String[0]));       // null (edge case: empty array)

        swap(names, 0, 2);
        System.out.println(Arrays.toString(names));        // [Kiran, Ravi, Asha]

        System.out.println(countOccurrences(marks, 91));   // 2

        Pair<String, Double> cgpa = makePair("Asha", 8.7);
        System.out.println(cgpa);                          // (Asha, 8.7)

        // Explicit type argument (rarely needed):
        Integer firstMark = Section5_GenericMethods.<Integer>getFirst(marks);
        System.out.println(firstMark);                     // 67
    }
}
