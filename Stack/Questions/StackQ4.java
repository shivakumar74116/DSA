public class StackQ4 
{
    public static void main(String[] args)
    {
        int size = 5;
        int top = -1;
        int[] stack = new int[size];

        for(int i = 0; i < 3; i++ )
        {
            top++;
            stack[top] = i * 10;
        }

        int[] temp = new int[size];
        int top1 = 0;
        for(int i = top; i >= 0; i--)
        {
            temp[top1] = stack[top];
            top1++;
            top--; 
        }

        top++;
        stack[top] = 50;
        

        for(int i = top1 - 1; i >= 0; i--)
        {
            top++;
            stack[top] = temp[i];
        }

        for(int i = 0; i < size; i++)
        {
            System.out.println(stack[top]);
            top--;
        }
    }
    
}
