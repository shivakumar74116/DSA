// Section 1: Quick revision of class, object and constructor
public class Section1_Revision {
    public static void main(String[] args) {
        Student asha = new Student("Asha", 91);   // asha is a reference; the object lives on the heap
        Student ravi = new Student("Ravi", 78);
        Student sameAsAsha = asha;                  // copies the reference, not the object

        System.out.println(asha);                   // Asha (91)
        System.out.println(ravi);                   // Ravi (78)
        System.out.println(sameAsAsha == asha);     // true: both point to one object
        // String wrong = asha;                     // compile error: Student cannot be converted to String
    }
}
