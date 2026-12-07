public class Q9_CountNumberOfWords 
{
    static int getCountOfWordInSentance(char[] sentance)
    {
        if(sentance == null || sentance.length == 0)
        {
            return -1;
        }
        
        int count = 0;
        for(int i = 0; i < sentance.length; i++)
        {
            if(sentance[i] != ' ' && 
                i == 0 || sentance[i-1] == ' '
            )
            {
                count++;
            }

        }
        return count;
    }
    public static void main(String[] args)
    {
        char[] sentance = {'I',' ','l','o','v','e',' ','J','a','v','a'};
        int result = getCountOfWordInSentance(sentance);
        if(result == -1)
        {
            System.out.println("Array is inValid");
        }
        else
        {
            System.out.println(result);
        }
        
    }
    
}
