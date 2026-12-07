public class Q2_CountCharcterOccurance 
{
    static int getCountOfGivenkeyOccuranceInCharArray(char[] letter, char key)
    {
        int count = 0;
        for(int i = 0; i < letter.length; i++)
        {
            if(key == letter[i])
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        char[] letter = {'b','a','n','a','n','a'};
        char key = 'a';
        System.out.println(getCountOfGivenkeyOccuranceInCharArray(letter,key));
    }
    
}
