import java.util.HashMap;

public class ContainsDuplicate {
  public static boolean Solution(int[] nums) {

    HashMap<Integer, Integer> numsMap = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {
      if (numsMap.containsKey(nums[i])) {
        return true;
      }

      numsMap.put(nums[i], i);
    }

    return false;

  }

  public static void main(String[] args) {
    System.out.println(Solution(new int[] {1, 2, 3, 4}));
  }
}
