public class Q23_FullName 
{
    public static void main(String[] args)
    {
        char[] array1 = {'r','a','m'};
        char[] array2 = {'k','u','m','a','r'};
        char[] finalResult = getFullName(array1,array2);
        for(int i = 0; i < finalResult.length; i++)
        {
            System.out.print(finalResult[i] + " ");
        }
    }
    static char[] getFullName(char[] array1, char[] array2)
    {
        int countArray1 = 0;
        for(int i = 0; i < array1.length; i++)
        {
            countArray1++;
        }

        int countArray2 = 0;
        for(int j = 0; j < array2.length; j++)
        {
            countArray2++;
        }

        int count = countArray1 + countArray2 + 1;
        char[] result = new char[count];
        int rightIndex = 0;

        for(int i = 0; i < array1.length; i++)
        {
            result[rightIndex] = array1[i];
            rightIndex++;
        }

        result[rightIndex] = ' ';
        rightIndex++;

        for(int j = 0; j < array2.length; j++)
        {
            result[rightIndex] = array2[j];
            rightIndex++;
        }

        return result;
    }
    
}
