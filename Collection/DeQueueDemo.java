import java.util.Deque;
import java.util.ArrayDeque;

public class DeQueueDemo {

    public static void main(String[] args) {
        DemoDequeue();
    }
 
    public static void DemoDequeue() 
    {

        Deque<Integer> myqueue = new ArrayDeque<>();

        myqueue.push(1);
        System.out.println(myqueue);

        myqueue.offer(2); 
        System.out.println(myqueue);

        //Queue methods return true or false
        myqueue.offerFirst(3);
        System.out.println(myqueue);

        myqueue.offerLast(4);
        System.out.println(myqueue);

        System.out.println(myqueue.poll());
        System.out.println(myqueue.pollFirst());
        System.out.println(myqueue.pollLast());

        //Queue methods but they through the exception
        myqueue.add(5);
        System.out.println(myqueue);

        myqueue.addFirst(6);
        System.out.println(myqueue);

        myqueue.addLast(7);
        System.out.println(myqueue);

        System.out.println(myqueue.removeFirst());
        System.out.println(myqueue.removeLast());

        myqueue.push(10);
        System.out.println(myqueue.pop());
        System.out.println(myqueue.peek());

        



        
    }
}