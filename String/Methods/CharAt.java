public class CharAt 
{
    public static void main(String[] args)
    {
        String name = "Shivu";

        /* 
        char result = name.charAt(0);
        System.out.println(result);
        */

        /* 
        System.out.println(name.charAt(0));
        System.out.println(name.charAt(1));
        System.out.println(name.charAt(2));
        System.out.println(name.charAt(3));
        System.out.println(name.charAt(4));
        */

        
        for(int i = 0; i < name.length(); i++)
        {
            System.out.println(name.charAt(i));
        }
        


    }
    
}
