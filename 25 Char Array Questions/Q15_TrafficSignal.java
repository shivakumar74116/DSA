public class Q15_TrafficSignal 
{
    public static void main(String[] args)
    {
        char[] signal = {'R','G','G','Y','R','G'};
        int[] finalResult = getCountOfTrafficSignal(signal);
        for(int i = 0; i < finalResult.length; i++)
        {
            System.out.print(finalResult[i]+ " ");
        }
    }
    static int[] getCountOfTrafficSignal(char[] signal)
    {
        if(signal == null || signal.length == 0)
        {
            return new int[]{-1,-1,-1};
        }
        int[] result = new int[3];
        int rightIndex = 0;

        int redCount = 0;
        int greenCount = 0;
        int yellowCount = 0;

        for(int i = 0; i < signal.length; i++)
        {
            if(signal[i] == 'r' || signal[i] == 'R')
            {
                redCount++;
            }
            if(signal[i] == 'g' || signal[i] == 'G')
            {
                greenCount++;
            }
            if(signal[i] == 'y' || signal[i] == 'Y')
            {
                yellowCount++;
            }
        }
        result[rightIndex] = redCount;
        rightIndex++;
        result[rightIndex] = greenCount;
        rightIndex++;
        result[rightIndex] = yellowCount;
        rightIndex++;

        return result;

    }
    
}
