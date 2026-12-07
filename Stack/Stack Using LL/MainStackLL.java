public class MainStackLL 
{
    public static void main(String[] args)
    {
        StackLL stack = new StackLL();

        stack.isEmpty();

        stack.display();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        stack.display();

        stack.peek();

        System.out.println(" look at this posn 1: " + stack.peek(3));
        //System.out.println("posn 1: "+stack.peek());
        //stack.peek(3);
        //stack.peek(4);

        stack.pop();

        System.out.println();

        System.out.println("Top Element: "+stack.peek());

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

        System.out.println();

        System.out.println("Is Empty"+ stack.isEmpty());
        


        
    }
    
}
