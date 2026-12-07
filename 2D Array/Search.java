public class Search 
{
    public static void main(String[] args)
    {
        int[][] arr = {{3,5,9},
                        {7,6,2},
                        {4,8,7}};
        int key = 1;

        System.out.println(isKeyFound(arr,key));
    }

    static boolean isKeyFound(int[][]arr,int key)
    {
        boolean found = false;

        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(arr[row][col] == key)
                {
                    found = true;
                    break;
                }
            }
        }
        return found;
    }
    
}
