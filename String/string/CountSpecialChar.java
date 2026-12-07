public class CountSpecialChar 
{
    public static void main(String[] args)
    {
        char[] ch = {'p','@','o','#','r','^','*','m','i','n','g'};
        System.out.println(getCountOfSpecialChar(ch));

        String password = "Shivakumar@#12348*";
        int result = getCountSpecialCharFromPaswword(password);
        System.out.println(result);
    }

    static int getCountSpecialCharFromPaswword(String password)
    {
        int count = 0;
        for(int i = 0; i < password.length(); i++)
        {
            char ch = password.charAt(i);

            if(!(ch >= 'A' && ch <= 'Z' ||
                ch >= 'a' && ch <= 'z' ||
                ch >= '0' && ch <= '9'
            ))
            {
                count++;
            }

        }
        return count;
    }

    static int getCountOfSpecialChar(char[] ch)
    {
        int count = 0;
        for(int i = 0; i < ch.length; i++)
        {
            if(!(ch[i] >= 'A' && ch[i] <= 'Z' ||
                ch[i] >= 'a' && ch[i] <= 'z'||
                ch[i] >= '0' && ch[i] <= '9')
            )
            {
                count++;
            }
        }
        return count;
    }

    
            
    
}
