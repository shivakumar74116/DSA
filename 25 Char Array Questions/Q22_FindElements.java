public class Q22_FindElements 
{
    public static void main(String[] args)
    {
        char[] array1 = {'a','b','c','d'};
        char[] array2 = {'b','d'};
        char[] finalResult1 = getArrayThatAreNotPresentInArray(array1,array2);
        for(int i = 0; i < finalResult1.length; i++)
        {
            System.out.print(finalResult1[i] + " ");
        }
        
    }

    static char[] getArrayThatAreNotPresentInArray(char[] array1, char[] array2)
    {
        if(array1 == null || array1.length == 0 || array2 == null || array2.length == 0)
        {
            return null;
        }
        char[] result = new char[array1.length];
        int rightIndex = 0;

        for(int i = 0; i < array1.length; i++)
        {
            boolean isPresent = false;
            for(int j = 0; j < array2.length; j++)
            {
                if(array1[i] == array2[j])
                {
                    isPresent = true;
                    break;
                }
                
            }
            if(isPresent == false)
            {
                result[rightIndex] = array1[i];
                rightIndex++;
            }
        }
        char[] finalResult = new char[rightIndex];
        int rightIndex1 = 0;
        for(int i = 0; i < rightIndex; i++)
        {
            finalResult[rightIndex1] = result[i];
            rightIndex1++;

        }
        return finalResult;
    }
    
}
