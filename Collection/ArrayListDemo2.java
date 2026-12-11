
import java.util.ArrayList;
public class ArrayListDemo2 
{

    // Create ArrayList
    static ArrayList<Integer> numbers = new ArrayList<>();

    // Add elements
    public static void addElements() 
    {
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
    }

    // Display elements
    public static void display() 
    {
        System.out.println(numbers);
    }

    // Get element
    public static void getElement(int index) {
        System.out.println(numbers.get(index));
    }

    // Update element
    public static void updateElement(int index, int value) {
        numbers.set(index, value);
    }

    // Remove element by index
    public static void removeElement(int index) {
        numbers.remove(index);
    }

    // Get size
    public static void getSize() {
        System.out.println(numbers.size());
    }

    // Check element
    public static void searchElement(int value) {
        System.out.println(numbers.contains(value));
    }

    // Main method
    public static void main(String[] args) {

        addElements();

        display();

        getElement(1);

        updateElement(1, 100);
        display();

        removeElement(2);
        display();

        getSize();

        searchElement(40);
    }
}

    

