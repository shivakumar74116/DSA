
public class DEQueueArrayMy
{
    int front;
    int rear;
    int size;
    int[] deque;

    // Constructor
    public DEQueueArrayMy(int size)
    {
        this.size = size;
        deque = new int[size];

        front = -1;
        rear = -1;
    }

    // 1. Insert from Front
    public void insertFront(int value)
    {
        // Overflow check
        if((front == 0 && rear == size - 1) || front == rear + 1)
        {
            System.out.println("Deque Overflow");
            return;
        }

        // Empty Deque
        if(front == -1)
        {
            front = rear = 0;
        }
        else
        {
            front = (front - 1 + size) % size;
        }

        deque[front] = value;
    }

    // 2. Insert from Rear
    public void insertRear(int value)
    {
        // Overflow check
        if((front == 0 && rear == size - 1) || front == rear + 1)
        {
            System.out.println("Deque Overflow");
            return;
        }

        // Empty Deque
        if(front == -1)
        {
            front = rear = 0;
        }
        else
        {
            rear = (rear + 1) % size;
        }

        deque[rear] = value;
    }

    // 3. Delete from Front
    public int deleteFront()
    {
        // Underflow check
        if(front == -1)
        {
            System.out.println("Deque Underflow");
            return -1;
        }

        int deleted = deque[front];

        // Only one element
        if(front == rear)
        {
            front = rear = -1;
        }
        else
        {
            front = (front + 1) % size;
        }

        return deleted;
    }

    // 4. Delete from Rear
    public int deleteRear()
    {
        // Underflow check
        if(front == -1)
        {
            System.out.println("Deque Underflow");
            return -1;
        }

        int deleted = deque[rear];

        // Only one element
        if(front == rear)
        {
            front = rear = -1;
        }
        else
        {
            rear = (rear - 1 + size) % size;
        }

        return deleted;
    }
}

    

