public class BalancedParanthesis 
{
    public static void main(String[] args)
    {
        String s = "[{[({})]}}";
        System.out.println(isBalanced(s));
    }

    public static boolean isBalanced(String s)
    {
        int top = -1;
        int size = s.length();
        char[] stack = new char[size];
        for(int i = 0; i < s.length(); i++)
        {
            char ch = s.charAt(i);

            if(ch == '(' || ch == '[' || ch == '{')
            {
                if(top == size-1)
                {
                    return false;
                }
                top++;
                stack[top] = ch;
            }
            else
            {
                if(top == -1)
                {
                    return false;
                }

                if(ch == ')' && stack[top] == '(' ||
                ch == ']' && stack[top] == '[' ||
                ch == '}' && stack[top] == '{')
                {
                    top--;
                }
                else
                {
                    return false;
                }
                
            }
             
        }

        return top == - 1;
    }
    
}
