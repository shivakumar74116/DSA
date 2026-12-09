import java.util.ArrayList;
import java.util.List;

// Section 9: Type erasure, wrappers and restrictions
public class Section9_Erasure {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        List<Integer> marks = new ArrayList<>();

        // After compilation both are just ArrayList: the type argument is erased
        boolean sameClass = names.getClass() == marks.getClass();
        System.out.println(sameClass);                    // true
        System.out.println(names.getClass().getName());   // java.util.ArrayList

        // Primitives are not allowed as type arguments; use wrapper classes
        // List<int> wrong = new ArrayList<>();           // compile error
        marks.add(91);                                    // autoboxing: int -> Integer
        int firstMark = marks.get(0);                     // unboxing: Integer -> int
        System.out.println(firstMark);                    // 91

        // Danger of raw types: no compile-time check
        @SuppressWarnings({"rawtypes", "unchecked"})
        List rawList = names;
        rawList.add(42);                                  // compiles, with a warning
        try {
            String first = names.get(0);                  // crash happens here, far from the bug
            System.out.println(first);
        } catch (ClassCastException exception) {
            System.out.println("Raw type bug: " + exception.getClass().getSimpleName());
        }
    }
}
