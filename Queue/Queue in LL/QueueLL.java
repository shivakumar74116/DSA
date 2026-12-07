//Queue using linked list
// Insertion : Rear
// Deletion : Front
// FIFO(First in first out)
// Time Complexity :
// Enqueue : O(1)
// Dequeue : O(1)
// Peek : O(1)
// Display : O(n)
// IsEmpty : O(1)
//Space Complexity : One node uses O(1) space therefore total space used is O(n)

public class QueueLL 
{
    // Initially queue has no node
    // Hence, front == null, rear == null
    //front points to 1st node
    //rear points to last node
    Node front; //null -- java
    Node rear; //null

    QueueLL()
    {
        front = null;
        rear = null;
    }

    public boolean isEmpty()
    {
        return front == null;
    }

    //enqueue()
    public void enqueue(int value)
    {
        // Step 1: Create new node 
        Node newNode = new Node(value);

        // Step 2: Check if queue is empty
        if(isEmpty())
        {
            front = newNode;
            rear = newNode;
        }
        else
        {
            // Step 3: Connect new node to rear
            rear.next = newNode;

            // Step 4: Update rear
            rear = newNode;
        }
    }

    //dequeue
    public int dequeue()
    {
        //isEmpty
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        //store delete value
        int value = front.data;

        //move front
        front = front.next;

        //if queue become empty, rear also should become null
        if(front == null)
        {
            rear = null;
        }

        //return deleted value
        return value;

        
    }

    //peek() / front()
    public int front()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return front.data;
    }

    //display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }

        Node temp = front;

        while(temp != null)
        {
            System.out.println(temp.data);

            if(temp.next != null)
            {
                System.out.println("-->");
            }
            temp = temp.next;
        }

        System.out.println();
    }
    
    
}
