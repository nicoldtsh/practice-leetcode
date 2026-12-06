import java.rmi.server.ServerRef;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GroupAnagrams {

  public static List<List<String>> groupAnagrams1(String[] strs) {
    HashMap<String, List<String>> res = new HashMap();

    for (String s : strs) {
      char[] arr = s.toCharArray();
      Arrays.sort(arr);
      String key = new String(arr);
      res.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
    }

    return new ArrayList<>(res.values());
  }

  public static List<List<String>> groupAnagrams2(String[] strs) {
    HashMap<String, List<String>> res = new HashMap();

    for (String s : strs) {
      int[] charArr = new int[26];
      for (char c : s.toCharArray()) {
        charArr[c - 'a']++;
      }

      String key = Arrays.toString(charArr);
      res.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
    }

    return new ArrayList<>(res.values());
  }

  public static void main(String[] args) {
    System.out.println(groupAnagrams1(
        new String[] {"eat", "tea", "tan", "ate", "nat", "bat"}));
    System.out.println(groupAnagrams2(
        new String[] {"eat", "tea", "tan", "ate", "nat", "bat"}));

  }
}
