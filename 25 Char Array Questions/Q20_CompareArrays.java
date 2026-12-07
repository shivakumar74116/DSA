public class Q20_CompareArrays 
{
    public static void main(String[] args)
    {
        char[] array1 = {'c','a','r','d'};
        char[] array2 = {'c','o','r','e'};
        System.out.println(getCountOFSameElementInBothArray(array1,array2));
    }
    static int getCountOFSameElementInBothArray(char[] array1, char[] array2)
    {
        if(array1 == null || array2 == null || array1.length == 0 || array2.length == 0)
        {
            return -1;
        }
        if(array1.length != array2.length)
        {
            return -1;
        }
        else
        {
            int count = 0;
            for(int i = 0; i < array1.length; i++)
            {
                if(array1[i] == array2[i])
                {
                    count++;
                }
            }
            return count;

        }
        
    }
    
}
