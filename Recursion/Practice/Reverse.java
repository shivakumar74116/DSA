public class Reverse 
{
    public static void main(String[] args)
    {
        System.out.println(rev(12345,0));
    }

    
    
    static int rev(int n,int reverse)
    {
        if(n == 0)
        {
            return reverse; 
        }

        int digit = n % 10;
        reverse = reverse * 10 + digit;

        return rev(n / 10,reverse);

    }
    
}
