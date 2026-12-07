
public class Main
{
    static void getDuplicateArray(int[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            int value = Math.abs(arr[i]);

            int newIndex = value;

            if(arr[newIndex] < 0)
            {
                System.out.println("Duplicate: " + value);
            }
            else
            {
                arr[newIndex] = arr[newIndex] * -1;
            }
        }
    }

    public static void main(String[] args)
    {
        int[] arr = {3, 0, 2, 3, 2};

        getDuplicateArray(arr);
    }
}
