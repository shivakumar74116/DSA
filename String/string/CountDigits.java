public class CountDigits 
{
    public static void main(String[] args)
    {
        String value = "A1B2C3D44";
        System.out.println(getCountOfDigits(value));

        char[] ch = {'A','1','W','3','r','6'};
        System.out.println(getCountOfDigitsInChar(ch));
    }

    static int getCountOfDigitsInChar(char[] ch)
    {
        int count = 0;
        for(int i  = 0; i < ch.length; i++)
        {
            if(ch[i] >= '0' && ch[i] <= '9')
            {
                count++;
            }
        }
        return count;
    }

    static int getCountOfDigits(String value)
    {
        int count = 0;
        for(int i = 0; i < value.length(); i++)
        {
            if(value.charAt(i) >= '0' && value.charAt(i) <= '9')
            {
                count++;
            }
        }
        return count;
    }
    
}
