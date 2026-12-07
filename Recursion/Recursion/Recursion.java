package Recursion;

public class Recursion {
    public static void main(String[] args)
    {
        printNumberIncre(5);
    }

    public static void printNumberIncre(int value)
    {
        //termination condition 
        System.out.println(value);
        printNumberIncre(value-1);

    }
}
