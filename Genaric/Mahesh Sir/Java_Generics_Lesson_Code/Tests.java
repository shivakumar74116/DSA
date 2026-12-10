import java.util.*;

public class Tests {
    static int passed = 0, failed = 0;

    static void check(String name, Object expected, Object actual) {
        if (Objects.equals(expected, actual)) { passed++; }
        else { failed++; System.out.println("FAIL " + name + ": expected " + expected + " got " + actual); }
    }

    static boolean throwsType(Runnable action, Class<? extends Throwable> type) {
        try { action.run(); return false; } catch (Throwable t) { return type.isInstance(t); }
    }

    public static void main(String[] args) {
        // Box
        Box<String> box = new Box<>("a");
        check("box get", "a", box.get());
        box.set("b");
        check("box set", "b", box.get());
        check("box empty", true, new Box<Integer>(null).isEmpty());
        check("box toString", "Box[b]", box.toString());
        // ObjectBox crash
        check("objectbox cce", true, throwsType(() -> Section2_Problem.readNameFromBox(new ObjectBox(42)), ClassCastException.class));
        // Pair
        Pair<String, Integer> p = new Pair<>("Asha", 101);
        check("pair swap", "(101, Asha)", p.swap().toString());
        Pair<Integer, Integer> mm = Section4_Pair.findMinAndMax(new int[]{67, 91, 45, 78});
        check("min", 45, mm.getKey()); check("max", 91, mm.getValue());
        check("minmax single", "(5, 5)", Section4_Pair.findMinAndMax(new int[]{5}).toString());
        check("minmax negatives", "(-9, -1)", Section4_Pair.findMinAndMax(new int[]{-1, -9, -3}).toString());
        // Generic methods
        check("getFirst", "x", Section5_GenericMethods.getFirst(new String[]{"x", "y"}));
        check("getFirst empty", null, Section5_GenericMethods.getFirst(new String[0]));
        check("getFirst null", null, Section5_GenericMethods.getFirst((String[]) null));
        String[] arr = {"a", "b", "c"};
        Section5_GenericMethods.swap(arr, 0, 2);
        check("swap", "[c, b, a]", Arrays.toString(arr));
        check("count", 2, Section5_GenericMethods.countOccurrences(new Integer[]{1, 2, 1}, 1));
        check("count null", 1, Section5_GenericMethods.countOccurrences(new String[]{null, "a"}, null));
        // Bounded
        check("sum ints", 203.0, Section6_Bounded.sum(new Integer[]{67, 91, 45}));
        check("sum empty", 0.0, Section6_Bounded.sum(new Integer[0]));
        check("findMax ints", 91, Section6_Bounded.findMax(new Integer[]{67, 91, 45}));
        check("findMax strings", "Ravi", Section6_Bounded.findMax(new String[]{"Ravi", "Asha", "Kiran"}));
        check("findMax negatives", -1, Section6_Bounded.findMax(new Integer[]{-5, -1, -9}));
        check("findMax dup", 7, Section6_Bounded.findMax(new Integer[]{7, 7}));
        check("findMax empty", true, throwsType(() -> Section6_Bounded.findMax(new Integer[0]), IllegalArgumentException.class));
        check("findMax students", "Asha (91)", Section6_Bounded.findMax(new RankedStudent[]{new RankedStudent("Ravi", 78), new RankedStudent("Asha", 91), new RankedStudent("Kiran", 85)}).toString());
        check("numberbox", true, new NumberBox<>(5.5).isGreaterThan(new NumberBox<>(5)));
        // Wildcards
        check("countNonNull", 2, Section7_Wildcards.countNonNull(Arrays.asList("a", null, "b")));
        check("sumAll", 29.75, Section7_Wildcards.sumAll(List.of(9.5, 20.25)));
        List<Object> objs = new ArrayList<>();
        Section7_Wildcards.addFirstN(objs, 3);
        check("addFirstN", "[1, 2, 3]", objs.toString());
        List<Number> nums = new ArrayList<>();
        Section7_Wildcards.copy(List.of(1, 2), nums);
        Section7_Wildcards.copy(List.of(3.5), nums);
        check("copy", "[1, 2, 3.5]", nums.toString());
        // Repository
        Repository<String, String> repo = new InMemoryRepository<>();
        repo.save("BLR", "Bengaluru");
        check("repo find", "Bengaluru", repo.findById("BLR"));
        check("repo missing", null, repo.findById("X"));
        check("repo count", 1, repo.count());
        check("stringboxv2", 8, new StringBoxV2("generics").length());
        // Stack
        GenericStack<Integer> s = new GenericStack<>();
        check("stack empty", true, s.isEmpty());
        check("pop empty throws", true, throwsType(s::pop, NoSuchElementException.class));
        check("peek empty throws", true, throwsType(s::peek, NoSuchElementException.class));
        s.push(1); s.push(2); s.push(3);
        check("stack pop", 3, s.pop());
        check("stack peek", 2, s.peek());
        check("stack size", 2, s.size());
        check("balanced 1", true, Section10_Capstone.isBalanced("{[()]}"));
        check("balanced 2", false, Section10_Capstone.isBalanced("([)]"));
        check("balanced empty", true, Section10_Capstone.isBalanced(""));
        check("balanced close first", false, Section10_Capstone.isBalanced(")("));
        check("balanced open left", false, Section10_Capstone.isBalanced("(("));
        // Linked list
        GenericLinkedList<String> list = new GenericLinkedList<>();
        check("list empty str", "[]", list.toString());
        check("get empty throws", true, throwsType(() -> list.get(0), IndexOutOfBoundsException.class));
        list.addFirst("b"); list.addLast("c"); list.addFirst("a");
        check("list str", "[a -> b -> c]", list.toString());
        check("list get", "c", list.get(2));
        check("list size", 3, list.size());
        check("list contains", true, list.contains("b"));
        check("list not contains", false, list.contains("z"));
        StringBuilder sb = new StringBuilder();
        for (String x : list) sb.append(x);
        check("iterate", "abc", sb.toString());
        check("get -1 throws", true, throwsType(() -> list.get(-1), IndexOutOfBoundsException.class));

        System.out.println("Passed " + passed + ", failed " + failed);
        if (failed > 0) System.exit(1);
    }
}
