public class PlusOne 
{
    public static void main(String[] args)
    {
        int[] digits = {1,2,3};

        int[] result = plusOne(digits);
        for(int i = 0; i < result.length; i++)
        {
            System.out.print(result[i]+" ");
        }
        
    }

    public static int[] plusOne(int[] digit)
    {
        for(int i = digit.length-1; i >= 0; i--)
        {
            if(digit[i] < 9)
            {
                digit[i] += 1;
                return digit;
            }

            digit[i] = 0;
        }

        int[] result = new int[digit.length+1];
        result[0] = 1;

        return result;

       

        
        
        

        

        
        
    }
    
}
