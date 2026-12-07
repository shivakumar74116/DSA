//compareTo()
//compare two String lexicographically
// return 
// 0 --> of String are equal
// <0 -- > First comes before seconf String
// >0 --> First comes after second
// comparision is based on unicode values

public class CompareTo 
{
    public static void main(String[] args)
    {
        
        String name = "Bengaluru";
        String name2 = "Mangaluru";

        System.out.println(name.compareTo(name2));

        // 3 outputs: 0,-,+

        //Both are equal output 0.
        String s1 = "Java";
        String s2 = "Java";
        System.out.println(s1.compareTo(s2));

        //negative , when first string small
        s1 = "Apple";
        s2 = "Banana";
        System.out.println(s1.compareTo(s2));

        //Positive , when first string big
        s1 = "Banana";
        s2 = "Apple";
        System.out.println(s1.compareTo(s2));

        //case sensitive 
        s1 = "Apple";
        s2 = "apple";
        System.out.println(s1.compareTo(s2));

        // compare 
        s1 = "365";
        s2 = "366";
        int result = s1.compareTo(s2);
        System.out.println(result);

        //small letter
        s1 = "appl";
        s2 = "apple";
        System.out.println(s1.compareTo(s2));

        





    }
    
}
