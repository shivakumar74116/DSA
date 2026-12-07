public class Q3_CountFunCall 
{
    public static void main(String[] args)
    {
        System.out.println(countCall(5));
    }

    static int count = 0;
    static int countCall(int n)
    {
        count++;

        if( n == 0)
        {
            return count;
        }
        return countCall(n - 1);

    }
    
}
