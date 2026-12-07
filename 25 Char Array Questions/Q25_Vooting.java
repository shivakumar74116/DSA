public class Q25_Vooting 
{
    public static void main(String[] args)
    {
        char[] booth1 = {'A','B','A'};
        char[] booth2 = {'B','B','A','B'};
        char[] booth3 = {'A','A'};
        System.out.print(getCandidateGotMostVotes(booth1,booth2,booth3));
    }
    static char getCandidateGotMostVotes(char[] booth1,char[] booth2, char[] booth3)
    {
        int A_votes = 0;
        int B_votes = 0;

        //booth1 
        int booth1ACount = 0;
        int booth1BCount = 0;
        for(int i = 0; i < booth1.length; i++)
        {
            if(booth1[i] == 'A')
            {
                booth1ACount++;
            }
            else
            {
                booth1BCount++;
            }
        }

        //booth2
        int booth2ACount = 0;
        int booth2BCount = 0;
        for(int i = 0; i < booth2.length; i++)
        {
            if(booth2[i] == 'A')
            {
                booth2ACount++;
            }
            else
            {
                booth2BCount++;
            }
        }

        //booth3
        int booth3ACount = 0;
        int booth3BCount = 0;
        for(int i = 0; i < booth3.length; i++)
        {
            if(booth3[i] == 'A')
            {
                booth3ACount++;
            }
            else
            {
                booth3BCount++;
            }
        }

        A_votes = booth1ACount + booth2ACount + booth3ACount;
        B_votes = booth1BCount + booth2BCount + booth3BCount;

        if(A_votes >= B_votes)
        {
            return 'A';
        }
        else
        {
            return 'B';
        }
    }
    
}
