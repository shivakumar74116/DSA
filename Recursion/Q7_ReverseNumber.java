public class Q7_ReverseNumber
{
    public static void main(String[] args)
    {
        System.out.println(getReverse(12345, 0));
    }

    static int getReverse(int num, int reverse)
    {
        if (num == 0)
        {
            return reverse;
        }

        return getReverse(num / 10, reverse * 10 + num % 10);
    }
}