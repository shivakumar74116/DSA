public class ConvertToCharArray 
{
    public static void main(String[] args)
    {
        String name = "Algorithm";
        char[] arr = name.toCharArray();

        //System.out.println(arr);

        for(char i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i]);
        }
    }
    
}


//Convert String to char array
// String is immutable, but char array is muttable
// Syntax: char[] arr = str.toCharArray()