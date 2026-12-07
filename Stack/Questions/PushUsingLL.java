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

public class PushUsingLL 
{
    
    public static void main(String[] args)
    {
        int[] arr = {10,20,30,40,50};
        Node result = getStack(arr);

        while(result != null)
        {
            System.out.println(result.data);
            result = result.next;
        }
    }

    public static Node getStack(int[] arr)
    {
        Node top = null;

        for(int i = 0; i < arr.length; i++)
        {
            Node newNode = new Node(arr[i]);

            newNode.next = top;
            top = newNode;
        }

        return top;

        
    }
    
}
