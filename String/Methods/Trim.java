public class Trim
{
    public static void main(String[] args)
    {
        String fullName = "   Shivakumar C   ";
        // fullName = fullName.trim();
        // System.out.println(fullName);
        demoTrime(fullName);
        demoSplit(fullName);
        demoIsEmpty();
        indexOf();
        lastIndex();

    }

    static void demoTrime(String fullName)
    {
        String result = fullName.trim();
        System.out.println("output:"+result);
    }

    static void demoSplit(String fullName)
    {
        String[] result = fullName.split(" ");
        System.out.println("output:"+result);
    }

    public static void demoIsEmpty()
    {
        String str1 = "";
        String str2 = " ";
        String str3 = "Algo";

        System.out.println(str1.isEmpty());
        System.out.println(str2.isEmpty());
        System.out.println(str3.isEmpty());
        System.out.println();
    }

    public static void subStringBegin()
    {
        String sentence = "Programming";
        System.out.println(sentence.substring(3)) ;
        
    }

    public static void indexOf()
    {
        String web = "www.google.com";
        System.out.println(web.indexOf("."));
        
    }

    public static void lastIndex()
    {
        String web = "www.google.com";
        System.out.println(web.lastIndexOf(".")); 
        
    }
}
