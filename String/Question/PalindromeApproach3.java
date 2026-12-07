//LeetCode 125
//Approac 3 : best approach using String and two pointers
//Reason : only traversal is required , no extra objects
//TC : o(n)
//SC : o(1)
public class PalindromeApproach3 
{
    public static void main(String[] args)
    {
        testPalindrome("Madam");
        testPalindrome("");
        testPalindrome("hello");
        testPalindrome("Gadag");
        testPalindrome("123321");
        testPalindrome("A!@##@!a");

    }

    //Test One String here
    public static void testPalindrome(String input)
    {
        boolean answer = isPalindrome(input);

    }

    public static boolean isPalindrome(String input)
    {
        //convert to lowercase
        input = input.toLowerCase();

        //two pointers starts here
        int left = 0;
        int right = input.length()-1;

        while(left < right && !Character.isLetterOrDigit(input.charAt(left)))
        {
             
        }

    }
    
}
