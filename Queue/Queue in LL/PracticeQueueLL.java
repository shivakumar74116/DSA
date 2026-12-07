public class PracticeQueueLL 
{
    Node front;
    Node rear;

    PracticeQueueLL()
    {
        this.front = null;
        this.rear = null;
    }

    //isEmpty()
    public boolean isEmpty()
    {
        return front == null;
    }

    //enqueue

    public void enqueue(int value)
    {
        Node newNode = new Node(value);

        if(isEmpty())
        {
            front = newNode;
            rear = newNode;

        }
        else
        {
            rear.next = newNode;
            rear = newNode;
        }
        
        System.out.println(value + "Inserted");

    }

    //dequeue

    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        int value = front.data;
        front = front.next;

        if(front == null)
        {
            rear = null;
        }
        return value;
    }

    //front
    public int front()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return front.data;
    }

    //rear
    public int rear()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return rear.data;
    }

    //display

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is EMpty");
            return;
        }

        Node temp = front;

        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }


    
}
