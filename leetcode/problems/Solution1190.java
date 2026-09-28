package leetcode.problems;

/*
1190. 反转每对括号间的子串
给出一个字符串 s（仅含有小写英文字母和括号）。
请你按照从括号内到外的顺序，逐层反转每对匹配括号中的字符串，并返回最终的结果。
注意，您的结果中 不应 包含任何括号。
 */
class Solution1190 {
    public static void main(String[] args) {
        // String s = "(ed(et(oc))el)";
        String s = "(u(love)i)";
        String s1 = new Solution1190().reverseParentheses(s);
        System.out.println(s1);
    }


    public String reverseParentheses(String s) {
        char[] ca = s.toCharArray();
        int n = s.length();
        int[] links = new int[n];
        int[] st = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            char ch = ca[i];
            if (ch == '(') {
                st[++top] = i;
            } else if (ch == ')') {
                int j = st[top--];
                links[i] = j;
                links[j] = i;
            }
        }
        StringBuilder sb = new StringBuilder();
        int step = 1;
        for (int i = 0; i < n; i += step) {
            char ch = ca[i];
            if (ch == '(' || ch == ')') {
                i = links[i];
                step = -step;
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    private int aI = 0;

    public String reverseParentheses2(String s) {
        char[] ca = s.toCharArray();
        return f(ca).toString();
    }

    private StringBuilder f(char[] ca) {
        StringBuilder sb = new StringBuilder();
        while (aI < ca.length) {
            char ch = ca[aI];
            aI++;
            if (ch == ')') {
                return sb.reverse();
            }
            if (ch == '(') {
                sb.append(f(ca));
            } else {
                sb.append(ch);
            }
        }
        return sb;
    }


    public String reverseParentheses1(String s) {
        int l = s.length();
        char[] ca = s.toCharArray();
        for (int left = 0, right = 0; left < l && right < l; ) {
            if (ca[left] == '(' && ca[right] == ')') {
                int l1 = left + 1;
                int r1 = right - 1;
                while (l1 < r1) {
                    if (ca[l1] == '_') {
                        l1++;
                        continue;
                    }
                    if (ca[r1] == '_') {
                        r1--;
                        continue;
                    }
                    char tmp = ca[l1];
                    ca[l1] = ca[r1];
                    ca[r1] = tmp;
                    l1++;
                    r1--;
                }
                ca[left] = '_';
                ca[right] = '_';
                return reverseParentheses(new String(ca));
            } else if (ca[right] == '(') {
                left = right;
                right++;
            } else if (ca[left] == '(') {
                right++;
                continue;
            } else {
                left++;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (char c : ca) {
            if (c != '_') {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
