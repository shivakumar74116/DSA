import java.util.*;
public class BubbleSort 
{
    int[] getSortedArray(int[] array)
    {
        
        for(int i = 0; i < array.length -1 ; i++)
        {
            for(int j = 0; j < array.length -1 - i; j++)
            {
                 if(array[j] > array [j+1])
                {
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                    
                }

            }
        }
        return array;
        
    }

    public static void main(String[] args)
    {
        int[] array = {5,4,3,2,1};
        BubbleSort Bubble = new  BubbleSort();
        System.out.println("Before Sorting");
        System.out.println(Arrays.toString(array));
        System.out.println();

        int[] BubbleSortedArray = Bubble.getSortedArray(array);
        System.out.println("After Sorting");
        System.out.println(Arrays.toString(BubbleSortedArray));
    }
    
}
