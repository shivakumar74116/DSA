public class PairMainDrive 
{
    public static void main(String[] args)
    {
        Pairs<Integer,String> p = new Pairs<>(10,"Shivu");
        System.out.println(p.getKey());
        System.out.println(p.getValue());
        System.out.println(p.toswapped());
        System.out.println(p.toString());
    }
    
}
