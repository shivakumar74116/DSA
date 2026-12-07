public class Q11_ReoveVowels 
{
    static char[] getArrayWithoutVowels(char[] array)
    {
        int count = 0;
        for(int i = 0; i < array.length; i++)
        {
            if(array[i] != 'a' && array[i] != 'A' && array[i] != 'e' && array[i] != 'E' &&
                array[i] != 'i' && array[i] != 'I' && array[i] != 'o' && array[i] != 'O' &&
                array[i] != 'u' && array[i] != 'U'

            )
            {
                count++;
            }
        }

        char[] result = new char[count];
        int rightIndex = 0;

        for(int i = 0; i < array.length; i++)
        {
            if(array[i] != 'a' && array[i] != 'A' && array[i] != 'e' && array[i] != 'E' &&
                array[i] != 'i' && array[i] != 'I' && array[i] != 'o' && array[i] != 'O' &&
                array[i] != 'u' && array[i] != 'U')
                {
                    result[rightIndex] = array[i];
                    rightIndex++;
                }

        }
        return result;
    }
    public static void main(String[] args)
    {
        char[] array = {'p','r','o','g','r','a','m'};
        char[] result = getArrayWithoutVowels(array);
        for(int i = 0; i < result.length; i++)
        {
            System.out.print(result[i] + " ");
        }
    }
    
}
