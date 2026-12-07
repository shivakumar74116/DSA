public class Q2_NumberOfNode 
{
    public static void main(String[] args)
    {
        Node firstNode = new Node();
        firstNode.data = 10;
        firstNode.next = null;

        Node secNode = new Node();
        secNode.data = 20;
        secNode.next = null;

        Node thirdNode = new Node();
        thirdNode.data = 30;
        thirdNode.next = null;

        firstNode.next = secNode;
        secNode.next = thirdNode;

        Node head = firstNode;

        System.out.println(getCountOfNodes(head));

    }

    static int getCountOfNodes(Node head)
    {
        int count = 0;
        while(head != null)
        {
            count++;
            head = head.next;
        }
        return count;

    }
    
}
