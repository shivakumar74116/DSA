public class MyStack {
    private int top = -1;
    private int size;
    private int values[];

    public MyStack(int sizeOfStack)
    {
        this.values = new int[sizeOfStack];
        this.size = sizeOfStack;
    }

    public void push(int value)
    {
        
        if (this.top == this.size-1)
        {
            System.out.println("Stack is full murkha");
            return;
        }

        this.top++;
        this.values[this.top] = value;
    }

    public int peek()
    {
        if (this.top == -1)
        {
            System.out.println("Stack is empty idiot");
            return -1;
        }
        
        return this.values[this.top];
    }

    public int pop()
    {
        if (this.top == -1)
        {
            System.out.println("Stack is empty idiot");
            return -1;
        }

        int index = this.top;
        this.top--;
        return this.values[index];
    }
}
