public class Q4_SumOfEvenNum 
{
    public static void main(String[] args)
    {
        Node firstNode = new Node();
        firstNode.data = 10;
        firstNode.next = null;

        Node secNode  = new Node();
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

        Node head = firstNode;

        System.out.println(getSumOfEvenNumber(head));
    }

    static int getSumOfEvenNumber(Node head)
    {
        int sum = 0;
        int Index = 1;
        while(head != null)
        {
            if( Index % 2 == 0)
            {
                sum = sum + head.data;
            }
            Index++;
            head = head.next;
        }
        return sum;
    }
    
}
