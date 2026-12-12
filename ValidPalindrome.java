public class ValidPalindrome {

  // regex
  // String newS = s.replaceAll("[^a-zA-Z0-9]", "").toUpperCase();

  // String Builder
  public static boolean isPalindrome1(String s) {
    StringBuilder newStr = new StringBuilder();

    for (char c : s.toCharArray()) {
      if (Character.isLetterOrDigit(c)) {
        newStr.append(Character.toLowerCase(c));
      }
    }

    return newStr.toString().equals(newStr.reverse().toString());
  }

  public static boolean isPalindrome2(String s) {

    int l = 0;
    int r = s.length() - 1;

    while (l < r) {
      while (l < r && !isAlphaNum(s.charAt(l))) {
        l++;
      }

      while (l < r && !isAlphaNum(s.charAt(r))) {
        r--;
      }

      if (Character.toLowerCase(s.charAt(l)) != Character
          .toLowerCase(s.charAt(r))) {
        return false;
      }

      l++;
      r--;
    }
    return true;
  }

  public static boolean isAlphaNum(char c) {
    return ( //
    c >= 'a' && c <= 'z' || //
        c >= 'A' && c <= 'Z' || //
        c >= '0' && c <= '9' //
    );
  }


  public static void main(String[] args) {
    System.out.println(isPalindrome1("A man, a plan, a canal: Panama"));
  }
}
