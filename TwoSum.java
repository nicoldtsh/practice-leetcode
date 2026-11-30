import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

  public static void main(String[] args) {
    int[] nums = {2,7,11,15};
    int target = 9;
    HashMap<Integer, Integer> numMap = new HashMap<>();
    
    for (int i = 0; i < nums.length; i++) {
      if (numMap.containsKey(nums[i])) {
        System.out.println(Arrays.toString(new int[] {numMap.get(nums[i]), i}));
        return;
      }

      numMap.put(target - nums[i], i);
    }

  }
}
