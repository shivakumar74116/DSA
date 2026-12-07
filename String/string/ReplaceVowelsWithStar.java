public class ReplaceVowelsWithStar 
{
    public static void main(String[] args)
    {
        String name = "AEIShivu";
        //PrintStringRepalceWithStar(name);

        String result = getStringRepalceWithStarreturn(name);
        System.out.println(result);

        char[] ch = {'A', 'E', 'I', 'S', 'h', 'i', 'v', 'z'};
        char[] result1 = getCharArrayReplceWithVowels(ch);
        System.out.println(result1);

        //Inplace String Not becuase it is immutable
        // we can do like first convert String to char array then make in place next return ananimous String

        String lang = "Programming";
        System.out.println(getStringReplaceWithVowelsInplace(lang));


    }

    static String getStringReplaceWithVowelsInplace(String lang) 
    {
        char[] ch = lang.toCharArray();
        for(int i = 0; i < ch.length; i++)
        {
            if(ch[i] == 'A' || ch[i] == 'E' || ch[i] == 'I' || ch[i] == 'O' || ch[i] == 'U' ||
                ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u'
            )
            {
                ch[i] = '*';
            }
        }
        return new String(ch);

    }

    static char[] getCharArrayReplceWithVowels(char[] ch)
    {
        char[] result = new char[ch.length];
        int k = 0;

        for(int i = 0; i < ch.length; i++)
        {
            char c = ch[i];
            if(c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U' ||
                c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'
            )
            {
                c = '*';
            }
            result[k] = c;
            k++;
        }
        return result;
    }

    static String getStringRepalceWithStarreturn(String name)
    {
        String result = "";
        for(int i = 0; i < name.length(); i++)
        {
            char ch = name.charAt(i);
            if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ||
                ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'
            )
            {
                ch = '*';
            }
            result = result + ch;
        }
        return result;
    }
    
    static void PrintStringRepalceWithStar(String name)
    {
        String name1 = name.toUpperCase();
        for(int i = 0; i < name1.length(); i++)
        {
            char ch = name1.charAt(i);

            if(ch == 'A' || ch == 'E' || ch == 'I' ||
                ch == 'O' || ch == 'U'
            )
            {
                ch = '*';
            }

            System.out.print(ch);
            
        }
    }
}
