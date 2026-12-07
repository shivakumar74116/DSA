public class Q4_FindDigitInArray 
{
    public static void main(String[] args)
    {
        char[] array = {'p','a','s','s','1'};
        System.out.println(isArrayHaveDigits(array));
    }

    static boolean isArrayHaveDigits(char[] array)
    {
        for(int i = 0; i < array.length; i++)
        {
            if(array[i] >= '0' && array[i] <= '9')
            {
                return true;
                
            }
        }
        return false;
    }
    
}
