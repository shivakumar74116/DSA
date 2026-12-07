public class SumOfDigit 
{
    public static void main(String[] args)
    {
        System.out.println(digit(56789));
    }

    static int digit(int num)
    {
        if(num == 0)
        {
            return 0;
        }

        
        return (num % 10) + digit(num / 10);
    }
    
}
