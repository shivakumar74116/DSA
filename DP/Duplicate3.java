public class Duplicate3 
{
    public static void main(String[] args)
    {
        int[] arr = {4,2,1,4,2,4};
        getDuplicateValues(arr);
    }

    public static void getDuplicateValues(int[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            int value = Math.abs(arr[i]);
            int newIndex = value;

            if(arr[newIndex] < 0)
            {
                System.out.println(value);
            }
            else
            {
                arr[newIndex] = arr[newIndex] * -1;
            }


        }
    }
    
}
