public class CountZerosInNumbers 
{
    public static void main(String[] args)
    {
        int num = 102030;
        int count = 0;

        System.out.println(countZeros(num, count));
    }

    static int countZeros(int num, int count)
    {
        if(num == 0)
        {
            return count;
        }

        int digit = num % 10;
        if(digit == 0)
        {
            count++;
        }

        return countZeros(num / 10,count);
    }
    
}
