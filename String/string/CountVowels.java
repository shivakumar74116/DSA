public class CountVowels 
{
    public static void main(String[] args)
    {
        //char
        char[] arr = {'B','E','N','G','A','L','U','R','U'};
        int result = getCountOfVowels(arr);
        int result3 = getVowelsNotCountRepeat(arr);
        System.out.println("Vowel In Bengaluru Not Repeat: " + result3);
        System.out.println("Vowels In Bengaluru: " + result);

        //string
        String name = "AlgorithmAi";
        int result1 = getVowelsCountInString(name);
        System.out.println("Vowels In Algorithm: " + result1);

        
    
    }

    static int getVowelsNotCountRepeat(char[] arr)
    {
        int count = 0;
        boolean A = false;
        boolean E = false;
        boolean I = false;
        boolean O = false;
        boolean U = false;
        
        for(int i = 0; i < arr.length; i++)
        {
            char ch = arr[i];
            ch = Character.toUpperCase(ch);

            if(ch == 'A' && A == false || ch == 'E' && E == false || ch == 'I' && I == false || ch == 'O' && O == false || ch == 'U' && U == false)
            {
                count++;
                if(ch == 'A')
                {
                    A = true;
                }
                if(ch == 'E')
                {
                    E = true;
                }
                if(ch == 'I')
                {
                    I = true;
                }
                if(ch == 'O')
                {
                    O = true;
                }
                if(ch == 'U')
                {
                    U = true;
                }
                
            }

            
        }
        return count;
    }

    static int getVowelsCountInString(String name)
    {
        int count = 0;
        String upperCaseName = name.toUpperCase();
        for(int i = 0; i < upperCaseName.length(); i++)
        {
            if(upperCaseName.charAt(i) == 'A' || upperCaseName.charAt(i) == 'E'
            || upperCaseName.charAt(i) == 'I' || upperCaseName.charAt(i) == 'O'
            || upperCaseName.charAt(i) == 'U')
            {
                count++;
            }
            
        }
        return count;
    }

    static int getCountOfVowels(char[] arr)
    {
        int count = 0;
        for(int i  = 0; i < arr.length; i++)
        {
            if(arr[i] == 'A' || arr[i] == 'a' || arr[i] == 'E' || arr[i] == 'e'
                || arr[i] == 'I' || arr[i] == 'i' || arr[i] == 'O' || arr[i] == 'o'
                || arr[i] == 'U' || arr[i] == 'u'
            )
            {
                count++;
            }
        }
        return count;
    }
    
}
