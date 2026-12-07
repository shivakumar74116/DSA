public class PowerOfNumber 
{
    public static void main(String[] args)
    {
        System.out.println(power(2,5));
    }

    static int power(int n, int expo)
    {
        if(expo == 0)
        {
            return 1;
        }
        return n * power(n,expo - 1);

    }
    
    
}
