public class Q18_FindPosition 
{
    public static void main(String[] args)
    {
        char[] array = {'h','e','l','l','o'};
        char key = 'l';
        int[] finalResult = getIndexofKeyInArray(array,key);
        for(int i = 0; i < finalResult.length; i++)
        {
            System.out.print(finalResult[i] + " ");
        }
    }
    static int[] getIndexofKeyInArray(char[] array, char key)
    {
        if(array == null || array.length == 0)
        {
            return new int[]{-1,-1};
        }
        int count = 0;
        for(int i = 0; i < array.length; i++)
        {
            if(array[i] == key)
            {
                count++;
            }
        }
        int[] result = new int[count];
        int rightIndex = 0;

        for(int i = 0; i < array.length; i++)
        {
            if(array[i] == key)
            {
                result[rightIndex] = i;
                rightIndex++;
            }
        }
        return result;
    }
    
}
