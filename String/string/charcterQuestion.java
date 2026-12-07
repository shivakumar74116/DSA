public class charcterQuestion 
{
    public static void main(String[] args)
    {
        //demo1
        printDefault();
        System.out.println();

        //demo2
        char[] name = {'S','h','i'};
        printChar(name);
        System.out.println();

        //demo3 find length of char array
        findLength(name);
        System.out.println();

        //demostate Ascii value
        getAcsiiValue();
        System.out.println();

        // partial initialation
        partialinitialation();



    }

    static void partialinitialation()
    {
        char[] temp = new char[5];
        temp[0] = 'S';
        temp[1] = 'h';

        for(int i = 0; i < temp.length; i++)
        {
            System.out.print(temp[i]+ " ");
        }
    }

    static void getAcsiiValue()
    {
        int[] temp = {65,66,67,68};
        for(int i = 0; i < temp.length; i++)
        {
            System.out.print((char)(temp[i]) + " ");
        }
    }

    static void findLength(char[] name)
    {
        int len = name.length;
        System.out.println("length:" + len);
    }

    static void printChar(char[] name)
    {
        for(int i = 0; i < name.length; i++)
        {
            System.out.print(name[i] + " ");
        }
    }
    
    static void printDefault()
    {
        char[] arr = new char[5];
        for(char i = 0; i < arr.length; i++)
        {
            System.out.print((int)arr[i] + " ");
        }
    }
    
}
