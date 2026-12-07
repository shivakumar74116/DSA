public class Q18_ValidParanthesis 
{
    public static void main(String[] args)
    {
        String s = "()[]{}";
        System.out.println(isValid(s));
    }

    static boolean isValid(String s)
    {
        StringBuilder sb = new StringBuilder(s);
        int size = s.length();
        int top = -1;
        char[] stack = new char[size];

        for(int i = 0; i < sb.length(); i++)
        {
            char ch = sb.charAt(i);

            //Check opening braket
            if(ch == '(' || ch == '[' || ch == '{')
            {
                top++;
                stack[top] = ch;
            }
            
            //check closing Braket
            else
            {
                if(top == -1)
                {
                    return false;
                }
                
                if(ch == ')' && stack[top] == '('||
                    ch == ']' && stack[top] == '[' ||
                    ch == '}' && stack[top] == '{'
                )
                {
                    top--;
                }
                else
                {
                    return false;
                }
            }
            
        }
        if(top == -1)
        {
            return true;
        }
        return false;
    }
    
}
