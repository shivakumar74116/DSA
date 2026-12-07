public class Q24_SameLettes 
{
    public static void main(String[] args)
    {
        char[] array1 = {'s','i','l','e','n','t'};
        char[] array2 = {'l','i','s','t','e','n'};
        System.out.println(isBothArrayHaveSameLetters(array1,array2));
    }
    static boolean isBothArrayHaveSameLetters(char[] array1, char[] array2)
    {
        if(array1 == null || array2 == null || array1.length != array2.length)
        {
            return false;
        }

        boolean[] isUsed = new boolean[array2.length];
        for(int i = 0; i < array1.length; i++)
        {
            boolean isPresent = false;
            for(int j = 0; j < array2.length; j++)
            {
                if(array2[j] == array1[i] && isUsed[j] == false)
                {
                    isPresent = true;
                    isUsed[j] = true;

                }
            }
            if(isPresent == false)
            {
                return false;
            } 

        }
        return true;
        
    }
    
}
