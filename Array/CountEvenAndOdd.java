package Array;
import java.util.*;

public class CountEvenAndOdd
{
    int[] getCountOfEvenAndOdd(int[] array)
    {

        if(array == null || array.length == 0)
            {
                return new int[] {-1,-1};
            }
        int EvenCount = 0;
        int OddCount = 0;
        for(int i = 0; i <= array.length-1; i++)
        {

            
            if(array[i] % 2 == 0)
            {
                EvenCount++;
            }
            else
            {
                OddCount++;
            }


           

        }
        return new int[] {EvenCount, OddCount};
    }
    public static void main(String[] args)
    {
        int[] array = {3,8,5,12,7};

        CountEvenAndOdd CEO = new CountEvenAndOdd();
        
       int result[] =  CEO.getCountOfEvenAndOdd(array);
       System.out.println( "["+result[0] +" , "+ result[1]+"]");
       
       
    }

    
}
