import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
  public static List<List<Integer>> threeSum(int[] nums) {

    Arrays.sort(nums);
    List<List<Integer>> res = new ArrayList<>();

    for (int i = 0; i < nums.length; i++) {
      if (nums[i] > 0) {
        break;
      }

      if (i > 0 && nums[i] == nums[i - 1]) {
        continue;
      }

      int leftIdx = i + 1;
      int rightIdx = nums.length - 1;

      while (leftIdx < rightIdx) {
        int sum = nums[i] + nums[leftIdx] + nums[rightIdx];

        if (sum > 0) {
          rightIdx--;
        } else if (sum < 0) {
          leftIdx++;
        } else {
          res.add(Arrays.asList(nums[i], nums[leftIdx], nums[rightIdx]));
          leftIdx++;
          rightIdx--;
          while (leftIdx < rightIdx && nums[leftIdx] == nums[leftIdx - 1]) {
            leftIdx++;
          } ;
        }
      }
    }
    return res;

  }

  public static void main(String[] args) {
    System.out.println(threeSum(new int[] {-1, 0, 1, 2, -1, -4}));
  }
}
