public class SumOfDigits 
{
    public static void main(String[] args)
    {
        System.out.println(num(1234, 0));
    }

    static int num(int num , int sum)
    {
        if( num == 0)
        {
            return sum;
        }

        int digit = num % 10;
        sum = sum + digit;

        return num(num / 10, sum);
    }
    
}
