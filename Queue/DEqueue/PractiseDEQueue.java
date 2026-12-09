public class PractiseDEQueue 
{
    int size; 
    int front;
    int rear;
    int[] deque;

    PractiseDEQueue(int size)
    {
        this.size = size;
        front = -1;
        rear = -1;
        deque = new int[size];
    }

    //Insert From Front
    public void insertFromFront(int value)
    {
        //Overflow
        if((front == 0 && rear == size-1) || front == rear +1)
        {
            System.out.println("Queue is OverFlow");
            return;
        }

        //Empty
        if(front == -1)
        {
            front = rear = 0;
        }

        //circular 
        else if(front == 0)
        {
            front = size -1;
        }
        else
        {
            //move
            front--;
        }

        deque[front] = value;

    }

    //Insert from rear

    public void InsertFromRear(int value)
    {
        //full
        if((front == 0 && rear == size-1) || front == rear+1)
        {
            System.out.println("Deque is OverFull");
            return;
        }

        //Empty
        if(rear == -1)
        {
            front = rear = 0;
        }

        else if(rear == size -1)
        {
            rear = 0;
        }
        else
        {
            rear++;
        }

        deque[rear] = value;


    }

    //delete from front
    public int deleteFromFront()
    {
    
        if(front == -1)
        {
            System.out.println("deque is Empty");
            return -1;
        }

        int value = deque[front];
        if(front == rear)
        {
            front = rear = -1;
        }

        else if(front == size -1)
        {
            front = 0;
        }

        else
        {
            front++;
        }

        return value;


    }

    //delete from rear
    public int deleteFromRear()
    {
        if(rear == -1)
        {
            System.out.println("Dequeu is Empty");
            return -1;
        }

        int value = deque[rear];

        if(rear == front)
        {
            rear = front = -1;
        }
        else if(rear == 0)
        {
            rear = size -1;
        }
        else
        {
            rear--;
        }
        return value;
    }


    
}
