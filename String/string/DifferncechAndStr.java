public class DifferncechAndStr 
{
    public static void main(String[] args)
    {
        char[] arr = {'J','A','V','A'};
        getEvenEle(arr);

        String name = "java";
        getEvenElements(name);

        char[] temp = {'J','A','V'};
        getMiddle(temp);

        printMiddleString();
    }

    static void printMiddleString()
    {
        String name = "JAVA";

        if(name.length() % 2 != 0)
        {
            System.out.println(name.charAt(name.length()/2));
        }
        else
        {
            System.out.println(name.charAt(name.length()/2) + " " + name.charAt(name.length()/2 - 1 ));
        }
    } 

    
    static void getMiddle(char[] temp)
    {
        if(temp.length % 2  !=  0 )
        {
            System.out.println("Middle: "+temp[temp.length/2]);
        }
        else
        {
            System.out.println("Two Middle: "+temp[temp.length/2 -1] + " " + temp[temp.length/2 ]);
        }

    }

    static void getEvenEle(char[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            if(i % 2 == 0)
            {
                System.out.println("Index: " + i + ": " + arr[i]);
            }
        }
    }

    //String version 
    static void getEvenElements(String name)
    {
        for(int i = 0; i < name.length(); i++)
        {
            if(i % 2 == 0)
            {
                System.out.println(name.charAt(i));
            }
        }
            
    }
    
}
