public class MyQuickSort 
{
    public static void main(String[] args)
    {
        int[] arr = {50,15,80,25,60,10,90,70,30};
        getQuickSort(arr,0,arr.length-1);
        print(arr);

    }

    static void print(int[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }

    static void getQuickSort(int[] arr,int l, int h)
    {
        if(l < h)
        {
            int pivot = partionIndex(arr,l,h);
            getQuickSort(arr,l,pivot-1);
            getQuickSort(arr,pivot+1,h);
            
        }
        
    }

    static int partionIndex(int[] arr, int l, int h)
    {
        int pivot = arr[l];
        int i = l;
        int j = h;

        while(i < j)
        {
            while( i <= h && arr[i] <= pivot)
            {
                i++;
            }

            while(j > l && arr[j] > pivot)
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

        int temp = arr[l];
        arr[l] = arr[j];
        arr[j] = temp;

        return j;

    }
    
}
