public class Q3_LowerCaseToUpperCase 
{
    static char[] getLetterFromSmallerCaseToUpperCase(char[] letter)
    {
        for(int i = 0; i < letter.length; i++)
        {
            letter[i] = (char)(letter[i] - 32);
        }
        return letter;
    }
    public static void main(String[] args)
    {
        char[] letter = {'c','o','d','e'};
        char[] upperCase = getLetterFromSmallerCaseToUpperCase(letter);
        for(int i = 0; i < upperCase.length; i++)
        {
            System.out.print(upperCase[i] + " ");
        }
    }
    
}
