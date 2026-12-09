import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class CommonStudents 
{
    public static void main(String[] args)
    {
        ArrayList<String> batch1 = new ArrayList<>();
        batch1.add("mahesh");
        batch1.add("mahesh");
        batch1.add("mahesh");
        batch1.add("Shivu");
        batch1.add("suraj");
        batch1.add("kishor");
        

        System.out.println(batch1);

        ArrayList<String> batch2 = new ArrayList<>();
        batch2.add("mahesh");
        batch2.add("Shisha");
        batch2.add("Jony");
        batch2.add("Harsh");
        System.out.println(batch2);

        // ArrayList<String> commonStudents = getCommonStudents(batch1, batch2);
        // System.out.println(commonStudents);

        //ArrayList<String> getCommonStudents = getCommonStudentsFastUsingHashSet(batch1, batch2);
        //System.out.println(getCommonStudents);

        ArrayList<String> getCommonStudents = getCommonStudentsUsingHashmap(batch1, batch2);
        System.out.println(getCommonStudents);
 



        

    }

    public static ArrayList<String> getCommonStudents(ArrayList<String> list1, 
        ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        
        for(String nameList1 : list1)
        {
            if(list2.contains(nameList1))
            {
                commonStudents.add(nameList1);
            }
        }
        return commonStudents;
    }

    public static ArrayList<String> getCommonStudentsFastUsingHashSet(ArrayList<String> list1, 
        ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        
        HashSet<String> list1NamesSet = new HashSet<>();
        for(String nameList1 : list1)
        {
            list1NamesSet.add(nameList1.toLowerCase());
        }
        
        for(String nameList2 : list2)
        {
            if(list1NamesSet.contains(nameList2.toLowerCase()))
            {
                commonStudents.add(nameList2);
            }
        }

        return commonStudents;
    }

    public static ArrayList<String> getCommonStudentsUsingHashmap(ArrayList<String> list1, 
        ArrayList<String> list2)
        {

            ArrayList<String> commonStudents = new ArrayList<>();

            HashMap<String, Integer> list1NamesHashMap = new HashMap<>();
            for(String list1Name : list1)
            {
                list1NamesHashMap.put(list1Name.toLowerCase(), 1);
            }

            for(String list2Name : list2)
            {
                if(list1NamesHashMap.containsKey(list2Name.toLowerCase()))
                    commonStudents.add(list2Name);
            }

            return commonStudents;

        }




    
}
