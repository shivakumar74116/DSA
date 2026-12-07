public class Regex
{
    public static void main(String[] args)
    {
        //regex dot
        //dot matches any charcter expect new line
        String text = "a";
        System.out.println(text.matches(".")); // any character

        //[abc]
        System.out.println(text.matches("[abc]"));

        //[abc][vz] 
        //need two char like av,az,bv,bz,cv and cz
        System.out.println(text.matches("[abc][vz]"));

        //[^abc] -- everthing except abc
        System.out.println(text.matches("[^abc]"));

        //[a-z1-7] -- matches all lower case 1 to 7 digits
        System.out.println(text.matches("[a-z1-7]"));

        //A|B -- matches A or B
        System.out.println(text.matches("[A|B]"));

        //XZ -- exact Sequence match
        System.out.println(text.matches("[XZ  ]"));



    }
}