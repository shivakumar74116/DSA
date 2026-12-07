public class DiffernceBetweenLargeAndSmall 
{
    static int getDifferenceBetweenLargestAndSmallest(int[] array)
    {
        int largest = array[0];
        int smallest = array[0]; 
        for(int i = 1; i < array.length; i++)
        {
            if(array[i] > largest)
            {
                largest = array[i];
            }

            if(array[i] < smallest)
            {
                smallest = array[i];
            }
        }
        int difference = largest - smallest;
        return difference;
        
    }
    public static void main(String[] args)
    {
        int[] array = {4,10,26,1,5};

       int result =  getDifferenceBetweenLargestAndSmallest(array);
       System.out.println(result);

    }
    
}
