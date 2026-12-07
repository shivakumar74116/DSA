public class EnqueUsingQue 
{
    public static void main(String[] args)
    {
        int[] arr = {10,20,30,40,50};
        int[] result = getQueue(arr);
        for(int i = 0; i < result.length; i++)
        {
            System.out.println(result[i]);
        }
    }

    public static int[] getQueue(int[] arr)
    {
        int size = arr.length;
        int front = -1;
        int[] queue = new int[size];

        for(int i = 0; i < arr.length; i++)
        {
            front++;
            queue[front] = arr[i];
        }
        return queue;
    }
    
}
