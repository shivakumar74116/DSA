public class Q8_replaceWithUnderScore 
{
    static char[] getArrayReplacedBySpaceToUnderScore(char[] array)
    {
        if(array == null || array.length == 0)
        {
            return null;
        }
        
        for(int i = 0; i < array.length; i++)
        {
            if(array[i] == ' ')
            {
                array[i] = '_';
            }
        }
        
        return array;
        
    }
    public static void main(String[] args)
    {
        char[] array = {'h','i',' ','t','h','e','r','e'};
        char[] result = getArrayReplacedBySpaceToUnderScore(array);
        if(result == null)
        {
            System.out.println("Array is invalid");
        }
        else
        {
            for(int i = 0; i < result.length; i++)
            {
                System.out.print(result[i]);
            }
            
        }
        
    }
    
}
