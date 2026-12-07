public class ReverseString344 
{
    public static void main(String[] args)
    {
        String[] s = {"h","e","l","l","o"};
        String[] result = reverseString(s);
        for(int i = 0; i < result.length; i++)
        {
            System.out.println(result[i]);
        }
    }

    static String[] reverseString(String[] s)
    {
        String[] result = new String[s.length];
        int k = 0;

        for(int i = s.length-1; i >= 0; i--)
        {
            result[k] = s[i];
            k++;
        }
        return result;
        
    }
    
}
