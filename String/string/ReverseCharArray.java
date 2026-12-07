public class ReverseCharArray 
{
    public static void main(String[] args)
    {
        // char[] ch = {'p', 'r', 'o', 'g', 'r', 'a', 'm'};
        // char[] result = getCharArrayInReverse(ch);
        // for(int i = 0; i < result.length; i++ )
        // {
        //     System.out.print(result[i] + " ");
        // }

        String name = "Algorithm";
        String result = getReverseString(name);
        System.out.println(result);

        
    }

    

    static String getReverseString(String name)
    {
        String result = "";

        for(int i = name.length()-1; i >= 0; i--)
        {
            result = result + name.charAt(i);

        }
        return result;
    }

    static char[] getCharArrayInReverse(char[] ch)
    {
        char[] result = new char[ch.length];
        int k = 0;
        for(int i = ch.length -1  ; i >= 0; i--)
        {
            result[k] = ch[i];
            k++;
        }
        return result;
    }
    
}
