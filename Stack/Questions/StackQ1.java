public class StackQ1
{
    
    public static void main(String[] args)
    {
        StackQ1 st = new StackQ1(10);

        for(int i = 1; i <= 10; i++)
        {
            st.push(i);
        }

        System.out.println();
        while(!st.isEmpty())
        {
            System.out.println(st.pop());
        }
        
    }

    int top;
    int size;
    int[] stack;

    StackQ1(int size)
    {
        this.size = size;
        stack = new int[size];
        top = -1;
    }

    void push(int value)
    {
        if(isFull())
        {
            System.out.print("Stack is full");
            return;
        }

        top++;
        stack[top] = value;
        System.out.println("push Elements:"+value);

    }

    int pop()
    {
        if(isEmpty())
        {
            System.out.print("Stack is Empty");
            return -1;
        }

        int value = stack[top];
        top--;

        return value;
    }

    boolean isEmpty()
    {
        return top == -1;
    }

    boolean isFull()
    {
        return top == size - 1;
    }

    





}