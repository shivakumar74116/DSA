public class palindrome 
{
    public static void main(String[] args)
    {
        int num = 121;
        int temp = num;
        int reverse = 0;
        int result = pali(num,reverse);
        if(result == temp)
        {
            System.out.println(true);
        }
        else
        {
            System.out.println(false);
        }

    }

    static int pali(int num,int reverse)
    {
        if(num == 0)
        {
            return reverse;
        }

        int digit = num % 10;
        reverse = reverse * 10 + digit;

        return pali(num / 10, reverse);



    }
    
}
