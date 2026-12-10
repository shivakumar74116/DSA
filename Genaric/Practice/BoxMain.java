public class BoxMain 
{
    public static void main(String[] args)
    {
        Box<Integer> val = new Box<>(100);
        System.out.println(val.get());
        val.set(200);
        System.out.println(val.get());
        System.out.println(val.toString());
    }
    
}
