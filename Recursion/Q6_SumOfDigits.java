public class Q6_SumOfDigits 
{
    public static void main(String[] args)
    {
        System.out.println(getSumOfDigits(121));
        
    }

    

    static int getSumOfDigits(int num)
    {
        if(num == 0)
        {
            return 0;
        }

        return (num % 10) + getSumOfDigits(num/10);

    
    }
    
}
