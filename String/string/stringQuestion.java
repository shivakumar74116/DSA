public class stringQuestion 
{
    public static void main(String[] args)
    {
        //printString
        printString();

        //length
        printLength();

        //A ---> B
        char arr = 'A';
        getB(arr);

        //B --> A
        char ch = 'B';
        getA(ch);

        // A -- a
        char ch2 = 'A';
        geta(ch2);

        //a -- A
        char ch3 = 'a';
        getUp(ch3);

        char ch4 = '4';
        isLowerOrUpper(ch4);
    }

    static void isLowerOrUpper(char ch4)
    {
        if(ch4 >= 'A' && ch4 <= 'Z')
        {
            System.out.println("upper");

        }
        else if(ch4 >= 'a' && ch4 <= 'z')
        {
            System.out.println("Lower");
        }
        else
        {
            System.out.println("invalid");
        }
    }

    static void getUp(char ch3)
    {
        System.out.println((char)(ch3 - 32));
    }

    static void geta(char ch2)
    {
        System.out.println((char)(ch2+32));
    }

    static void getA(char ch)
    {
        System.out.println((char)(ch - 1));
    }

    static void getB(char arr)
    {
        System.out.println((char)(arr+1));
    }

    public static void printLength()
    {
        String name = "Shivu";
        System.out.println(name.length()  );
    }

    public static void printString()
    {
        String name = "Shivu";
        System.out.println(name);

    }
    
}
