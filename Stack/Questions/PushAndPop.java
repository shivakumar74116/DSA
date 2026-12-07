public class PushAndPop 
{
    public static void main (String[] args)
    {
        int arr[] = {10,20,30,40,50};
        getStack(arr);
    }

    static void getStack(int[] arr)
    {
        int top = -1;
        int size = arr.length;
        int[] stack = new int[size];

        
        
        //push
        for(int i = 0; i < arr.length; i++)
        {
            if(top == size -1)
            {
                System.out.println("Stack is Full");
                break;
            }
            top++;
            stack[top] = arr[i];
        }

        System.out.println("poped: "+stack[top]);
        top--;

        System.out.println();

        System.out.println("poped: "+stack[top]);
        top--;

        System.out.println();

 
        for(int i = top; i >= 0; i--)
        {
            System.out.println(stack[i]);
            
        }

    }
    
}
