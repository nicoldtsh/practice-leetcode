import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
  public static int longestConsecutive(int[] nums) {

    if (nums.length == 0) {
      return 0;
    }

    int res = 1;
    HashSet<Integer> intSet = new HashSet<>();

    for (int num : nums) {
      intSet.add(num);
    }

    for (int num : intSet) {
      if (!(intSet.contains(num - 1))) {
        int length = 1;
        while (intSet.contains(num + length)) {
          length++;
        }
        res = Math.max(length, res);
      }
    }
    return res;
  }

  public static void main(String[] args) {
    System.out.println(longestConsecutive(new int[] {100, 4, 200, 1, 3, 2}));
  }
}
