public class Q1_PrintAllValuesInNode 
{
    public static void main(String[]  args)
    {
        Node firstNode = new Node();
        firstNode.data = 100;
        firstNode.next = null;
        
        Node secNode = new Node();
        secNode.data = 200;
        secNode.next = null;

        firstNode.next = secNode;

        Node thirdNode = new Node();
        thirdNode.data = 300;
        thirdNode.next = null;

        secNode.next = thirdNode;

        Node head = firstNode;

        printAllNode(head);
        

    }

    static void printAllNode(Node head)
    {
        while(head != null)
        {
            System.out.println(head.data);
            head = head.next;
        }

    }

    
    
}
