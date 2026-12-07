package Array;
public class MyArray
{
    int length;
    int[] array;
    int rightIndex;

    public MyArray()
    {
        length = 5;
        array = new int[length];
        rightIndex = 0;

    }

    public void insertAtStart(int value)
    {
        if(rightIndex == length)
        {
            System.out.println("array is full");
            return;
        }
        for(int i = rightIndex-1; i >= 0; i--)
        {
            array[i+1] = array[i];
        }
        array[0] = value;
        rightIndex++;
    }

    public void insertAtEnd(int value)
    {
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return;
        }
        array[rightIndex] = value;
        rightIndex++;
    }

    public void insertAtAnyPosition(int position, int value)
    {
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return;

        }

        if(position < 0 || position > rightIndex)
        {
            System.out.println("Invalid Position");
            return;
        }

        for(int i = rightIndex - 1; i >= position; i--)
        {
            array[i+1] = array[i];
        }
        array[position] = value;
        rightIndex++;
    }

    public void deleteFromStart()
    {
        if(rightIndex == 0)
        {
            System.out.println("Array is empty");
            return;
        }
        for(int i = 0; i < rightIndex - 1; i++)
        {
            array[i] = array[i+1];
        }
        rightIndex--;
        array[rightIndex] = 0;
    }

    public void deleteFromEnd()
    {
        if(rightIndex == 0)
        {
            System.out.println("Array is empty");
            return;

        }
        array[rightIndex -1 ] = 0;
        rightIndex--;
    }

    public void deleteFromPosition(int position)
    {
        if(rightIndex == 0)
        {
            System.out.println("Array is empty");
            return;

        }
        for(int i = position; i < rightIndex - 1; i++)
        {
            array[i] = array[i+1];
        }
        rightIndex--;
        array[rightIndex] = 0;
        
        
    }

    public  void printArray()
    {
        System.out.println("index \t value");
        for(int i = 0; i < rightIndex; i++)
        {
            System.out.println(i + "\t" +array[i]);
        }
        System.out.println();
    }
 
}
