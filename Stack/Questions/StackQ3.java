import java.util.*;
public class StackQ3 
{
    
    public static void main(String[] args)
    {

        int size = 5;
        int top = -1;
        int[]stack = new int[size];

        Scanner sc = new Scanner(System.in);

        for(int i = 0; i < size; i++)
        {
            System.out.println("Enter a number");
            int value = sc.nextInt();
            
            top++;
            stack[top] = value;

        }

        //peek && pop
        for(int i = top; i >= 0; i--)
        {
            int value = stack[top];
            System.out.println(value);

            top--;
        }

        sc.close();
        
        
        
    }
    
}
