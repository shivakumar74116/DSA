public class Palindrome 
{
    public static void main(String[] args)
    {
        String s = "A man, a plan, a canal:panama";
        System.out.println(isPalindrome(s));
        
    }

    static boolean isPalindrome(String s)
    {
        
        StringBuilder sb = new StringBuilder(s);

        int left = 0;
        int right = sb.length()-1;
        while(left < right)
        {
            if(sb.charAt(left) != sb.charAt(right))
            {
                return false;
            }

            left++;
            right--;
        }

        return true;



        
        
    }
    
}
