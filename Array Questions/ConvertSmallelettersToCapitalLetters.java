import java.util.*;
public class ConvertSmallelettersToCapitalLetters 
{
    static char[] ConvertSmallToBig(char[] array)
    {
        char[] result = new char[array.length];
        int rightIndex = 0;
        for(char i = 0; i < array.length; i++)
        {
            result[rightIndex] = (char)(array[i] - 32);
            rightIndex++;

        }
        return Arrays.copyOf(result,rightIndex);
    }
    public static void main(String[] ar`1234 gs)
    {
        char[] array = { 'c','o','d','e'};
        char[] result = ConvertSmallToBig(array);
        System.out.println(Arrays.toString(result));
    }
    
}
