public class Compare 
{
    void printCompareWithElements(int[] array)
    {
        for(int i = 0; i < array.length; i++)
        {
            for(int j = 0; j < array.length; j++)
            {
                if(array[i] == array[j])
                {
                    System.out.println(array[i]+" = "+array[j]);
                }
                if(array[i] < array[j])
                {
                    System.out.println(array[i]+" < "+array[j]);
                }
                if(array[i] > array[j])
                {
                    System.out.println(array[i]+" > "+array[j]);
                }
            }
            System.out.println("\t");
        }
    }
    public static void main(String[] args)
    {
        int[] array = {10,20,30,40};
        Compare com = new Compare();
        com.printCompareWithElements(array);
    }
    
}
