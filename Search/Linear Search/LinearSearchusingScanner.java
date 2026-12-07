import java.util.*;
public class LinearSearchusingScanner

{
    public static void linear(int array[],int key)
    {
        boolean found = false;

        for(int i = 0; i<array.length; i++)
        {
            if(array[i] == key)
            {
                System.out.println("key is found: "+i);
                found = true;
                break;
            }
        }
        if(found == false)
        {
            System.out.println("Key is Not Found");
        }
    }
    public static void main(String[] args)
    {
        // int[] array = {10,20,30,60,50};
        // int key = 40;
        

        //using scanner
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a length");
        int length = sc.nextInt();

        int[] array = new int[length];

        System.out.println("Insert"+length+"elements");
        for(int i = 0; i<array.length; i++)
        {
            array[i] = sc.nextInt();
        }

        System.out.println("Enter a key");
        int key = sc.nextInt();

        linear(array,key);

        sc.close();
    }
    
}
