import java.util.*;
public class QueueUsingStackk 
{

    ArrayList<Integer> addStack = new ArrayList<Integer>();
    ArrayList<Integer> removeStack = new ArrayList<Integer>();



    public void push(int value)
    {
        
        addStack.add(value);
    }

    public Integer  pop()
    {
        if(removeStack.isEmpty() && addStack.isEmpty())
        {
            System.out.println("Bith are Empty");
            return -1;
        }

        if(removeStack.isEmpty())
        {
            if(!addStack.isEmpty())
            {
                for(int ele : addStack)
                {
                    removeStack.add(ele);
                }
            }
        }

        if(!removeStack.isEmpty())
        {
            return removeStack.removeFirst();
        }
        return -1;


    }

    public Integer peek()
    {
        if(removeStack.isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return removeStack.getFirst();
    }

    
    
}
