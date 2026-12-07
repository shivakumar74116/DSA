public class StringToInt 
{
    public static void main(String[] args)
    {
        String[] ops = {"5","2","C","D","+"};
        System.out.println(calPoints(ops));
        
    }

    static int calPoints(String[] ops)
    {
        int size = ops.length;
        int top = -1;
        int[] stack = new int[size];

        for(int i = 0; i < ops.length; i++)
        {
            if(ops[i].matches("-?\\d+"))
            {
                int value = Integer.parseInt(ops[i]);
                top++;
                stack[top] = value;
            }

            if(ops[i].equals("C"))
            {
                
                top--;
            }

            if(ops[i].equals("D"))
            {
                int value = stack[top]*2;
                top++;
                stack[top] = value;
            }

            if(ops[i].equals("+"))
            {
                
                int a = stack[top];
                
                int b = stack[top-1];

                int value = a + b;
                top++;
                stack[top] = value;
            }
        }

        int sum = 0;
        for(int i = top; i >= 0; i--)
        {
            sum = sum + stack[i];
        }
        return sum;
    }
    
}
