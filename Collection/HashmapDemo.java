import java.util.HashMap;
public class HashmapDemo 
{
    public static void main(String[] args)
    {
        HashMap<Integer,String> map = new HashMap<>();

        //put
        map.put(101,"Shiva");
        map.put(102,"Rahul");
        map.put(103,"Raju");
        System.out.println(map);

        //get -- using key value
        System.out.println(map.get(102));

        //value
        System.out.println(map.values());

        //keys
        System.out.println(map.keySet());

        //entrySet
        System.out.println(map.entrySet());

        //size
        System.out.println(map.size());

        //isEmpty()
        System.out.println(map.isEmpty());

        //contains key()
        System.out.println(map.containsKey(101));

        //contains value()
        System.out.println(map.containsValue("Shiva"));

        //remove
        map.remove(102);
        System.out.println(map);

        //clear
        map.clear();
        System.out.println(map);

    
    }
    
}
