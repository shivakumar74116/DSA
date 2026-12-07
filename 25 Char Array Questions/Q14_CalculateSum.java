public class Q14_CalculateSum 
{
    public static void main(String[] args)
    {
        char[] array = {'a','3','b','7','2'};
        System.out.println(getSum(array));
    }
    static int getSum(char[] array)
    {
        if(array == null || array.length == 0)
        {
            return -1;
        }
        int sum = 0;
        for(int i = 0; i < array.length; i++)
        {
            if(array[i] >= '0' && array[i] <= '9')
            {
                
                sum = (sum + (array[i] - '0'));
            }
            
        }
        return sum;
    }
    
}
