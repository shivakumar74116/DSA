// equals()
// this compare two Strings for extact equality
//actually this compare content
// Syntax : str1.equals(str2);


public class Equals 
{
    public static void main(String[] args)
    {
        String str1 = "Java";
        String str2 = "Java";
        String str3 = "java";

        System.out.println(str1.equals(str2));
        System.out.println(str1.equals(str3));

    }
    
}



// equalsIgnoreCase() -- Ignore case sensitive letter
//compares two Strings ignoring case
// upper case and lower case letter treatde as equal

