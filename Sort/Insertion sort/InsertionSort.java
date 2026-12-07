import java.util.*;
public class InsertionSort 
{
    static int[] getSortedArray(int[] array)
    {
        
        for(int i = 1; i < array.length; i++)
        {
            int preIndex = i - 1;
             int key = array[i];
            

            while(preIndex >= 0 && array[preIndex] > key )
            {
                array[preIndex + 1] = array[preIndex];
                preIndex--;
                
            }
            array[preIndex + 1] = key;
        }
        return array;

    }
    public static void main(String[] args)
    {
        int[] array = {8,7,6,5,4};
        int[] result = getSortedArray(array);
        System.out.println(Arrays.toString(result));
    }
    
}
