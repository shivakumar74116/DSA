public class FindLargetestCh 
{
    public static void main(String[] args)
    {
        String name = "Santosh";
        System.out.println(getLargetChar(name));

        char[] arr = {'S','A','n','t','o','s','h'};
        System.out.println(getLargestCharFromChar(arr));
    }

    static char getLargestCharFromChar(char[] arr)
    {
        char largest = arr[0];
        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > largest)
            {
                largest = arr[i];
            }
        }
        return largest;
    }

    static char getLargetChar(String name)
    {
        char largest = name.charAt(0);

        for(int i = 1; i < name.length(); i++)
        {
            char ch = name.charAt(i);
            if(ch > largest)
            {
                largest = ch;
            }
             
        }
        return largest;
    }

    
    
}
