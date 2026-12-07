public class DuplicateValue 
{
    public static void main(String[] args)
    {
        int [] arr = {3,0,2,3};
        //getDuplicate(arr);

        getDuplicateArray(arr);

        //getDuplicateUsingBoolean(arr);
    }

    static void getDuplicateArray(int[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] < 0)
            {
                
                System.out.println("Duplicate: "+ arr[i]*-1);
            }
            else
            {
                int newIndex = arr[i];
                arr[newIndex] = arr[newIndex]*-1;
            }
            
        }
    }



    // static void getDuplicateUsingBoolean(int[] arr)
    // {
    //     int[] isDuplicate = new int[arr.length+1];
        
    //     for(int i = 0; i < arr.length; i++)
    //     { 
            
    //     }

        
    // }

    static void getDuplicate(int[] arr)
    {
        int[] hash = new int[arr.length+1];
        
        for(int i = 0; i < arr.length; i++)
        {
            int n = arr[i];
            hash[n]++;
        }

        for(int j = 0; j < hash.length; j++)
        {
            if(hash[j] >= 2)
            {
                System.out.println(j);
            }
        }
    }
    
}
