public class Q19_Palindrome 
{
    public static void main(String[] args)
    {
        char[] array = {'m','a','d','a','m'}; 
        System.out.println(isPalindrome(array));
    }
    static boolean isPalindrome(char[] array)
    {
        if(array == null || array.length == 0)
        {
            return false;
        }
        char[] temp = array;
        char[] result = new char[array.length];
        int rightIndex = 0;
        for(int i = array.length-1; i >= 0; i--)
        {
            result[rightIndex] = array[i];
            rightIndex++;
        }
        for(int i = 0 ; i < array.length; i++)
        {
            if(temp[i] != result[i])
            {
                return false;
            }
        }
        return true;
    }
    
}
