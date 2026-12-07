public class CharArraySmallLeter
{
    public static void main(String[] args)
    {
        char[] s1 = {'a','p','p','l','e'};
        char[] s2 = {'p','a','l','p','s'};
        System.out.println(isAnagram(s1,s2));
    }

    public static boolean isAnagram(char[]s1, char[]s2)
    {
        int[] hash = new int[26];

        if(s1.length != s2.length)
        {
            return false;
        }

        for(int i = 0; i < s1.length; i++)
        {
            int k = s1[i] - 'a';
            hash[k] = hash[k] + 1;

        }

        for(int j = 0; j < s2.length; j++)
        {
            int k = s2[j] - 'a';
            hash[k] = hash[k] - 1;

        }

        for(int l = 0; l < hash.length; l++)
        {
            if(hash[l] != 0)
            {
                return false;
            }
        }
        return true;

        
    }
}