import java.util.*;
public class SwapEvenOdd 
{
    int[] swapEvenOddNumbers(int[] array)
    {
        int j = 0;
        for(int i = 0; i < array.length; i++)
        {
            if(array[i] % 2 == 0)
            {
                //swap
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;

                j++;

            }
        }
        return array;

    }
    public static void main(String[] args)
    {
        int[] array = {3,1,2,4,7,6};
        SwapEvenOdd SEO = new SwapEvenOdd();

        int[] result = SEO.swapEvenOddNumbers(array);
        System.out.println(Arrays.toString(result));

    }
    
}
