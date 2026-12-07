class Node
{
    int data;
    Node next;
    Node(int value)
    {
        data = value;
        next = null;
    }
}
public class MyStack 
{
    Node top;
    MyStack()
    {
        top = null;
    }
    
    //push
    public void push(int value)
    {
        Node newNode = new Node(value);

        newNode.next = top;

        top = newNode;

        System.out.println("Pushed Values:"+value);
    }

    boolean isEmpty()
    {
        return top == null;
    }

    int peek()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return-1;
        }

        return top.data;
    }

    int peek(int position)
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        if(position <= 0)
        {
            System.out.println("Invalid Position");
            return -1;
        }

        int count = 1;
        Node temp = top;
        while(temp != null && count < position)
        {
            temp = temp.next;
            count++;
        }

        if(temp == null)
        {
            System.out.println("Not find");
            return -1;
        }

        return temp.data;
    }

    int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        int value = top.data;
        top = top.next;
        return value;

    }

    void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return;
        }
        Node temp = top;
        while(temp != null)
        {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    




    
}
