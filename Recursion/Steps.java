public class Steps 
{
    public static void main(String[] args)
    {
        int step = 3;
        System.out.println(getWays(step));

    }

    public static int getWays(int n)
    {
        if(n <= 1)
        {
            return 1; 
        }
        int first = getWays(n -1);
         int sec = getWays(n - 2);
        int result = first + sec;
        return result;

    }
    
}
