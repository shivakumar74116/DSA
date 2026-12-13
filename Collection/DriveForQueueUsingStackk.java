public class DriveForQueueUsingStackk 
{
    public static void main(String[] args)
    {
        QueueUsingStackk que = new QueueUsingStackk();
        que.push(10);
        que.push(20);
        que.push(30);

        System.out.println(que.pop());
        System.out.println(que.peek());
    }
    
}
