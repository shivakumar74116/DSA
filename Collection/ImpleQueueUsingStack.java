import java.util.Deque;
import java.util.ArrayDeque;
public class ImpleQueueUsingStack 
{
    Deque<Integer> addStack = new ArrayDeque<>();
    Deque<Integer> removeStack = new ArrayDeque<>();

    public void enqueue(Integer value)
    {
        addStack.add(value);

    }

    public Integer deQueue()
    {
        
        if(!removeStack.isEmpty())
        {
            return removeStack.pop();
        }

        if(!addStack.isEmpty())
        {
            while(!addStack.isEmpty())
            {
                removeStack.push(addStack.pop());
            }
        }

        if(removeStack.isEmpty() && addStack.isEmpty())
        {
            return -1;
        }

        return removeStack.pop();
   
    }

    public Integer peek()
    {
        if(!removeStack.isEmpty())
        {
            return removeStack.peek();
        }

        if(!addStack.isEmpty())
        {
            while(!addStack.isEmpty())
            {
                removeStack.push(addStack.pop());
            }
        }

        if(removeStack.isEmpty() && addStack.isEmpty())
        {
            return -1;
        }

        return removeStack.peek();

       


    }

    
}
