// Section 10: Using our own generic data structures
public class Section10_Capstone {

    // Classic use of a stack: check if brackets are balanced
    static boolean isBalanced(String expression) {
        GenericStack<Character> openBrackets = new GenericStack<>();
        for (char symbol : expression.toCharArray()) {
            if (symbol == '(' || symbol == '[' || symbol == '{') {
                openBrackets.push(symbol);
            } else if (symbol == ')' || symbol == ']' || symbol == '}') {
                if (openBrackets.isEmpty()) {
                    return false;
                }
                char lastOpen = openBrackets.pop();
                boolean pairMatches = (lastOpen == '(' && symbol == ')')
                        || (lastOpen == '[' && symbol == ']')
                        || (lastOpen == '{' && symbol == '}');
                if (!pairMatches) {
                    return false;
                }
            }
        }
        boolean balanced = openBrackets.isEmpty();
        return balanced;
    }

    public static void main(String[] args) {
        GenericStack<String> browserHistory = new GenericStack<>();
        browserHistory.push("home");
        browserHistory.push("courses");
        browserHistory.push("generics");
        System.out.println(browserHistory.pop());     // generics
        System.out.println(browserHistory.peek());    // courses
        System.out.println(browserHistory.size());    // 2

        System.out.println(isBalanced("{[()]}"));     // true
        System.out.println(isBalanced("([)]"));       // false
        System.out.println(isBalanced(""));           // true (edge case)

        GenericLinkedList<Student> batch = new GenericLinkedList<>();
        batch.addLast(new Student("Asha", 91));
        batch.addLast(new Student("Ravi", 78));
        batch.addFirst(new Student("Kiran", 85));
        System.out.println(batch);                    // [Kiran (85) -> Asha (91) -> Ravi (78)]

        for (Student student : batch) {               // works because we implemented Iterable<T>
            System.out.print(student.getName() + " ");
        }
        System.out.println();                         // Kiran Asha Ravi
    }
}
