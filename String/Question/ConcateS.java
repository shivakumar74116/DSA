public class ConcateS 
{
    public static void main(String[] args)
    {
        String s = "Good";
        System.out.println(getConcateString(s));
        
    }

    static String getConcateString(String s)
    {
        String result = s.concat(" ").concat("Morning");
        return result;
    }
    
}
