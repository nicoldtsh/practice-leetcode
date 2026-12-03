import java.util.HashMap;

public class ValidAnagram {

  public static boolean isAnagram1(String s, String t) {
    HashMap<Character, Integer> sMap = new HashMap<>();
    HashMap<Character, Integer> tMap = new HashMap<>();

    if (s.length() != t.length()) {
      return false;
    }

    for (int i = 0; i < s.length(); i++) {
      sMap.put(s.charAt(i), sMap.getOrDefault(s.charAt(i), 0) + 1);
      tMap.put(t.charAt(i), tMap.getOrDefault(t.charAt(i), 0) + 1);
    }

    return sMap.equals(tMap);
  }

  public static boolean isAnagram2(String s, String t) {
    int[] arr = new int[26];

    if (s.length() != t.length()) {
      return false;
    }

    for (int i = 0; i < s.length(); i++) {
      arr[s.charAt(i) - 'a']++;
      arr[t.charAt(i) - 'a']--;
    }

    for (int i : arr) {
      if (i != 0) {
        return false;
      }
    }

    return true;
  }

  public static void main(String[] args) {
    System.out.println(isAnagram1("anagram", "nagaram"));
    System.out.println(isAnagram2("anagram", "nagaram"));
  }
}
