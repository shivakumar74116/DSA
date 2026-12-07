public class Q3_Sum 
{
    public static void main(String[] args)
    {
        Node firstNode = new Node();
        firstNode.data = 10;
        firstNode.next = null;

        Node secNode = new Node();
        secNode.data = 20;
        secNode.next = null;

        firstNode.next = secNode;

        Node thirdNode = new Node();
        thirdNode.data = 30;
        thirdNode.next = null;

        secNode.next = thirdNode;

        Node fourthNode = new Node();
        fourthNode.data = 40;
        fourthNode.next = null;

        thirdNode.next = fourthNode;

        Node head = firstNode;

        System.out.println(getSumOfNodes(head));


    }
    
    static int getSumOfNodes(Node head)
    {
        int sum = 0;
        while(head != null)
        {
            sum = sum + head.data;
            head = head.next;
        }
        return sum;

    }
}
