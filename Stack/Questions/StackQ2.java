import java.util.*;
public class StackQ2 
{
    public static void main(String[] args)
    {

        int size = 5;
        int top = -1;
        int[] stack = new int[size];

        //push
        Scanner sc = new Scanner(System.in);
        
        for(int i = 0; i < size; i++)
        {
            System.out.println("Enter a number");
            int value = sc.nextInt();

            if(top == size -1)
            {
                System.out.println("Stack is full");

            }
            top++;
            stack[top] = value;
        }

        for(int i = top; i >= 0; i--)
        {
            System.out.println(stack[i]);

        }
        sc.close();


        
    }
    
}
