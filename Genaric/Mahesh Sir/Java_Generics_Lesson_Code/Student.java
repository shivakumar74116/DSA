// Section 1: a plain class used across the lesson
public class Student {
    private String name;
    private int marks;

    // Constructor: runs once when the object is created with "new"
    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        String description = name + " (" + marks + ")";
        return description;
    }
}
