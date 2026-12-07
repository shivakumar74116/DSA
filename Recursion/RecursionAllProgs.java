class RecursionBasics
{
    //=========================================================
    // Program 1
    // Purpose : Print numbers from 1 to N
    // Concept : Work BEFORE recursive call
    //=========================================================
    public static void print1ToN(int n)
    {
        if(n > 5)
        {
            return;
        }

        System.out.println(n);

        print1ToN(n + 1);
    }

    //=========================================================
    // Program 2
    // Purpose : Print numbers from N to 1
    // Concept : Basic recursion
    //=========================================================
    public static void printNTo1(int n)
    {
        if(n == 0)
        {
            return;
        }

        System.out.println(n);

        printNTo1(n - 1);
    }

    //=========================================================
    // Program 3
    // Purpose : Understand Going Down and Coming Up
    // Concept : Stack Creation & Stack Unwinding
    //=========================================================
    public static void downAndUp(int n)
    {
        if(n == 0)
        {
            return;
        }

        System.out.println("Down : " + n);

        downAndUp(n - 1);

        System.out.println("Up   : " + n);
        System.out.println("r   : " + n);
        
    }

    //=========================================================
    // Program 4
    // Purpose : Print 1 to N using RETURN journey
    // Concept : Work AFTER recursive call
    //=========================================================
    public static void printAscending(int n)
    {
        if(n == 0)
        {
            return;
        }

        printAscending(n - 1);

        System.out.println(n); 
    }

    //=========================================================
    // Program 5
    // Purpose : Count how many function calls are created
    // Concept : Every recursive call creates one stack frame
    //=========================================================
    static int count = 0;

    public static void countCalls(int n)
    {
        count++;

        if(n == 0)
        {
            return;
        }

        countCalls(n - 1);
    }

    //=========================================================
    // Program 6
    // Purpose : Sum of first N numbers
    // Concept : Returning values
    //=========================================================
    public static int sum(int n)
    {
        if(n == 1)
        {
            return 1;
        }

        return n + sum(n - 1);
    }

    //=========================================================
    // Program 7
    // Purpose : Find Factorial
    // Concept : Multiplication while returning
    //=========================================================
    public static int factorial(int n)
    {
        if(n == 1)
        {
            return 1;
        }

        return n * factorial(n - 1);
    }

    //=========================================================
    // Program 8
    // Purpose : Calculate a^b
    // Concept : Multiple parameters in recursion
    //=========================================================
    public static int power(int a, int b)
    {
        if(b == 0)
        {
            return 1;
        }

        return a * power(a, b - 1);
    }

    //=========================================================
    // Program 9
    // Purpose : Sum of digits
    // Concept : Divide problem into smaller problems
    //=========================================================
    public static int sumOfDigits(int n)
    {
        if(n == 0)
        {
            return 0;
        }

        return (n % 10) + sumOfDigits(n / 10);
    }

    //=========================================================
    // Program 10
    // Purpose : Reverse a number
    // Concept : Recursion + Global Variable
    //=========================================================
    static int reverse = 0;

    public static void reverseNumber(int n)
    {
        if(n == 0)
        {
            return;
        }

        reverse = reverse * 10 + (n % 10);

        reverseNumber(n / 10);
    }

    //=========================================================
    // Driver Method
    // Uncomment ONE program at a time while teaching.
    //=========================================================
    public static void main(String[] args)
    {
        // Program 1
        //print1ToN(1);

        //Program 2
        //printNTo1(5);

        // Program 3
         downAndUp(3);

        // Program 4
        //printAscending(5);

        // Program 5
        // countCalls(5);
        // System.out.println("Function Calls = " + count);
        

        // Program 6
        //System.out.println(sum(5));

        // Program 7
        //System.out.println(factorial(5));

        // Program 8
        //System.out.println(power(2,5));

        // Program 9
        //System.out.println(sumOfDigits(456));

        // Program 10
        
        // reverseNumber(12345);
        // System.out.println(reverse);
        
    }
}