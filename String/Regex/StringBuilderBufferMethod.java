public class StringBuilderBufferMethod 
{
    public static void main(String[] args)
    {
        demoAppend();

    }

    //1) append()
    //adds text at the end
    public static void demoAppend()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.append("Programming");
        System.out.println(sb);
    }

    //2) insert() --> insert text at specified index
    public static void demoInsert()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.insert(1,"a");
        System.out.println(sb);
    }

    //3 delete() --> deletes char from begin to end -1
    public static void demoDelete()
    {
        StringBuilder sb = new StringBuilder("Java Programming");
        sb.delete(4,16);
        System.out.println(sb);
    }

    //4) replace()--> replace char
    public static void demoReplace()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.replace(0,4,"python");
        System.out.println(sb);
    }

    //5 reverse()--> reverse
    public static void demoReverse()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.reverse();
        System.out.println(sb);
    }

    //6 capacity()
    public static void demoCapacity()
    {
        StringBuilder sb = new StringBuilder("Java");
        System.out.println("capacity: "+sb.capacity());
    }

    //7) ensureCapacity()
    public static void demoensureCapacity()
    {
        StringBuilder sb = new StringBuilder();
        sb.ensureCapacity(50);
        System.out.println("capacity: "+sb.capacity());
    }

    //8) setCharAt()
    public static void demoSetCharAt()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.setCharAt(0,'k');
        System.out.println(sb);
    }

    //9 setLength()
    public static void demoSetLength()
    {
        StringBuilder sb = new StringBuilder("Programming");
        sb.setLength(7);
        System.out.println(sb);
    }

    //10) subString
    //11) toString


    //Methods for String buffer
    //1) append()
    //2) reverse()






    
}
