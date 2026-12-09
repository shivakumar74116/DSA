public class Section4_Pair {
    static Pair<Integer, Integer> findMinAndMax(int[] numbers) {
        int smallest = numbers[0];
        int largest = numbers[0];
        for (int number : numbers) {
            if (number < smallest) {
                smallest = number;
            }
            if (number > largest) {
                largest = number;
            }
        }
        Pair<Integer, Integer> minAndMax = new Pair<>(smallest, largest);
        return minAndMax;
    }

    public static void main(String[] args) {
        Pair<String, Integer> rollNumber = new Pair<>("Asha", 101);
        Pair<Integer, String> reversed = rollNumber.swap();
        System.out.println(rollNumber + " -> " + reversed);    // (Asha, 101) -> (101, Asha)

        int[] marks = {67, 91, 45, 78};
        Pair<Integer, Integer> result = findMinAndMax(marks);
        System.out.println("min=" + result.getKey() + " max=" + result.getValue()); // min=45 max=91
    }
}
