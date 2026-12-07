public class Q17_MoveArrayOneStep 
{
    public static void main(String[] args)
    {
        char[] array = {'c','a','t','z'};
        char[] result = getArrayIntoOneStepForword(array);
        for(int i = 0; i < array.length; i++)
        {
            System.out.print(result[i] + " ");
        }
    }
    static char[] getArrayIntoOneStepForword(char[] array)
    {
        if(array == null || array.length == 0)
        {
            return null;
        }
        for(int i = 0; i < array.length; i++)
        {
            if(array[i] >= 'a' && array[i] <= 'z' ||
                array[i] >= 'A' && array[i] <= 'Z'
            )
            {
                if(array[i] == 'z')
                {
                    array[i] = 'a';
                }
                else if( array[i] == 'Z')
                {
                    array[i] = 'Z';
                }
                else
                {
                    array[i] = (char)(array[i] + 1);

                }
                
            }
            
        }
        return array;
    }
    
}
