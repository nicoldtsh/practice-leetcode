import java.util.Arrays;

public class ProductofArrayExceptSelf {

  public static int[] productExceptSelf(int[] nums) {

    int[] res = new int[nums.length];

    res[0] = 1;
    for (int i = 1; i < nums.length; i++) {
      res[i] = nums[i - 1] * res[i - 1];
    }

    int suffix = 1;
    for (int i = nums.length - 1; i >= 0; i--) {
      res[i] *= suffix;
      suffix *= nums[i];
    }

    return res;
  }

  public static void main(String[] args) {
    productExceptSelf(new int[] {1, 2, 3, 4});
  }
}
