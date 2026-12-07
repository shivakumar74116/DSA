public class Q8_MiddleNode 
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
        
        Node fourNode = new Node();
        fourNode.data = 40;
        fourNode.next = null;

        thirdNode.next = fourNode;

        Node fifthNode = new Node();
        fifthNode.data = 50;
        fifthNode.next = null;

        fourNode.next = fifthNode;

        Node sixthNode = new Node();
        sixthNode.data = 60;
        sixthNode.next = null;

        fifthNode.next = sixthNode;

        Node head1 = firstNode;
    }
    
}
