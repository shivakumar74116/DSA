public class Q12_FindGreaterAlpha 
{
    static char getGreaterAlpha(char[] array)
    {
        if(array == null || array.length == 0)
        {
            System.out.println("Array is Null or Empty");
            return '\0';
        }
        char greaterAlpha = array[0];
        for(int i = 1; i < array.length; i++)
        {
            if(greaterAlpha < array[i])
            {
                greaterAlpha = array[i];
            }
            // if(greaterAlpha > array[i])
            // {
            //     char temp = array[i];
            //     array[i] = array[i-1];
            //     array[i-1] = temp;
            // }
        }
        return greaterAlpha;

    }
    public static void main(String[] args)
    {
        char[] array = {'d','o','g','s'};
        System.out.println(getGreaterAlpha(array));
    }
    
}
