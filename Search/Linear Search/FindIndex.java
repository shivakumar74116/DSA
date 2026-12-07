//import java.util.*;
public class FindIndex 
{
    public static void main(String[] args)
    {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Give length Of Number");
        // int length = sc.nextInt();
        
        // int[] arr = new int[length];

        // System.out.println("Give arr elements");
        // for(int i = 0; i < arr.length; i++)
        // {
        //     arr[i] = sc.nextInt();
        // }
        
        // System.out.println("Which Number To Find");
        // int num = sc.nextInt();
        // sc.close();

        int[] arr = {2,4,6,8};
        int num = 9;

        System.out.println(findNumberIndex(arr,num));

    }
    
    static int findNumberIndex(int[] arr, int num)
    {
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == num)
            {
                return i;
            }

            if(arr[i] > num)
            {
                return i;
            }
            
        }
        return arr.length ;
        
    }
}
