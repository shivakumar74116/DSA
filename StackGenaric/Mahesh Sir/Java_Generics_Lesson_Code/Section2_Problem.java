// Section 2: The problem generics solve

// Attempt 1: one class per type. Same code, copied again and again.
class IntBox {
    private int value;

    IntBox(int value) {
        this.value = value;
    }

    int get() {
        return value;
    }
}

class StringBox {
    private String value;

    StringBox(String value) {
        this.value = value;
    }

    String get() {
        return value;
    }
}

// Attempt 2: one class that stores Object. No duplication, but no type safety.
class ObjectBox {
    private Object value;

    ObjectBox(Object value) {
        this.value = value;
    }

    Object get() {
        return value;
    }
}

public class Section2_Problem {
    static String readNameFromBox(ObjectBox box) {
        // The caller must remember what is inside and cast it
        String name = (String) box.get();
        return name;
    }

    public static void main(String[] args) {
        IntBox ageBox = new IntBox(22);
        StringBox nameBox = new StringBox("Asha");
        System.out.println(ageBox.get() + " " + nameBox.get());   // 22 Asha

        ObjectBox goodBox = new ObjectBox("Ravi");
        System.out.println(readNameFromBox(goodBox));              // Ravi

        ObjectBox badBox = new ObjectBox(42);                      // compiles fine...
        try {
            System.out.println(readNameFromBox(badBox));           // ...crashes at runtime
        } catch (ClassCastException exception) {
            System.out.println("Runtime crash: " + exception.getClass().getSimpleName());
        }
    }
}
