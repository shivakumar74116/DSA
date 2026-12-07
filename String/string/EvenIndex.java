public class EvenIndex 
{
    public static void main(String[] args)
    {
        //char 
        // char[] arr = {'J','A','V','A'};
        // char[]result = getEvenChar(arr);
        // System.out.println(result);

        
        String name = "SHIVA";
        char[] result1 = getEvenStringChar(name);
        System.out.println(result1);
    }

    static char[] getEvenStringChar(String name)
    {
        char[] result = new char[(name.length()+1)/2];
        int k = 0;

        for(int i = 0; i < name.length(); i++)
        {
            if(i % 2 != 0)
            {
                result[k] = name.charAt(i);
                k++;
            }
        }
        return result;
    }

    static char[] getEvenChar(char[] arr)
    {
        char[] result = new char[(arr.length+1)/2];
        int k = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(i % 2 != 0)
            {
                result[k] = arr[i];
                k++;
            }
        }
        return result;
    }
    
}
