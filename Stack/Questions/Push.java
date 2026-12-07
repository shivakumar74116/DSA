public class Push 
{
    
    
    public static void main(String[] args)
    {
        int[] arr = {10,20,30,40,50};
        
        int[] result = getStack(arr);
        for(int i = result.length-1; i >= 0; i-- )
        {
            System.out.println(result[i]);
        }
    }

    public static int[] getStack(int[] arr)
    {
        int size = arr.length;
        int top = -1;
        int[] stack = new int[size];

        for(int i = 0; i < arr.length; i++)
        {
            top++;
            stack[top] = arr[i];
        }

        top--;

        return stack;
    }
    
}
