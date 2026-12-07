package Algorithm;

public class All3Algo 
{
    static void printFromLeftToRight(int arr[])
    {
        System.out.println("Left TO Right");

        
        for(int i = 0; i < arr.length; i++)
        {
            if(i == arr.length-1)
            {
                System.out.println(arr[i]);

            }
            else
            {
                System.out.print(arr[i] + " -> ");
            }
            
        }
        System.out.println();
        System.out.println();

    }


    static void printFromRightToLeft(int arr[])
    {
        System.out.println("Right To Left");

        for(int i = arr.length - 1; i >= 0 ; i--)
        {
            System.out.print(arr[i] + " -> ");
        }
    }

    static void printFromLeftAndRightToCenter(int arr[])
    {
        System.out.println("From Left And Right To Center");
        int left = 0;
        int Right = arr.length-1;

        while(left <=  Right)
        {
            System.out.println(arr[left] + " -> "+ arr[Right]);
            left++;
            Right--;
        }


        System.out.println();
        System.out.println();

    }

    static void printFromCenterToLeftAndRight(int arr[])
    {
        int Left = 0;
        int Right = 0;

        if(arr.length % 2 == 0)
        {
            Right = arr.length / 2;
            Left = arr.length / 2 - 1;

        }
        else
        {
            Right = arr.length / 2;
            Left = Right;
        }

        while(Left >= 0 && Right < arr.length)
        {
            System.out.println(arr[Left] + " -> " + arr[Right]);
            Left--;
            Right++;
            
        }


    }


    public static void main(String[] args)
    {
        int arr[] = {10,20,30,40,50,60,70,80,90,100};

       // printFromLeftToRight(arr);
       // printFromRightToLeft(arr);
       // printFromLeftAndRightToCenter(arr);
        printFromCenterToLeftAndRight(arr);
    }

    
}
