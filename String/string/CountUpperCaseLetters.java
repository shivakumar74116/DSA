public class CountUpperCaseLetters 
{
    public static void main(String[] args)
    {
        char[] ch = {'S','H','i','r','o','L'};
        System.out.println(getCountOfUppercaseLetter(ch));

        String name = "SHIRol";
        System.out.println(getCountOfUpperCase(name));

    }

    static int getCountOfUpperCase(String name)
    {
        int count = 0;
        for(int i = 0; i < name.length(); i++)
        {
            if(name.charAt(i) >= 'A' && name.charAt(i) <= 'Z')
            {
                count++;
            }
        }
        return count;
    }

    static int getCountOfUppercaseLetter(char[] ch)
    {
        int count = 0;
        for(int i = 0; i < ch.length; i++)
        {
            if(ch[i] >= 'A' && ch[i] <= 'Z')
            {
                count++;
            }
        }
        return count;
    }
    
}
