public class PrintDigit 
{
    public static void main(String[] args)
    {
        printDigtsUsingAscii();
    }

    static void printDigtsUsingAscii()
    {
        for(int i = 0; i < 10; i++)
        {
            System.out.println((int)(i + '0'));
        }
    }
    
}
