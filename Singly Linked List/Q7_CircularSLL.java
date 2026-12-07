public class Q7_CircularSLL 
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
        Node head1 = firstNode;

        Node fourNode = new Node();
        fourNode.data = 40;
        fourNode.next = null;

        Node fifthNode = new Node();
        fifthNode.data = 50;
        fifthNode.next = null;

        fourNode.next = fifthNode;

        Node sixthNode = new Node();
        sixthNode.data = 60;
        sixthNode.next = null;

        fifthNode.next = sixthNode;
        Node head2 = fourNode;

        System.out.println("Before Join");
        System.out.println();
        printSLL(head1, head2);
        System.out.println("After Join");
        joinSLLInCircular(head1,head2);
        printCircularSLL(head1);

    }

    static void printCircularSLL(Node head1)
    {
        if(head1 == null)
        {
            return;
        }

        Node temp =  head1;
        int count = 0;
        do
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
            if(temp == head1)
            {
                count++;
            }
        }
        while(count < 2); 
        
    }
    static void joinSLLInCircular(Node head1, Node head2)
    {
        Node first = head1;
        while(head1.next != null)
        {
            head1 = head1.next;
        }
        head1.next = head2;
        
        while(head2.next != null)
        {
            head2 = head2.next;
        }
        head2.next = first;
        
    }

    static void printSLL(Node head1, Node head2)
    {
        System.out.println("head1 Nodes");
        while(head1 != null)
        {
            System.out.print(head1.data + " ");
            head1 = head1.next;
        }
        System.out.println();
        System.out.println();

        System.out.println("head2 Nodes");
        while(head2 != null)
        {
            System.out.print(head2.data + " ");
            head2 = head2.next;
        }
        System.out.println();

    }
    
}
