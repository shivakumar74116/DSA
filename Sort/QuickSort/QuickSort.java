public class QuickSort 
{
    public static void main(String[] args)
    {
        int[] arr = {50,15,80,25,60,10,90,40,70,30};
        System.out.println("Before Sorting");
        println(arr);
        quickSort(arr,0,arr.length-1);
        System.out.println("After Sorting");
        println(arr);

    }

    static void println(int[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }

    static void quickSort(int[]arr,int low,int high)
    {
        if(low < high)
        {
        int pivotIndex = partition(arr,low,high);
        quickSort(arr, low, pivotIndex-1);
        quickSort(arr,pivotIndex+1,high);
        }
        
    }

    static int partition(int[] arr,int low, int high)
    {
        int i = low;
        int j = high;
        int pivot = arr[low];

        while(i < j)
        {
            while(i <= high && arr[i] <= pivot )
            {
                i++;
            }

            while(arr[j] > pivot)
            {
                j--;
            }

            if(i < j)
            {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[j];
        arr[j] = arr[low];
        arr[low] = temp;

        return j;



    }
    
}
