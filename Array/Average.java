package Array;
public class Average
{
    int getAverage(int[] array)
    {
        int Sum = 0;
        int Average = 0;
        for(int i = 0; i < array.length; i++)
        {
            Sum = Sum + array[i];
        }
        Average = Sum / array.length;
        return Average;
    }
    public static void main(String[] args)
    {
        int[]array = {70,85,90,55};
        Average avg = new Average();

        int result = avg.getAverage(array);
        System.out.println(result);



    }


    
}
