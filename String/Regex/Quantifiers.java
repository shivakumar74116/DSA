public class Quantifiers 
{
    public static void main(String[] args)
    {
        demoStartQuant();
        demoPlusQuant();
        demoExtactCount();
        demoMinMaxQuant();
        demoQstnmarksQuant();

    }

    public static void demoStartQuant()
    {
        String s1 = "abcbbaaac";
        String s2 = "";
        String s3 = "abc7";

        System.out.println(s1.matches("[abc]*"));
        System.out.println(s2.matches("[abc]*"));
        System.out.println(s3.matches("[abc]*"));
        System.out.println();

    }

    //2) puls(+) -- this will check one or more
    public static void demoPlusQuant()
    {
        String s1 = "abc";
        String s2 = "";
        String s3 = "aaabbb";

        System.out.println(s1.matches("[abc]+"));
        System.out.println(s2.matches("[abc]+"));
        System.out.println(s3.matches("[abc]+"));
        System.out.println();
    }

    //3) extact count({n})
    public static void demoExtactCount()
    {
        String s1 = "acc";
        String s2 = "ab";
        String s3 = "abcd";

        System.out.println(s1.matches("[abc]{3}"));
        System.out.println(s2.matches("[abc]{3}"));
        System.out.println(s3.matches("[abc]{3}"));
        System.out.println(s3.matches("[abcd]{4}"));
        System.out.println();
    }

    //4) {min,max} -- check within range
    public static void demoMinMaxQuant()
    {
        String s1 = "abccba";
        String s2 = "ab";
        String s3 = "abccbaaa";

        System.out.println(s1.matches("[abc]{3,7}"));
        System.out.println(s2.matches("[abc]{3,7}"));
        System.out.println(s3.matches("[abc]{3,7}"));
        System.out.println();
    }

    //5) question mark -- check fro 0 or 1
    public static void demoQstnmarksQuant()
    {
        String s1 = "ac";
        String s2 = "abc";
        String s3 = "abbc";

        System.out.println(s1.matches("ab?c"));
        System.out.println(s2.matches("ab?c"));
        System.out.println(s3.matches("ab?c"));
        System.out.println(s3.matches("ab?b?c"));
        System.out.println(s3.matches("abb?c"));
        
    }

    

    
}
