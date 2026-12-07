public class MySelectionSort 
{
    public static void main(String[] args)
    {
        int[] arr = {9,2,16,6,13};
        int[]result = getSelectionSort(arr);
        for(int i =0; i < result.length; i++)
        {
            System.out.print(result[i]+" ");
        }
    }

    static int[] getSelectionSort(int[] arr)
    {
        for(int i = 0; i < arr.length-1; i++)
        {
            int minindex = i;
            for(int j = i+1; j < arr.length; j++)
            {
                if(arr[minindex] > arr[j])
                {
                    minindex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minindex];
            arr[minindex] = temp;

        }
        return arr;
    }
    
}
