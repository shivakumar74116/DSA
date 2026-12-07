package CircularQueueMy;

public class MyCircularQueue 
{
    int size;
    int front;
    int rear;
    int[] queue;

    MyCircularQueue(int size)
    {
        this.size = size;
        front = -1;
        rear = -1;
        queue = new int[size];
    }

    //isEmpty()
    public boolean isEmpty()
    {
        return front == -1;
    }

    //isFull()
    public boolean isFull()
    {
        return (rear+1)%size == front;
    }

    //enqueue
    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is Full");
            return;
        }

        if(front == -1)
        {
            front = 0;
        }

        rear = (rear+1)%size;
        queue[rear] = value;

    }

    //First
    public int first()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }
        int value = queue[front];
        return value;
    }

    //last
    public int last()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        int value = queue[rear];
        return value;
    }

    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        int value = queue[front];

        if(front == rear)
        {
            front = -1;
            rear = -1;
        }
        else
        {
            front = (front+1)%size;

        }
        return value;
    }

    //dispay()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is EMpty");
            return;
        }

        int i = front;
        do
        {
            System.out.println(queue[i]);
            i = (i+1)%size;
        }
        while(i != (rear+1)%size);
    }

    public static void main(String[] args)
    {
        MyCircularQueue q = new MyCircularQueue(5);

        //enqueue
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        //front
        System.out.println("First:" + q.first());

        //last
        System.out.println("Last:" + q.last());


    }


    
}
