public class Q16_MobileNumberCheck 
{

    public static void main(String[] args)
    {
        char[] num = {'9','8','4','5','0','1','2','3','4','5'};
        System.out.println(isValidMobileNumber(num));
    }
    static boolean isValidMobileNumber(char[] num)
    {
        if(num == null || num.length == 0)
        {
            return false;
        }
        if(num.length != 10)
        {
            return false;
        }
        else
        {
            int count = 0;
            for(int i = 0; i < num.length; i++)
            {
                
                if(num[i] >= '0' && num[i] <= '9')
                {
                    count++;
                }
                
                
            }
            if(count == 10)
            {
                return true;
            }
            return false;
        }
    }
    
}
