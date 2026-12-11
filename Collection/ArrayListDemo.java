import java.util.ArrayList;
public class ArrayListDemo 
{
    public static void main (String[] args)
    {
        ArrayList<Integer> number = new ArrayList<>();

        //add
        number.add(10);
        number.add(20);
        number.add(30);
        number.add(40);
        System.out.println(number);

        //get
        System.out.println(number.get(2));

        //set
        number.set(2,50);
        System.out.println(number);

        //remove
        number.remove(2);
        System.out.println(number);

        //isEmpty
        System.out.println(number.isEmpty());

        //contains
        System.out.println(number.contains(20));

        //size
        System.out.println(number.size());

        //clear
        number.clear();
        System.out.println(number);


    }
    
}
