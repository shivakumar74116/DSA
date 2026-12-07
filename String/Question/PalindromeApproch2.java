//LeetCode 125
//Approch 2: valid clean String Using String Builder
// Reason : Avoid creating multiplication String object while Cleaning
//Tc : o(n)
// Sc: 
public class PalindromeApproch2 
{
    public static void main(String[] args)
    {
        testPalindrome("madam");
        testPalindrome("Madam");
        testPalindrome("12321");
        testPalindrome("A1@^&124");
        testPalindrome("A man, a plan, a canal: panama");
        testPalindrome("race a car");
        testPalindrome(" ");
    }
    
    //test one input String
    public static void testPalindrome(String input)
    {
        boolean answer = isPalindrome(input);

        System.out.println("Input:"+input);
        System.out.println("OutPut:"+answer);

    }

    //Logic here -- return true if palindrome
    public static boolean isPalindrome(String input)
    {
        //covert to lowerCase
        input = input.toLowerCase();

        //use String builder as it has append() method to avoid crating new String to

        StringBuilder cleaned = new StringBuilder();

        for(int i = 0; i < input.length(); i++)
        {
            char currentCharacter = input.charAt(i);

            if(Character.isLetterOrDigit(currentCharacter))
            {
                cleaned.append(currentCharacter);
            }
        }

        //reverese
        StringBuilder reverseBuilder = new StringBuilder(cleaned);
        reverseBuilder.reverse(); //cleaned is reversed here
        
        //compare
        return cleaned.toString().equals(reverseBuilder.toString());
        
    }
}
