public class PrintOdd 
{
    public static void main(String[] args)
    {
        char[] ch = {'A','L','G','O'};
        char[] result = getOddCh(ch);
        System.out.println(result);

        String name = "ALGO";
        char[] result1 = getOddChFromString(name);
        System.out.println(result1);

    }

    static char[] getOddChFromString(String name)
    {
        char[] result = new char[name.length()/2+1];
        int k = 0;
        for(int i = 0; i < name.length(); i++)
        {
            if(i % 2 == 0)
            {
                result[k] = name.charAt(i);
                k++;
            }
        }
        return result;
    }

    static char[] getOddCh(char[] ch)
    {
        char[] result = new char[ch.length/2+1];
        int k = 0;
        for(int i = 0; i < ch.length; i++)
        {
            if(i % 2 == 0)
            {
                result[k] = ch[i];
                k++;
            }
        }
        return result;
    }
    
}
