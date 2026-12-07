public class Questions
{
    public static void main(String[] args)
    {
        demoRepeat();
        demoRepeat1();
        demoValueOf();
        demoCheckBlank();
        demoCheckEmpty();
        demoReplce();
        demoReplaceFirst();

        String s = "Hello";
        System.out.println(toLowerCase(s));

        String s1 = "abcd";
        int k = 2;
        demoReverse(s1,k);
        


    }

    static void demoReverse(String s1, int k)
    {
        StringBuilder sb = new StringBuilder(s1);
        
        int left = 0;
        int right = k -1;

        while(left < right)
        {
            char temp = sb.charAt(left);
            sb.setCharAt(left,sb.charAt(right));
            sb.setCharAt(right, temp);

            left++;
            right--;

        }

        System.out.println(sb); 

        
    }
    
    static String toLowerCase(String s)
    {
        StringBuilder sb = new StringBuilder(s);
        return sb.toString().toLowerCase();
    }
 
    static void demoReplaceFirst()
    {
       String s = "Java is powerfull , Java is easy";
       String result = s.replaceFirst("is", " ");
       System.out.println("replace:"+result);
       
        
    }


    static void demoReplce()
    {
       String s = "Java is powerfull , Java is easy";
       String result = s.replace("is"," ");
       System.out.println("replace:"+result);
       
        
    }

    static void demoCheckEmpty()
    {
        String s1 = "";
        String s2 = " ";
        String s3 = "Hello";
        System.out.println(s1.isEmpty());
        System.out.println(s2.isEmpty());
        System.out.println(s3.isEmpty());
    }

    
    static void demoCheckBlank()
    {
        String s1 = "";
        String s2 = " ";
        String s3 = "Hello";
        System.out.println(s1.isBlank());
        System.out.println(s2.isBlank());
        System.out.println(s3.isBlank());
    }

    static void demoValueOf()
    {
        int num = 12345;
        String result = String.valueOf(num);
        System.out.println(result);

    }

    static void demoRepeat()
    {
        String s = "Java";
        String result = (s + " ").repeat(5);
        System.out.println(result);
        
        
    }

    static void demoRepeat1()
    {
        String s = "Java";
        String result = (s + "\n").repeat(5);
        System.out.println(result);
        
    }
    
}
