import java.util.*;
public class FindNum 
{
    public static void main(String[] args)
    {
        // int[] arr = {10,20,30,40,50,60,70,100};
        // int num = 20;
        Scanner sc = new Scanner(System.in);
        System.out.println("Give arr length");
        int length = sc.nextInt();
        
        System.out.println("Give Arr Elements");
        int[] arr = new int[length];
        for(int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("Give Num To Find");
        int num = sc.nextInt();
        System.out.println(findNum(arr,num));

        sc.close();
    }

    static boolean findNum(int[] arr, int num)
    {
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == num)
            {
                return true;
            }
        }
        return false;
    }
    
}
