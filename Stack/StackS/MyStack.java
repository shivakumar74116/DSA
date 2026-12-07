public class MyStack 
{
    int top;
    int size;
    int[] stack;

    MyStack(int size)
    {
        top = -1;
        this.size = size;
        stack = new int[size];
    }

    //isEmpty()
    boolean isEmpty()
    {
        return top == -1;
    }

    //isFull
    boolean isFull()
    {
        return top == size -1;
    }

    //push
    void push(int value)
    {
        if(isFull())
        {
            System.out.println("Stack is full");
            return;
        }

        top++;
        stack[top] = value;
        return;
    }

    //pop
    int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        int value = stack[top];
        top--;
        return value;
    }

    //stackTop
    int stackTop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        int value = stack[top];
        return value;
    }

    //peek
    int peek(int position)
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        if(position <= 0 && position > size)
        {
            System.out.println("Invalid Position");
            return -1;
        }

        int index = top - position + 1;
        return stack[index];
    }

    //display
    void dispaly()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return;
        }

        for(int i = top; i >= 0; i--)
        {
            System.out.println(stack[i]);
        }
    }

    
}
