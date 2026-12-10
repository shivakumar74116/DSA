import java.util.*;
public class Stack
{
    ArrayList<Integer> stack = new ArrayList<>();

    private int size = 0;
    Stack(int size)
    {
        this.size = size;
    }

    public void push(int value)
    {
        if(stack.size() == this.size)
        {
            System.out.println("Stack List is full");
            return;
        }

        stack.addLast(value);
    }

    public int pop()
    {
        if(stack.isEmpty())
        {
            System.out.println("Stack List is Empty");
            return -1;
        }

        int value = stack.remove 
    }
    
    




    
}