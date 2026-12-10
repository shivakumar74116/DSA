// Section 6: Bounded type parameters
public class Section6_Bounded {

    // T must be Number or a subclass, so we can call doubleValue()
    static <T extends Number> double sum(T[] numbers) {
        double total = 0;
        for (T number : numbers) {
            total += number.doubleValue();
        }
        return total;
    }

    // T must know how to compare itself with another T
    static <T extends Comparable<T>> T findMax(T[] items) {
        if (items == null || items.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        T largestSoFar = items[0];
        for (T item : items) {
            if (item.compareTo(largestSoFar) > 0) {
                largestSoFar = item;
            }
        }
        return largestSoFar;
    }

    public static void main(String[] args) {
        Integer[] marks = {67, 91, 45};
        Double[] prices = {9.5, 20.25};
        String[] names = {"Ravi", "Asha", "Kiran"};

        System.out.println(sum(marks));       // 203.0
        System.out.println(sum(prices));      // 29.75
        // sum(names);                         // compile error: String is not a Number

        System.out.println(findMax(marks));   // 91
        System.out.println(findMax(names));   // Ravi (alphabetical order)

        try {
            findMax(new Integer[0]);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());   // Array must not be empty
        }
    }
}
