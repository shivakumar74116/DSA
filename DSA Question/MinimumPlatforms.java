
import java.util.Arrays;

public class MinimumPlatforms {
    public static void main(String[] args) {

        int[] arrival = {1100, 900, 940, 1500, 1800, 950};
        int[] departure = {1200, 910, 1200, 1900, 2000, 1120};

        System.out.println(findPlatforms(arrival, departure));
    }

    static int findPlatforms(int[] arrival, int[] departure) {

        Arrays.sort(arrival);
        Arrays.sort(departure);

        int i = 1;
        int j = 0;

        int platforms = 1;
        int maxPlatforms = 1;

        while (i < arrival.length && j < departure.length) {

            if (departure[j] <= arrival[i]) {
                platforms--;
                j++;
            } 
            else {
                platforms++;
                i++;
            }

            maxPlatforms = Math.max(maxPlatforms, platforms);
        }

        return maxPlatforms;
    }
}
