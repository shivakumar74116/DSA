public class Q6_JoinTwoSLL 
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
        System.out.println("Before Joining");
        printSLL(head1,head2);
        System.out.println("After Joining");
        joinTwoNodeS(head1,head2);
        printNodes(head1);

    }

    static void printNodes(Node head1)
    {
        while(head1 != null)
        {
            System.out.print(head1.data + " ");
            head1 = head1.next;
        }
    }

    static void joinTwoNodeS(Node head1, Node head2)
    {
        if(head1 == null || head2 == null)
        {
            return;
        }
        while(head1.next != null)
        {
            head1 = head1.next;
        }
        head1.next = head2;
        return;
    }

    static void printSLL(Node head1, Node head2)
    {
    
        System.out.println("first Node");
        while(head1 != null)
        {
            System.out.print(head1.data + " ");
            head1 = head1.next;
        }
        System.out.println();
        System.out.println();

        System.out.println("Sec Node");
        while(head2 != null)
        {
            System.out.print(head2.data + " ");
            head2 = head2.next;
        }
        System.out.println();
        System.out.println();
    }
  
}
