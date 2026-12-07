public class FibonaciWithoutMemowith
{
    public static void main(String[] args)
    {
        int size = 5;
        System.out.println(fibonaci(size));

        

    }

    public static int fibonaci(int n)
    {
        if(n <= 1)
        {
            return n;
        }

        int left = fibonaci(n-1);
        int right = fibonaci(n-2);
        int result = left + right;
        return result;
    }
    
}
