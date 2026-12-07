public class MainCircularQueue 
{
    public static void main(String[] args) 
    {
        CircularQueue q = new CircularQueue(7);

        System.out.println("Initially");

        q.display();

        System.out.println("\nEnque Ops");

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60);

        System.err.println("\nCurrent Queue Elements");
        q.display();

        System.out.println("\nFront Element : " + q.front());

        System.out.println("\nTrying to insert 70");
        q.enqueue(70); 

        System.out.println("Delete : " + q.dequeue()); // 10
        System.out.println("Delete : " + q.dequeue()); // 20
        // current queue - 30 40 50 60 

        System.out.println("\nQueue Elements After Deletion of 10 and 20");
        q.display();

        System.out.println("Front Element Now : " + q.front()); // 30

        System.out.println("\nTrying to insert 70 and 80");

        q.enqueue(70);
        q.enqueue(80);

        System.out.println("Noe the Quque elements are : ");
        q.display();

        System.out.println("Front element : " + q.front()); // 30





    }
}
