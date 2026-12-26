import java.util.HashSet;
public class LargestCommonPrefix 
{
    public static void main(String[] args)
    {
        String[] strs = {"flower","flow","flight"};
        longestCommonPrefix(strs);
    }

    public static String longestCommonPrefix(String[] strs)
    {
        
        HashSet<Character> set = new HashSet<>();
        for(int i = 0; i < strs.length; i++)
        {
            for(char ch : strs[i].toCharArray())
            {
                set.add(ch); 
            } 
        }
    }

    
}
