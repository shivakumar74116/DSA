public class Methods 
{
    public static void main(String[] args)
    {
        //1) length 
        demoLength();

        //2) charAt
        demoCharAt();

        //3) toUpperCase
        demotoUpper();

        //4) toLowerCase
        demotoLower();

        //5) contains
        demoContain();

    }

    static void demoLength()
    {
        String s = "Java Programming";
        System.out.println(s.length());
    }

    static void demoCharAt()
    {
        String s = "Java Programming";
        char ch = s.charAt(2);
        System.out.println(ch);
    }
    
    static void demotoUpper()
    {
        String s = "Java Programming";
        String upper = s.toUpperCase();
        System.out.println("upper Case:"+upper);

    }

    static void demotoLower()
    {
        String s = "Java Programming";
        String lower = s.toLowerCase();
        System.out.println("Lower Case:"+lower);
    }

    static void demoContain()
    {
        String s = "Java Programming";
        boolean result = s.contains("Java");
        System.out.println(result);

    }

    static void demoReplace()
    {
        String s = "Java Programming";
        String result = s.replace("java","Python");
        System.out.println(result);

    }

    static void demoReplaceAll()
    {
        String s = "Java Programming Java java";
        String result = s.replaceAll("Java","Python");
        System.out.println(result);
    }

    static void demoReplaceFirst()
    {
        String s = "Java Programming Java java";
        String result = s.replaceFirst("Java", "python");
        String result1 = s.replaceFirst("java", "python");
        System.out.println(result);
        System.out.println(result1);
    }

    static void demoTrim()
    {
        String s = "  Java Programming  ";
        String result = s.trim();
        System.out.println(result);
    }

    static void demoSplit()
    {
        String s = "Java Programming";
        String[] result = s.split(" ");
        System.out.println(result);
        
    }

    static void demoS
}
