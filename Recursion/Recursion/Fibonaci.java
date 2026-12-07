package Recursion;

public class Fibonaci {
    public static void main(String[] args)
    {
        int a = 1;
        int b = 1;
        int n = 5;
        System.out.println(a);
        System.out.println(b );
        fibonaci(a,b,n);

        
    }

    static void fibonaci(int a, int b,int n)
    {

        if(n == 0)
        {
            return; 
        }

        int c = a + b;
        System.out.println(c);
        fibonaci(b,c,n-1);
        

    }
}
