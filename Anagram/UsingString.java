public class UsingString 
{
    public static void main(String[] args)
    {
        String str1 = "Listen";
        String str2 = "Silent";
        System.out.println(isAnagrama(str1,str2));
    }

    public static boolean isAnagrama(String str1, String str2)
    {
        if(str1.length() != str2.length())
        {
            return false;
        }
        

        int[] hash = new int[26];

        for(int i = 0; i < str1.length(); i++)
        {
            char ch1 = Character.toLowerCase(str1.charAt(i));
            char ch2 = Character.toLowerCase(str2.charAt(i));

            int k = ch1 - 'a';
            hash[k] = hash[k]+1;

            int l = ch2 - 'a';
            hash[l] = hash[l]-1;
        }

        for(int i = 0; i < 26; i++)
        {
            if(hash[i] != 0)
            {
                return false;
            }

        }
        return true;
    }
    
}
