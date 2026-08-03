package leetcode.problems;

class Solution3775 {
    public static void main(String[] args) {
        // String s = "cat and mice";
        // String s = "book is nice";
        String s = "banana healthy";
        String s1 = new Solution3775().reverseWords(s);
        System.out.println(s1);
    }

    public String reverseWords(String s) {
        String[] split = s.split(" ");
        int count = count(split[0]);
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < split.length; i++) {
            sb.setLength(0);
            if (count(split[i]) == count) {
                split[i] = sb.append(split[i]).reverse().toString();
            }
        }
        return String.join(" ", split);
    }

    private int count(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if ("aeiou".indexOf(s.charAt(i)) >= 0) {
                count++;
            }
        }
        return count;
    }


    public String reverseWords1(String s) {
        String[] split = s.split(" ");
        int count = count1(split[0]);
        StringBuilder sb = new StringBuilder();
        sb.append(split[0]).append(" ");
        for (int i = 1; i < split.length; i++) {
            if (count1(split[i]) == count) {
                split[i] = reverse1(split[i]);
            }
            sb.append(split[i]).append(" ");
        }
        return sb.toString().trim();
    }

    private String reverse1(String s) {
        char[] ca = s.toCharArray();
        for (int left = 0, right = s.length() - 1; left < right; left++, right--) {
            char temp = ca[left];
            ca[left] = ca[right];
            ca[right] = temp;
        }
        return new String(ca);
    }

    private int count1(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        return count;
    }
}
