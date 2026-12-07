public class MyInsertion
{
    public static void main(String[] args)
    {
        int[] arr = {9,2,16,6,13};
        int[] result = getInsert(arr);
        for(int i = 0; i < result.length; i++)
        {
            System.out.print(result[i]+" ");
        }
    }

    static int[] getInsert(int[] arr)
    {
        for(int i = 1; i < arr.length; i++)
        {
            int next = arr[i];
            int pre = i - 1;
            while(pre >= 0 && arr[pre] > next)
            {
                arr[pre+1] = arr[pre];
                pre--;
            }
            arr[pre+1] = next;
        }
        return arr;
    }
    
}