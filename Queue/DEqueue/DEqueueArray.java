public class DEqueueArray
{
    //step 1: declare variables -- buleprint

    int front;
    int rear;
    int size;
    int[] deque; //many things

    //step 2 : constructor
    public DEqueueArray(int size)
    {
        this.size = size;
        deque = new int[size];
        //Intially queue is empty
        front = -1;
        rear = -1;
        
    }

    //Insert from front
    public void insertFront(int value)
    {
        //step 1: check overflow

        if((front == 0 && rear == size -1) || front == rear +1)
        {
            System.out.println("DEque Overflow");
            return;
        }

        //step 2: empty Deque
        if(front == -1)
        {
            front = rear = 0;
        }

        //step 3: circular movement
        else if(front == 0)
        {
            front = size -1;
        }

        //step 4: Move front backWard
        else
        {
            front--;
        }

        //step 5: insert element
        deque[front] = value;

    }

    //Insert from rear
    public void insertRear(int value)
    {
        //step 1: overflow check
        if((front == 0 && rear == size -1) || (front == rear -1))
        {
            System.out.println()
        }

        //step 2: empty Deque
        if(front == -1)
        {
            front = rear = 0;
        }


    }

    //delete from front
    public int deleteFront()
    {
        //step 1 : underflow
        if(front == -1)
        {
            System.out.println("Deue underflow");
            
        }
    }
}