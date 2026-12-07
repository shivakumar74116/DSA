public class MyMergeSort 
{
    public static void main(String[] args)
    {
        int[] arr = {10,4,8,5,6,3,7,2,1};
        getMergerSort(arr,0,arr.length-1);
        print(arr);
    }

    static void print(int[]arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }

    static void getMergerSort(int[] arr,int l, int h)
    {
        
        if(l >= h)
        {
            return;
        }
        int mid = l+(h - l)/2;
        getMergerSort(arr,l,mid);
        getMergerSort(arr,mid+1,h);
        merge(arr,mid,l,h);

    }

    static void merge(int[] arr, int mid, int l, int h)
    {
        int result[] = new int[h-l+1];
        int k = 0;

        int i = l;
        int j = mid+1;

        while(i <= mid && j <= h)
        {
            if(arr[i] > arr[j])
            {
                result[k] = arr[j];
                j++;
            }
            else
            {
                result[k] = arr[i];
                i++;
            }
            k++;
        }
        while(i <= mid)
        {
            result[k] = arr[i];
            i++;
            k++;
        }
        while(j <= h)
        {
            result[k] = arr[j];
            j++;
            k++;
        }

        for(i = l, k = 0; i <= h; i++, k++)
        {
            arr[i] = result[k];
        }
        
        
    }
     
}
