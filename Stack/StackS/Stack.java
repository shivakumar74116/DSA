public class Stack
{
    int size;
    int top;
    int []stack;

    Stack(int size)
    {
        this.size = size; // cuurent size
        top = -1;
        stack = new int[size]; //Array created agirudu
    }

    //isEmpty()
    boolean isEmpty()
    {
        return top == -1;
    }

    //full
    boolean isFull()
    {
        return top == size - 1;
    }

    //push
    void push(int value)
    {
        if(isFull())
        {
            System.out.println("Stack Overflow");
            return;
        }

        top++;
        stack[top] = value;

        System.out.println(value + "Insert into Stack");
    }

    //pop()
    int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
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

        return stack[top];
    }

    //peek()
    int peek(int position)
    {
        int index = top-position+1;

        if(index < 0 || index > top)
        {
            System.out.println("Invalid Position");
            return -1;
        }

        return stack[index];
    }

    //display()
    void display()
    {
        if(isEmpty())
        {
            System.out.println("Stak is Empty");
            return;
        }
        System.out.println("\nStack is elements");

        for(int i = top; i >= 0; i--)
        {
            System.out.println(stack[i]);
        }
    }
}