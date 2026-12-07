public class CountEvenNumbers 
{
    public static void main(String[] args)
    {
        int num = 123456;
        int count = 0;

        System.out.println(getCountOfEvenDigits(num, count));
        
    }

    static int getCountOfEvenDigits(int num, int count)
    {
        if(num == 0)
        {
            return count;
        }

        int digit = num % 10;
        if(digit % 2 == 0)
        {
            count++;
        }

        return getCountOfEvenDigits(num/10,count);
    }
    
}
