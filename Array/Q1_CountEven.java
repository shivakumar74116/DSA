public class Q1_CountEven
{
    public static void main(String[] args)
    {
        int[] array = {12,345,2,6,7896};
        System.out.println(getCountOfEvenNum(array));
    }

    static int getCountOfEvenNum(int[] array)
    {
        int count = 0;
        for(int i = 0; i < array.length; i++)
        {
            int num = array[i];
            while(num > 0)
            {
                int digit = num % 10;
                if(digit % 2 == 0)
                {
                    count++;
                }
            }

        }
        return count;
    }
}