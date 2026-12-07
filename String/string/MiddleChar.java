public class MiddleChar 
{
    public static void main(String[] args)
    {
        //char
        char[] arr = {'A','L','G'};
        char[] result = getMiddleChar(arr);
        System.out.println(result);

        //String
        String name = "Algo";
        char[] result2 = getMiddleCharInString(name);
        System.out.println(result2);
    }
    
    static char[] getMiddleCharInString(String name)
    {
        int length = 2;
        char[] result = new char[length];
        int k = 0;

        if(name.length() % 2 == 0)
        {
            result[k] = name.charAt(name.length()/2 - 1);
            k++;

            result[k] = name.charAt(name.length()/2 );
            k++;
        }
        else
        {
            result[k] = name.charAt(name.length()/2);
        }
        return result;
    }


    static char[] getMiddleChar(char[] arr)
    {
        int length = 2;
        char[] result = new char[length];
        int k = 0;

        if(arr.length % 2 == 0)
        {
            result[k] = arr[arr.length/2 - 1];
            k++;
            result[k] = arr[(arr.length)/2];
            k++;
        }
        else
        {
            result[k] = arr[arr.length/2];
        }
        return result;
    }
    
}
