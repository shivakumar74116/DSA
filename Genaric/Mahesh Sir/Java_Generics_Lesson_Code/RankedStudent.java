// Section 6: making your own class work with <T extends Comparable<T>>
public class RankedStudent implements Comparable<RankedStudent> {
    private final String name;
    private final int marks;

    public RankedStudent(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(RankedStudent other) {
        int comparison = Integer.compare(this.marks, other.marks);
        return comparison;
    }

    @Override
    public String toString() {
        String description = name + " (" + marks + ")";
        return description;
    }
}
