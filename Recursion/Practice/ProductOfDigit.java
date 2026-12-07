public class ProductOfDigit 
{
    public static void main(String[] args)
    {
        int num = 1234;
        System.out.println(product(num));
    }
    
    static int product(int num)
    {
        if(num == 0)
        {
            return 1;
        }

        return (num % 10) * product(num / 10);

    }
}
