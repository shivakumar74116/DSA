// Section 3: Using Box<T> with different types
public class Section3_GenericClass {
    public static void main(String[] args) {
        Box<Integer> ageBox = new Box<Integer>(22);   // full form
        Box<String> nameBox = new Box<>("Asha");      // diamond: compiler infers String
        Box<Student> studentBox = new Box<>(new Student("Ravi", 78));

        int age = ageBox.get();                        // no cast needed
        String name = nameBox.get();                   // no cast needed
        Student student = studentBox.get();

        System.out.println(age + " " + name + " " + student);  // 22 Asha Ravi (78)

        nameBox.set("Kiran");
        System.out.println(nameBox);                   // Box[Kiran]
        // nameBox.set(42);                            // compile error: int cannot be converted to String

        Box<String> emptyBox = new Box<>(null);
        System.out.println(emptyBox.isEmpty());        // true
    }
}
