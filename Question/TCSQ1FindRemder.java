public class TCSQ1FindRemder 
{
    public static void main(String[] args)
    {
        String num = "12345";
        int k = 10;
        System.out.println(getRemainder(num,k));
    }

    static int getRemainder(String num,int k)
    {
        int remainder = 0;
        for(int i = 0; i < num.length(); i++)
        {
            int digit = num.charAt(i) - '0';
            remainder = (remainder * 10 + digit)%k;
        
        }
        return remainder;
        
    }
    
}
