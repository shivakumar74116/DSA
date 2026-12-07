package Algorithm;

public class Algo1 
{
    static void printLeftToRight(int num[])
    {
        

        for(int i = 0; i<num.length; i++)
        {
            System.out.print(num[i] + "  -> ");
            
        }
        System.out.println();
        System.out.println();

    }
    
    

    static void printRightToLeft(int[] numbers)
    {
        System.out.println("RightToLeft");
        for(int i = numbers.length-1; i>=0; i--)
        {
            System.out.print(numbers[i] + " ->");
        }

        System.out.println();
        System.out.println();
    }

    static void printFromLeftAndRightToCenter(int[] numbers)
    {
        System.out.println("LeftAndRightToCenter");

        int left = 0;
        int Right = numbers.length - 1;
        while(left <= Right)
        {
            System.out.print(numbers[left] + " -> ");
            left++;

            System.out.print(numbers[Right] + " ->  ");
            Right--;
           
         
        }
        System.out.println();
        System.out.println();

    }

    static void printFromCenterToEnd(int[] numbers)
    {
        System.out.println("From Center to Edge");

        int left = 0;
        int right = 0;

        if(numbers.length % 2 == 0)
        {
            right = numbers.length / 2;
            left = numbers.length / 2 - 1;
            
        }
        else
        {
            left = numbers.length / 2;
            right = left;
        }

        while(left >= 0 && right < numbers.length)
        {
            if(right == left)
            {
               System.out.println(numbers[left] + " -> "); 

            }
            else
            {
                System.out.println(numbers[left]+" -> "+ numbers[right]);
            }

            left --;
            right ++;            

        }
        
    }
        

    public static void main(String[] args)
    {
        int numberss[] = {1,2,3,4,5,6};

        //printLeftToRight(numbers);
        //printRightToLeft(numbers);
        //printFromLeftAndRightToCenter(numbers);
        printFromCenterToEnd(numbers );
    }
    
}
