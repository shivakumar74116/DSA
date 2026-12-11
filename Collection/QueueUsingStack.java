import java.util.*;
public class QueueUsingStack 
{
    ArrayDeque<Integer> addStack = new ArrayDeque<>();

    ArrayDeque<Integer> removeStack = new ArrayDeque<>();

    

    public void enqueue(Integer data)
    {

        addStack.push(data);
        
    }

    public Integer dequeue()
    {
        if(addStack.isEmpty() && removeStack.isEmpty())
        {
            return null;
        }

        if(removeStack.isEmpty())
        {
            if(!addStack.isEmpty())
            {
                removeStack.push(addStack.pop());
            }
        }

        if(removeStack.isEmpty())
        {
            return null;
        }

        return removeStack.pop();
        


    }

    public Integer peek()
    {
        

        if(removeStack.isEmpty())
        {
            return null;
        }
        else
        {
            return removeStack.peek();
        }

        

    }

    //display
    
}
