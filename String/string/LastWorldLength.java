public class LastWorldLength 
{
    public static void main(String[] args)
    {
        String name = "Hello World";
        System.out.println(getLengthOfLastWorld(name));
    }

    static int getLengthOfLastWorld(String name)
    {
        int count = 0;
        int i = name.length()-1;
        while(i >= '0' && name.charAt(i) == ' ')
        {
            i--;
        }

        while(i >= '0' && name.charAt(i) != ' ')
        {
            count++;
            i--;
        }
        return count;
    }
    
}
