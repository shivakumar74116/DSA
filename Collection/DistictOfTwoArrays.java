import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class DistictOfTwoArrays {

    public static void main(String[] args) {

        ArrayList<Integer> num1 = new ArrayList<>();
        num1.add(1);
        num1.add(2);
        num1.add(3);

        ArrayList<Integer> num2 = new ArrayList<>();
        num2.add(2);
        num2.add(4);
        num2.add(6);

        List<List<Integer>> result = findDifference(num1, num2);

        System.out.println(result);
    }

    public static List<List<Integer>> findDifference(
            ArrayList<Integer> nums1, ArrayList<Integer> nums2) {

        List<List<Integer>> answer = new ArrayList<>();

        ArrayList<Integer> result = new ArrayList<>();
        ArrayList<Integer> result2 = new ArrayList<>();

        HashSet<Integer> list1 = new HashSet<>(nums1); 

        HashSet<Integer> list2 = new HashSet<>(nums2);

        for (int num : list1) {
            if (!list2.contains(num)) {
                result.add(num);
            }
        }

        for (int num : list2) {
            if (!list1.contains(num)) {
                result2.add(num);
            }
        }

        answer.add(result);
        answer.add(result2);

        return answer;
    }
}