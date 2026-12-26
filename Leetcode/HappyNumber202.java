public class HappyNumber202 
{
    public static void main(String[] args)
    {
        int num = 19;
        isHappy(num);
    }

    public static boolean isHappy(int n)
    {
        
        while(n > 0)
        {
            int digit = n % 10;
            
            n = n / 10;
        }
    }
    
}
