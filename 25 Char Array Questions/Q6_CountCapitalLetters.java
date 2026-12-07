public class Q6_CountCapitalLetters 
{
    public static void main(String[] args)
    {
        char[]  letters = {'I','n','d','i','a','N','o','1'};
        System.out.println(getCountOfCapitalLetters(letters));

    }
    static int getCountOfCapitalLetters(char[] letters)
    {
        if(letters == null || letters.length == 0)
        {
            System.out.println("Invalid Array");
            return -1;
        }
        int count = 0;
        for(int i = 0; i < letters.length; i++)
        {
            if(letters[i] >= 'A' && letters[i] <= 'Z')
            {
                count++;
            }
        }
        return count;
    }
    
}
