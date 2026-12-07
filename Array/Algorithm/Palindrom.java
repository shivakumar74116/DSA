package Algorithm;

public class Palindrom 
{
    static void getPali(int arr[])
    {
        int Left = 0;
        int Right = arr.length - 1;

        while(Left >= 0 && Right < arr.length)
        {
            if(Left == Right)
        {
            System.out.println("pali");
        }
        else
        {
            System.out.println("not Pali");
        }
            Left++;
            Right--;

            
        }

        


    }
    public static void main(String[] args)
    {
        int arr[] = {1, 2, 3, 2, 1};

        getPali(arr);
    }
    
}
