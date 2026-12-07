public class QuesueArray
{
    int size;
    int front;
    int rear;
    int[] queue;

    QuesueArray(int size)
    {
        this.size = size;
        front = -1;
        rear = -1;
        queue = new int[size];
    }

    //Enque()
    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is Full");
            return;
        }
        rear++;
        queue[rear] = value;

        System.out.println(value + "Inserted");

    }

    //dequeue
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        front++;
        int value = queue[front];
        return value;
    }

    public boolean isEmpty()
    {
        return front == rear;
    } 

    //isFull()
    public boolean isFull()
    {
        return rear == size -1;
    }

    //first()
    public int first()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return queue[front+1];
    }

    //last()
    public int last()
    {
        if(isEmpty())
        {
            System.out.println("Queue is EMpty");
            return -1;
        }

        return queue[rear];
    }

    //display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }

        for(int i = front+1; i <= rear; i++)
        {
            System.out.print(queue[i]);
            System.out.print("|");
        }
    }


}