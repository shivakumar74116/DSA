public class Q1_CountVowelsAndConsonants 
{
    static int[] getCountOfVowelsAndConstantsInLetter(char[] letter)
    {
        int[] result = new int[2];
        int rightIndex = 0;
        int vowelCount = 0;
        int consonantCount = 0;
        for(int i = 0; i < letter.length; i++)
        {
            if(letter[i] == 'a' || letter[i] == 'A' ||
                letter[i] == 'e' || letter[i] == 'E' ||
                letter[i] == 'i' || letter[i] == 'I' ||
                letter[i] == 'o' || letter[i] == 'O' ||
                letter[i] == 'u' || letter[i] == 'U' )
            
            {
                vowelCount++;
            }
            else
            {
                consonantCount++;
            }
        }
        result[rightIndex] = vowelCount;
        rightIndex++;

        result[rightIndex] = consonantCount;
        rightIndex++;

        return result;



    }
    public static void main(String[] args)
    {
        char[] letter = {'a','p','p','l','e'};
        int[] finalResult = getCountOfVowelsAndConstantsInLetter(letter);
        for(int i = 0; i < finalResult.length; i++)
        {
            System.out.print(finalResult[i]+ "\t");
        }
    }
    
}
