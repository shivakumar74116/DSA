// problem : valid Palindrome
// Approach : Reverse String
// class used : String Builder
// Reason : String builder provide reverse().
// Easy to understand
// Good Starting approch
//Time Compl : o(n)
//Space Compl : o(n)
public class Q125IsPalindrome 
{
    public static void main(String[] args)
    {
        // diif inputs to test
        testPalindrome("madam");
        testPalindrome("rececar");
        testPalindrome("hello");
        testPalindrome("A man, a plan, a canal: panama");
        testPalindrome("race a car");
        testPalindrome(" ");

    }
    
    //testing
    static void testPalindrome(String input)
    {
        boolean answer = IsPalindrome(input);
        
        System.out.println("Input:"+input); // print input
        System.out.println("OutPut:"+answer); // result

    }

    //write logic here
    //return trueif palindrome
    public static boolean  IsPalindrome(String input)
    {
        //step 1) convert everything to lowercase
        // bcoz -- A and a shud be treated same
        input = input.toLowerCase(); // madam

        //step 2) keep only lettes and digits // madamjava
        //ignore : space, comma, full stop, colon etc
        String cleaned = "";

        for(int i = 0; i < input.length(); i++)
        {
            char currentCharacter = input.charAt(i);

            if(Character.isLetterOrDigit(currentCharacter)) // character is inbuilt class 
            {
                cleaned = cleaned + currentCharacter;
            }
        }

        //step3) reverse the cleaned String

        StringBuilder builder = new StringBuilder(cleaned);

        String reversed = builder.reverse().toString();
        
        //step 4) compare
        return cleaned.equals(reversed);



    }
}
