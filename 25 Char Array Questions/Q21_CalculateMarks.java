public class Q21_CalculateMarks 
{
    public static void main(String[] args)
    {
        char[] answer = {'A','C','B','D','A'};
        char[] answerKey = {'A','B','B','D','C'};
        System.out.println(getCountOfMarks(answer, answerKey));
    }
    static int getCountOfMarks(char[] answer,char[] answerKey)
    {
        if(answer == null || answer.length == 0 || answerKey == null || answerKey.length == 0)
        {
            return -1;
        }

        if(answer.length != answerKey.length)
        {
            return -1;
        }
        else
        {
            int countMarks = 0;
            for(int i = 0; i < answer.length; i++)
            {
             if(answer[i] == answerKey[i])
                {
                    countMarks++;
                }
            }
            return countMarks;

        }

        
    }
    
}
