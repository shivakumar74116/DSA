import java.util.ArrayList;
import java.util.List;

// Section 7: Wildcards
public class Section7_Wildcards {

    // ? = any type. We can only read items as Object.
    static int countNonNull(List<?> items) {
        int count = 0;
        for (Object item : items) {
            if (item != null) {
                count++;
            }
        }
        return count;
    }

    // ? extends Number = "Number or any subclass". Safe to READ as Number (Producer).
    static double sumAll(List<? extends Number> numbers) {
        double total = 0;
        for (Number number : numbers) {
            total += number.doubleValue();
        }
        return total;
    }

    // ? super Integer = "Integer or any superclass". Safe to WRITE Integers (Consumer).
    static void addFirstN(List<? super Integer> destination, int howMany) {
        for (int value = 1; value <= howMany; value++) {
            destination.add(value);
        }
    }

    // PECS in one method: copy from a producer into a consumer
    static <T> void copy(List<? extends T> source, List<? super T> destination) {
        for (T item : source) {
            destination.add(item);
        }
    }

    public static void main(String[] args) {
        List<Integer> marks = List.of(67, 91, 45);
        List<Double> prices = List.of(9.5, 20.25);

        System.out.println(countNonNull(List.of("a", "b")));   // 2
        System.out.println(sumAll(marks));                      // 203.0
        System.out.println(sumAll(prices));                     // 29.75

        List<Number> numbers = new ArrayList<>();
        List<Object> objects = new ArrayList<>();
        addFirstN(numbers, 3);
        addFirstN(objects, 2);
        System.out.println(numbers + " " + objects);           // [1, 2, 3] [1, 2]

        List<Number> allNumbers = new ArrayList<>();
        copy(marks, allNumbers);
        copy(prices, allNumbers);
        System.out.println(allNumbers);                         // [67, 91, 45, 9.5, 20.25]

        List<? extends Number> readOnlyView = marks;
        Number firstNumber = readOnlyView.get(0);               // reading is fine
        // readOnlyView.add(10);                                // compile error: cannot add
        System.out.println(firstNumber);                        // 67
    }
}
