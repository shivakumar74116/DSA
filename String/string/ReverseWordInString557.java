public class ReverseWordInString557 
{
    public static void main(String[] args)
    {
        String s = "Let's take LeetCode contest";
        String result = getreverseWords(s);
        System.out.println(result);

        String result1 = getReverseStringUsingChar(s);
        System.out.println(result1);
    }

    static String getReverseStringUsingChar(String s)
    {
        char[] ch = s.toCharArray();
        char[] result = new char[s.length()];
        int k = 0;


        int start = 0;
        for(int i = 0; i <= ch.length; i++) 
        {
            if(i == ch.length || ch[i] == ' ')
            {
                for(int j = i -1; j >= start; j--)
                {
                    result[k] = ch[j];
                    k++;
                }
                if(i < ch.length)
                {
                    result[k] = ' ';
                    k++;
                }
                start = i+1;
            }
        }
        return new String(result);
    }

    static String getreverseWords(String s)
    {
        String result = "";

        int start = 0;

         for(int i = 0; i <= s.length(); i++)
        {
            if(i == s.length() || s.charAt(i) == ' ')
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