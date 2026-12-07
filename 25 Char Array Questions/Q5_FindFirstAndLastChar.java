public class Q5_FindFirstAndLastChar 
{
    static char[] getFirstAndLastChar(char[] array)
    {
        char[] result = new char[2];
        int rightIndex = 0;

        result[rightIndex] = array[0];
        rightIndex++;

        result[rightIndex] = array[array.length - 1];
        

        return result;
        
        

       
        
    }
    public static void main(String[] args)
    {
        char[] array = {'m','a','n','g','o'};
        char[] finalResult = getFirstAndLastChar(array);
        for(int i = 0; i < finalResult.length; i++)
        {
            System.out.print(finalResult[i] + " ");
        }
    }
    
}
