import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class TopKFrequentElements {
  public static int[] topKFrequent1(int[] nums, int k) {
    // Sorting

    HashMap<Integer, Integer> freqMap = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {
      freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 0) + 1);
    }

    List<int[]> count = new ArrayList<>();

    for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
      count.add(new int[] {entry.getValue(), entry.getKey()});
    }

    count.sort((a, b) -> b[0] - a[0]);

    int[] res = new int[k];

    for (int i = 0; i < k; i++) {
      res[i] = count.get(i)[1];
    }

    return res;
  }

  public static int[] topKFrequent2(int[] nums, int k) {
    // Min-Heap
    HashMap<Integer, Integer> freqMap = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {
      freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 0) + 1);
    }

    PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
    for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
      heap.offer(new int[] {entry.getValue(), entry.getKey()});
      // When the heap > k, remove the smallest element
      // heap size always = k
      if (heap.size() > k) {
        heap.poll();
      }
    }

    int[] res = new int[k];
    for (int i = 0; i < k; i++) {
      res[i] = heap.poll()[1];
    }
    return res;
  }

  public static int[] topKFrequent3(int[] nums, int k) {
    // Bucket Sort
    HashMap<Integer, Integer> freqMap = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {
      freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 0) + 1);
    }

    List<Integer>[] count = new List[nums.length + 1];

    for (int i = 0; i < count.length; i++) {
      count[i] = new ArrayList<>();
    }

    for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
      count[entry.getValue()].add(entry.getKey());
    }

    int[] res = new int[k];
    int idx = 0;
    for (int i = count.length - 1; i > 0 && idx < k; i--) {
      for (int n : count[i]) {
        res[idx] = n;
        idx++;
        if (idx == k) {
          return res;
        }
      }

    }
    return res;
  }

  public static void main(String[] args) {
    System.out.println(Arrays
        .toString(topKFrequent1(new int[] {1, 2, 1, 2, 1, 2, 3, 1, 3, 2}, 2)));

    System.out.println(Arrays
        .toString(topKFrequent2(new int[] {1, 2, 1, 2, 1, 2, 3, 1, 3, 2}, 2)));

    System.out.println(Arrays
        .toString(topKFrequent3(new int[] {1, 2, 1, 2, 1, 2, 3, 1, 3, 2}, 2)));

  }
}
