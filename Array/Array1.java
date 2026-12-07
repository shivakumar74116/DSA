public class Array1
{
    public static void main(String[] args)
    {
        int Marks[] = {10, 20, 30, 40};
        
        // System.out.println(Marks[0]);
        // System.out.println(Marks[1]);
        // System.out.println(Marks[2]);
        // System.out.println(Marks[3]);

        for(int i = 0; i<Marks.length; i++)
        {
            // change data
            Marks[2] = 100;
            System.out.println(Marks[i]);


        }
        

    }
}