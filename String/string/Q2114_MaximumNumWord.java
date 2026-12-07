public class Q2114_MaximumNumWord 
{
    public static void main(String[] args)
    {
        String[] sentences = {"alice and bob love leetcode", "i think so too", "this is great thanks very much"};
        getLargestNumberOfWordInSentence(sentences);
    }
    
    static int getLargestNumberOfWordInSentence(String[] sentences)
    {
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i < sentences.length; i++)
        {
            int count = 1;
            for(int j = 0; j < sentences[i].length(); j++)
            {
                if(sentences[i].charAt(j) == ' ')
                {
                    count++;
                }
            }
            if(count > largest)
            {
                largest = count;
            }
        }
        return largest;

    }
}
