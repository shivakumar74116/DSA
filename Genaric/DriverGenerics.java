public class DriverGenerics {
    public static void main(String[] args) {
        StackGenaric<Integer> mystack = new StackGenaric<>(10);
        
        mystack.push(5);
        mystack.push(6);
        Integer a = mystack.peek(2);
        System.out.println(a);
        System.out.println(mystack.peek(3));

        StackGenaric<String> myStackStr = new StackGenaric<>(10);
        myStackStr.push("algo");
        System.out.println(myStackStr.peek(2));

        Box<Integer> myBox = new Box<>(10);
        myBox.set(10);
        System.out.println(myBox.get());

        Pair<String, Integer> myPair = new Pair<>("algo", 365);
        System.out.println(myPair.toString());

        


        

    } 
}
