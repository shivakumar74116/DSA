public class MetaChar 
{
    public static void main(String[] args)
    {
        //demoMatchesOneDigit();
        //demoOneWordChar();
        //demoNonDigitMatch();
        // demoOneSpace();
        // demoNonSpaceChar();
        // demoNonWordChar();


    }

    //1) \d --mathes one digit
    public static void demoMatchesOneDigit()
    {
        String a = "8";
        System.out.println(a.matches("\\d"));
        System.out.println("A".matches("\\d"));
        
    }

    //2) \w -- matches one word char
    public static void demoOneWordChar()
    {
        System.out.println("A".matches("\\w"));
        System.out.println("9".matches("\\w"));
        System.out.println("@".matches("\\w"));
        System.out.println("_".matches("\\w"));
    }
    
    //3) \D -- Non Digit matching
    public static void demoNonDigitMatch()
    {
        System.out.println("A".matches("\\D"));
        System.out.println("5".matches("\\D"));
        
    }

    //4) \s -- matches one hite space char
    public static void demoOneSpace()
    {
        System.out.println(" ".matches("\\s"));
        System.out.println("5".matches("\\s"));
        
    }

    //5 \S -- matches any no space character
    public static void demoNonSpaceChar()
    {
        System.out.println("A".matches("\\S"));
        System.out.println(" ".matches("\\S"));
        System.out.println();
        
    }

    //6 \W -- matches special Character(Non word)
    public static void demoNonWordChar()
    {
        System.out.println("@".matches("\\W"));
        System.out.println("#".matches("\\W"));
        System.out.println("A".matches("\\W"));
        System.out.println();
        
    }





}
