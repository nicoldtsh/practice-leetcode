public class BestTimetoBuyandSellStock {

  public static int maxProfit(int[] prices) {
    int res = 0;
    int r = 1;
    int l = 0;

    while (r < prices.length) {
      if (prices[l] < prices[r]) {
        res = Math.max(prices[r] - prices[l], res);
        r++;
      } else {
        l = r;
        r++;
      }
    }

    return res;
  }

  public static void main(String[] args) {
    System.out.println(maxProfit(new int[] {1, 2, 4, 2, 5, 7, 2, 4, 9, 0, 9}));
  }
}
