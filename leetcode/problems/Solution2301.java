package leetcode.problems;

/*
2301. 替换字符后匹配
给你两个字符串 s 和 sub 。同时给你一个二维字符数组 mappings ，其中 mappings[i] = [oldi, newi] 表示你可以将 sub 中任意数目的 oldi 字符替换为 newi 。
sub 中每个字符 不能 被替换超过一次。
如果使用 mappings 替换 0 个或者若干个字符，可以将 sub 变成 s 的一个子字符串，请你返回 true，否则返回 false 。
一个 子字符串 是字符串中连续非空的字符序列。
 */
class Solution2301 {
    public static void main(String[] args) {
        String s = "fool3e7bar";
        String sub = "leet";
        char[][] mappings = new char[][]{{'e', '3'}, {'t', '7'}, {'t', '8'}};
        new Solution2301().matchReplacement(s, sub, mappings);
    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean['z' + 1]['z' + 1];
        for (char[] p : mappings) {
            canReplace[p[0]][p[1]] = true;
        }
        char[] chars = s.toCharArray();
        char[] subChars = sub.toCharArray();
        // 枚举 chars 的长为 subChars.length 的子串
        next:
        for (int i = 0; i < chars.length - subChars.length; i++) {
            for (int j = 0; j < subChars.length; j++) {
                char ch = chars[i + j];
                // 如果 subChars[j] 不是 ch, 看能否通过 mappings 变成 ch
                if (subChars[j] != ch && !canReplace[subChars[j]][ch]) {
                    continue next;
                }
            }
            return true;
        }
        return false;
    }

}
