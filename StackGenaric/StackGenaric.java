public class StackGenaric<T>
{
    int size;
    int top;
    T []stack;

    @SuppressWarnings("unchecked")
    StackGenaric(int size)
    {
        this.size = size; // cuurent size
        top = -1;
        stack = (T[])new Object[size]; //Array created agirudu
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
    void push(T value)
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
    T pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return null;
        }
        T value = stack[top];
        stack[top] = null;
        top--;
        return value;

    }
    
    //stackTop
    T stackTop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return null ;
        }

        return stack[top];
    }

    //peek()
    T peek(int position)
    {
        int index = top - position + 1;

        if(position <= 0 || index < 0 || index > top)
        {
            System.out.println("Invalid Position");
            return null;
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
