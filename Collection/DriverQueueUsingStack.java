import java.util.ArrayDeque;

public class DriverQueueUsingStack 
{
    public static void main(String[] args)
    {
        QueueUsingStack QueStk = new QueueUsingStack ();

        QueStk.enqueue(10);
        QueStk.enqueue(20);
        QueStk.enqueue(30);
        QueStk.enqueue(40);

        System.out.println(QueStk);

    }
    
}
