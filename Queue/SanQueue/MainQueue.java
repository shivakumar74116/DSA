public class MainQueue 
{
    public static void main(String[] args)
    {
        QuesueArray queue = new QuesueArray(5);

        System.out.println("--------");
        System.out.println("Initialy");
        System.out.println("--------");

        queue.display();
        
        System.out.println();

        System.out.println("--------");
        System.out.println("IS Empty");
        System.out.println("--------");


        System.out.println(queue.isEmpty());

        System.out.println();

        System.out.println("--------");
        System.out.println("IS Full");
        System.out.println("--------");


        System.out.println(queue.isFull());

        System.out.println();

        System.out.println("--------");
        System.out.println("Enqueue Operation");
        System.out.println("--------");

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("--------");
        System.out.println("First");
        System.out.println("--------");

        System.out.println(queue.first());

        System.out.println();

        System.out.println("--------");
        System.out.println("Last");
        System.out.println("--------");

        System.out.println(queue.last());

        System.out.println();

        System.out.println("--------");
        System.out.println("Dequeue");
        System.out.println("--------");

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        // System.out.println(queue.dequeue());
        // System.out.println(queue.dequeue());

        System.out.println();

        System.out.println("--------");
        System.out.println("First After Dequeue");
        System.out.println("--------");

        System.out.println(queue.last());

        System.out.println();

        System.out.println("--------");
        System.out.println("Delete Remaing");
        System.out.println("--------");
        System.out.println();
        System.out.println(queue.dequeue());

        System.out.println();

        queue.display();

        System.out.println();
        System.out.println("--------");
        System.out.println("IS Full After dequeue");
        System.out.println("--------");


        System.out.println(queue.isFull());

        System.out.println();

        System.out.println("--------");
        System.out.println("IS Empty After dequeue");
        System.out.println("--------");


        System.out.println(queue.isEmpty());

        System.out.println();




















         

        




    }
    
}
