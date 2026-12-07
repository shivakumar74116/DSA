public class MainStack 
{
    public static void main(String[] args)
    {
        MyStack myStack = new MyStack();

        myStack.push(10);
        myStack.push(20);
        myStack.push(30);
        myStack.push(40);
        myStack.push(50);
        myStack.push(60);

        System.out.println("Top:"+myStack.peek());

        System.out.println("Position 2:"+myStack.peek(2));

        System.out.println(myStack.pop());
        System.out.println(myStack.pop());
        
        System.out.println("Top:"+myStack.peek());

        myStack.display();

        
    }
    
}
