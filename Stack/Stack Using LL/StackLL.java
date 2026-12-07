class Node 
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        next = null;
    } 
    
}

public class StackLL
{
    Node top;

    StackLL()
    {
        top = null; // no node is created
    }
 
    //push()
    public void push(int value)
    {
        Node newNode = new Node(value); //created a Node taht shud be inserted

        newNode.next = top; // its holding head address

        top = newNode; //head is now pointing to new node head - 40 - 30 - 20 - 10

        System.out.println(value+" pused");

    }

    //pop()
    public int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;

        }

        int value = top.data;

        top = top.next;

        return value; //temporarily v had stord value in value 
    }

    //peek(top element)
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        return top.data; //30 is here because 40 was deleted
    }

    //peek at Position
    // posn statrt from 1 (top == position 1)
    public int  peek(int position)
    {
        if(position <= 0)
        {
            System.out.println("Invalid Position");
            return -1;
        }

        Node temp = top;

        int count = 1;

        while(temp != null && count < position)
        {
            temp = temp.next;
            count++;
        }

        if(temp == null)
        {
            System.out.println("Position does not exit");
            return -1;

        }

        return temp.data; 
    }

    //isEmpty()
    public boolean isEmpty()
    {
        return top == null;
    }

    //Display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is EMpty");
            return;
        }

        System.out.println("Top");
        Node temp = top;
        while(temp != null)
        {
            System.out.println(temp.data);
            System.out.println("-------");
            temp = temp.next; 
        }
    }
}
