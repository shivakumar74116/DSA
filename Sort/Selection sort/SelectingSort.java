import java.util.*;
public class SelectingSort 
{
    int[] getSortedArray(int[] array)
    {
        int minIndex;
        int temp;
        for(int i = 0; i < array.length-1; i++)
        { 
            minIndex = i;
            for(int j = i+1; j < array.length; j++)
            {
                if(array[j] < array[minIndex])
                {
                    minIndex = j;
                }
            }
            temp = array[i];
            array[i] = array[minIndex];
            array[minIndex] = temp;

        }
        return array;
    }
    public static void main(String[] args)
    {
        int[] array = {9,2,16,6,13};
        SelectingSort Sort = new SelectingSort();
        int[] sorted = Sort.getSortedArray(array);
        System.out.println(Arrays.toString(sorted));
        
    }
    
}
