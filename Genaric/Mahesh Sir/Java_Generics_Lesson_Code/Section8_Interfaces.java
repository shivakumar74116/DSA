import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Section 8: Generic interfaces and inheritance

// A generic interface, like the ones you will see in Spring Data (CrudRepository<T, ID>)
interface Repository<T, ID> {
    void save(ID id, T item);
    T findById(ID id);
    int count();
}

// Option 1: implement it for one specific type
class StudentRepository implements Repository<Student, Integer> {
    private final Map<Integer, Student> studentsById = new HashMap<>();

    @Override
    public void save(Integer id, Student student) {
        studentsById.put(id, student);
    }

    @Override
    public Student findById(Integer id) {
        Student found = studentsById.get(id);
        return found;
    }

    @Override
    public int count() {
        int total = studentsById.size();
        return total;
    }
}

// Option 2: stay generic and pass the type parameters through
class InMemoryRepository<T, ID> implements Repository<T, ID> {
    private final Map<ID, T> itemsById = new HashMap<>();

    @Override
    public void save(ID id, T item) {
        itemsById.put(id, item);
    }

    @Override
    public T findById(ID id) {
        T found = itemsById.get(id);
        return found;
    }

    @Override
    public int count() {
        int total = itemsById.size();
        return total;
    }
}

// Extending a generic class and fixing T
class StringBoxV2 extends Box<String> {
    StringBoxV2(String value) {
        super(value);
    }

    int length() {
        int textLength = get().length();
        return textLength;
    }
}

public class Section8_Interfaces {
    public static void main(String[] args) {
        Repository<Student, Integer> students = new StudentRepository();
        students.save(101, new Student("Asha", 91));
        System.out.println(students.findById(101) + " count=" + students.count()); // Asha (91) count=1

        Repository<String, String> cities = new InMemoryRepository<>();
        cities.save("BLR", "Bengaluru");
        System.out.println(cities.findById("BLR"));            // Bengaluru
        System.out.println(cities.findById("XYZ"));            // null

        StringBoxV2 wordBox = new StringBoxV2("generics");
        System.out.println(wordBox.length());                  // 8

        // Integer IS-A Number ...
        Number number = Integer.valueOf(5);
        // ... but List<Integer> is NOT a List<Number>:
        List<Integer> integers = new ArrayList<>();
        // List<Number> numbers = integers;                   // compile error
        List<? extends Number> numbersView = integers;        // this is allowed
        System.out.println(number + " " + numbersView.size()); // 5 0
    }
}
