public class SinglyLinkedList 
{
    public static void main(String[] args)
    {
        Node head = null;

        printLinkedList(head);

        head = insertAtStart(10,head);
        printLinkedList(head);

        head = insertAtEnd(20,head);
        printLinkedList(head);

        head = insertAfterKey(20,40,head);
        printLinkedList(head);

        head = insertBeforeKey(40,30,head);
        printLinkedList(head);

        head = deleteAtStart(head);
        printLinkedList(head);  

        head = deleteAtEnd(head);
        printLinkedList(head);

        head = deletekeyNode(30,head);
        printLinkedList(head);

        



    }

    public static void printLinkedList(Node head)
    {
        Node node = head;
        System.out.print("head" + " -> ");
        while(node != null)
        {
            System.out.print(node.data + " -> ");
            node = node.next;
        }
        System.out.println("null");
    }

    public static Node insertAtStart(int value, Node head)
    {
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = null;

        if(head == null)
        {
            return newNode;
        }
        newNode.next = head;
        return newNode;
    }

    public static Node insertAtEnd(int value, Node head)
    {
        Node lastNode = new Node();
        lastNode.data = value;
        lastNode.next = null;

        if(head == null)
        {
            return lastNode;
        }
        if(head.next == null)
        {
            head.next = lastNode;
            return head;
        }
        Node currentNode = head;
        while(currentNode.next != null)
        {
            currentNode = currentNode.next;
        }
        currentNode.next = lastNode;
        return head;
    }

    public static Node insertAfterKey(int key, int value, Node head)
    {
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = null;

        if(head == null)
        {
            return head;
        }
        
        Node keyNode = head;
        while(keyNode != null && keyNode.data != key)
        {
            keyNode = keyNode.next;
        }
        if(keyNode == null)
        {
            return head;
        }
        newNode.next = keyNode.next;
        keyNode.next = newNode;

        return head;
  
    }

    public static Node insertBeforeKey(int key, int value, Node head)
    {
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = null;

        if(head == null)
        {
            return head;
        }
        
        Node keyNode = head;
        Node preNode = null;
        while(keyNode != null && keyNode.data != key)
        {
            preNode = keyNode;
            keyNode = keyNode.next;
            
        }

        if(keyNode == null)
        {
            return head;
        }

        if(preNode == null)
        {
            newNode.next = keyNode;
            return newNode;
        }
        newNode.next = keyNode;
        preNode.next = newNode;

        return head;


    }

    
    public static Node deleteAtStart(Node head)
    {
        if(head == null)
        {
            return head;
        }
        head = head.next;
        return head;
    }



    public static Node deleteAtEnd(Node head)
    {
        if(head == null)
        {
            return head;
        }

        Node currentNode = head;
        while(currentNode.next.next != null)
        {
            currentNode = currentNode.next;
        }
        currentNode.next = null;
        return head;
    }

    public static Node deletekeyNode(int key, Node head)
    {
        if(head == null)
        {
            return head;
        }

        Node preNode = null;
        Node keyNode = head;

        while(keyNode != null && keyNode.data != key)
        {
            preNode = keyNode;
            keyNode = keyNode.next;
        }
        
        if(keyNode == null)
        {
            return head;
        }

        if(preNode == null)
        {
            return head.next;
        }
        preNode.next = keyNode.next;
        return head;
    }



    
    
        
    
    
}
