public class TwoPointers
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        getNumbersFromMidToStart(arr);
    }

    static void getNumbersFromMidToStart(int[] arr)
    {
        int mid =  arr.length /2;
        int i = mid;
        int j = mid - 1;
        while(i > 0 || j < arr.length)
        {
            System.out.println(arr[i]);
            System.out.println(arr[j]);
            i++;
            j--;
        }
    }
}