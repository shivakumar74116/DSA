public class CountEle 
{
    public static void main(String[] args)
    {
        int[][] arr = {{10,20,30},{40,50,60},{70,80,90}};
        System.out.println(getCountOfElements(arr));
    }

    static int getCountOfElements(int[][] arr)
    {
        int count = 0;

        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[0].length; j++)
            {
                count++;
            }
        }
        return count;
    }
    
}
