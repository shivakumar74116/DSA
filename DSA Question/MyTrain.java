import java.util.Arrays;

public class MyTrain 
{
    public static void main(String[] args)
    {
        int[] arrival = {1100, 900, 940, 1500, 1800, 950};
        int[] departure = {1200, 910, 1200, 1900, 2000, 1120};
        System.out.println(getMinPlatform(arrival,departure));
    }

    static int getMinPlatform(int[]arrival, int[]departure)
    {
        Arrays.sort(arrival);
        Arrays.sort(departure);

        int i = 1; 
        int j = 0;

        int maxPlatfrom = 1;
        int Platfrom = 1;

        while(i < arrival.length && j < departure.length)
        {
            if(departure[j] <= arrival[i])
            {
                Platfrom--;
                j++;

            }
            else
            {
                Platfrom++;
                i++;
            }

            maxPlatfrom = Math.max(maxPlatfrom,Platfrom);

        }
        return maxPlatfrom;

    }
    
}
