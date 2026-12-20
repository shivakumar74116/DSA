import java.util.HashSet;
public class ValidAnagram 
{
    public static void main(String[] args)
    {
        String s = "anagram";
        String t = "nagaram";
        System.out.println(isAnagram(s,t));

    }

    public static boolean isAnagram(String s, String t)
    {
        if(s.length() != t.length())
        {
            return false;
        }

        HashSet<Character> set = new HashSet<>();
        
        for(char ch : s.toCharArray())
        {
            set.add(ch);
        }

        for(char ch1 : t.toCharArray())
        {
            if(set.contains(ch1))
                {
                    set.remove(ch1);
                }
        }

        if(set.size() == 0)
        {
            return true;
        }
        return false;

        
    }
    
}
