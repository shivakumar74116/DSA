import java.util.Arrays;

public class TrainProblem 
{
    public static void main(String[] args)
    {
        int[] arrival = {1030,1050,1035,1050,1037};
        int[] departure = {1045,1055,1040,1110,1058};

        int minPlatfromCount = getMInPlatforms(arrival,departure);
        System.out.println(mi nPlatfromCount);
    
        
    }

    public static int getMInPlatforms(int[] arrival, int[] departure)
    {
        int maxPlatFromOccupiedSoFar = 0;
        int currentPlatfromOccupiedCount = 0;

        Arrays.sort(arrival);
        Arrays.sort(departure);
        
        int arrivalIndex = 0;
        int departureIndex = 0;
        

        


        return maxPlatFromOccupiedSoFar;
    }
    
}
