public class palindrome 
{
    public static void main(String[] args)
    {
        String place = "Gadag";
        System.out.println(isPalindrome(place));

        char[] ch = {'G', 'a', 'd', 'a', 'G'};
        System.out.println(isPalindromeChar(ch));
    }

    static boolean isPalindromeChar(char[] ch)
    {
        boolean pali = false;
        int start = 0;
        int end = ch.length-1;
        while(start < end)
        {
            if(ch[start] == ch[end])
            {
                start++;
                end--;

            }
            else
            {
                break;
            }
   
        }
        if(start >= end)
        {
            pali = true;
        }
        return pali;

    }

    static boolean isPalindrome(String place)
    {
        boolean pali = false;
        String temp = place;
        String reverse = "";
        for(int i = place.length()-1; i >= 0; i--)
        {
            reverse = reverse + place.charAt(i); 
        }
        if(temp.equalsIgnoreCase(reverse))
        {
            pali = true;
        }
        return pali;

        
    }
    
}
