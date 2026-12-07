package BinarySearch;
public class BinarySearch
{
    public static int searchIndexOfElement(int[] array, int target)
    {
        //Test Case 1: array is null;
        if(array == null)
        {
            return -1;
        }

        //Test Case 2: No elemrnts in array
        if(array.length == 0)
        {
            return -1;
        }

        int leftIndex = 0;
        int rightIndex = array.length - 1;
        while(leftIndex <= rightIndex)
        {
            int midIndex = leftIndex + (rightIndex - leftIndex) / 2;

            if(array[midIndex] == target )
            {
                return midIndex;
                
            }

            if(array[midIndex] > target)
            {
                rightIndex = midIndex - 1;
                
            }

            if(array[midIndex] < target)
            {
                leftIndex = midIndex + 1;
                
            }
            
            

        }
        return -1;
        
        

    }

    public static void main(String[] args)
    {
        int[] array = {10,20,30,40,50,60,70};
        int target = 30;

        int result = searchIndexOfElement(array,target);
        System.out.println("Index of Element is: "+ result);
    }
}