// problem : Decode compress String
// Input : a3b4c2
// outpt : aaabbbbcc
//Assumption: Every char is followed by String
//use String Builder : Bcoz we dont know Size of the output
//Tc: 
//Sc: 
public class DecodeComString 
{
    public static void main(String[] args)
    {
        testdecode("a3b4c2");
        testdecode("x1y5");
        testdecode("m2n3");
    }

    //test method
    public static void testdecode(String input)
    {
        System.out.println("Input"+input);
        System.out.println("OutPut"+decode(input));
    }

    //Decode Method
    public static String decode(String input)
    {
        StringBuilder answer = new StringBuilder();

        for(int i = 0; i < input.length(); i = i+2)
        {
            //Read Chars
            char currentCharacter = input.charAt(i);

            //Read Digit
            int number = input.charAt(i+1) - '0'; // parsing -- converting one format to other
            // number = number * 10 + (input.charAt(i) - '0') many digit 

            //Parsing : //int number  = '3' - '0' // 51 - 48 = 3

            //append
            for(int count = 1; count <= number; count++)
            {
                answer.append(currentCharacter);
            }
        }
        return answer.toString();
    }
    
}
