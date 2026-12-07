public class Q5_DifferenceBWEvenAndOdd 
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

        Node head = firstNode;

        System.out.println(getDiffBetweenEvenAndOddNode(head));
    }

    static int getDiffBetweenEvenAndOddNode(Node head)
    {
        int evenSum = 0;
        int oddSum = 0;

        int index = 1;
        while(head != null)
        {
            if(index % 2 == 0)
            {
                evenSum = evenSum + head.data;
                index++;
            }
            else
            {
                oddSum = oddSum + head.data;
                index++;
            }
            head = head.next;
        }
        
        return Math.abs(evenSum - oddSum);
    }
    
}
