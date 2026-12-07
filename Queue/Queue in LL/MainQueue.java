public class MainQueue 
{
    //Drive Pgm

    public static void main(String[] args)
    {
        QueueLL q = new QueueLL();

        System.out.println("--------");
        System.out.println("Initailly");
        System.out.println("--------");

        q.display();

        System.out.println();

        System.out.println("Is empty: "+q.isEmpty());

        System.out.println("--------");
        System.out.println("Enqueue");
        System.out.println("--------");

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(40);

        System.out.println();

        System.out.println("Is empty: "+q.front());






        

    }
    
}
