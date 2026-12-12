import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class CommonNumbers 
{
    public static void main(String[] args)
    {
        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(20);
        list1.add(30);
        list1.add(40);

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(20);
        list2.add(30);
        list2.add(60);

        // ArrayList<Integer> commonNumber =  getCommonNumbers(list1,list2);
        // System.out.println(commonNumber);

        // ArrayList<Integer> commonNumber1 =  getCommonNumbersUsinghashmap(list1,list2);
        // System.out.println(commonNumber1);

        ArrayList<Integer> commonNumber2 = getCommonNumbersUsingHashSet(list1, list2);
        System.out.println(commonNumber2);



    }

    public static ArrayList<Integer> getCommonNumbers(ArrayList<Integer> list1, ArrayList<Integer> list2)
    {
        ArrayList<Integer> comNum = new ArrayList<Integer>();
        for(int num1List : list1)
        {
            if(list2.contains(num1List))
            {
                comNum.add(num1List);
            }
        }
        return comNum;
    }

    //using hashMap
    public static ArrayList<Integer> getCommonNumbersUsinghashmap(ArrayList<Integer> list1, ArrayList<Integer> list2)
    {
        ArrayList<Integer> comNum = new ArrayList<Integer>();
        
        HashMap<Integer,String> map = new HashMap<>();

        for(int num1List : list1)
        {
            map.put(num1List,"a");
        }

        for(int name2List : list2)
        {
            if(map.containsKey(name2List))
            {
                comNum.add(name2List);
            }
        }

        return comNum;

    }

    public static ArrayList<Integer> getCommonNumbersUsingHashSet(ArrayList<Integer> list1, ArrayList<Integer> list2)
    {
        ArrayList<Integer> comNum = new ArrayList<>();

        HashSet<Integer> set = new HashSet<>();

        for(int new1List : list1)
        {
            set.add(new1List);

        }

        for(int new2List : list2)
        {
            if(set.contains(new2List))
            {
                comNum.add(new2List);
            }
        }

        return comNum;
    }
    
}
