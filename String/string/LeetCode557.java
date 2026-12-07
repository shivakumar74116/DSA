public class LeetCode557 
{
    public static void main(String[] args)
    {
        String s = "Let's take Leetcode Contest";
        String result = getReverseStringWithEachWorld(s);
        System.out.println(result);
    }

    static String getReverseStringWithEachWorld(String s)
    {
        String result = "";

        int start  = 0;
        for(int i = 0; i <= s.length(); i++)
        {
            if(i == s.length() || s.charAt(i) == ' ' )
            {
                for(int j = i - 1; j >= start; j--)
                {
                    result = result + s.charAt(j);

                }

                if(i < s.length())
                {
                    result = result + " ";
                }
                start = i + 1;
            }
        }
        return result;
    }
    
}
