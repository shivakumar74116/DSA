public class CountNumber 
{
    public static void main(String[] args)
    {
        System.out.println(getCountOfNumber(12345));
    }

    static int count = 0;
    static int getCountOfNumber(int num)
    {
        
        if(num == 0)
        {
            return count;
        }
        count++;

        
        return getCountOfNumber(num / 10);
    }
    
}
