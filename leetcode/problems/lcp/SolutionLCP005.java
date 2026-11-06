package leetcode.problems.lcp;

import java.util.ArrayList;
import java.util.Arrays;

/*
LCP 05. 发 LeetCoin
力扣决定给一个刷题团队发LeetCoin作为奖励。同时，为了监控给大家发了多少LeetCoin，力扣有时候也会进行查询。
该刷题团队的管理模式可以用一棵树表示：
  团队只有一个负责人，编号为1。除了该负责人外，每个人有且仅有一个领导（负责人没有领导）；
  不存在循环管理的情况，如A管理B，B管理C，C管理A。
力扣想进行的操作有以下三种：
  给团队的一个成员（也可以是负责人）发一定数量的LeetCoin；
  给团队的一个成员（也可以是负责人），以及他/她管理的所有人（即他/她的下属、他/她下属的下属，……），发一定数量的LeetCoin；
  查询某一个成员（也可以是负责人），以及他/她管理的所有人被发到的LeetCoin之和。
输入：
  N表示团队成员的个数（编号为1～N，负责人为1）；
  leadership是大小为(N - 1) * 2的二维数组，其中每个元素[a, b]代表b是a的下属；
  operations是一个长度为Q的二维数组，代表以时间排序的操作，格式如下：
    operations[i][0] = 1: 代表第一种操作，operations[i][1]代表成员的编号，operations[i][2]代表LeetCoin的数量；
    operations[i][0] = 2: 代表第二种操作，operations[i][1]代表成员的编号，operations[i][2]代表LeetCoin的数量；
    operations[i][0] = 3: 代表第三种操作，operations[i][1]代表成员的编号；
输出：
返回一个数组，数组里是每次查询的返回值（发LeetCoin的操作不需要任何返回值）。
由于发的LeetCoin很多，请把每次查询的结果模1e9+7 (1000000007)。
 */
class SolutionLCP005 {

    public static void main(String[] args) {
        int n = 6;
        int[][] leadership = new int[][]{
                {1, 2}, {1, 6}, {2, 3}, {2, 5}, {1, 4}
        };
        int[][] operations = new int[][]{
                {1, 1, 500}, {2, 2, 50}, {3, 1}, {2, 6, 15}, {3, 1}
        };
        new SolutionLCP005().bonus(n, leadership, operations);
    }

    long[] treeArr1;
    long[] treeArr2;
    int[] ind;
    int[] firstChild;
    int[] nextSibling;
    int[] offspring;

    public int[] bonus(int n, int[][] leadership, int[][] operations) {
        treeArr1 = new long[n + 1];
        treeArr2 = new long[n + 1];
        ind = new int[n + 1];
        firstChild = new int[n + 1];
        nextSibling = new int[n + 1];
        offspring = new int[n + 1];
        int father = 1;
        int son = 1;
        int root = 1;
        for (int[] pair : leadership) {
            father = pair[0];
            son = pair[1];
            nextSibling[son] = firstChild[father];
            firstChild[father] = son;
        }
        traverse(root, 0);
        int node;
        int index;
        int val;
        int l;
        int r;
        ArrayList<Integer> list = new ArrayList<>();
        for (int[] op : operations) {
            node = op[1];
            index = ind[op[1]];
            if (op[0] == 3) {
                l = index;
                r = index + offspring[node];
                list.add((int) ((r * query(treeArr1, r) - query(treeArr2, r)
                        - (l - 1) * query(treeArr1, l - 1) + query(treeArr2, l - 1)) % 10_0000_0007L));
            } else {
                val = op[2];
                if (op[0] == 1) {
                    l = index;
                    r = index;
                } else {
                    l = index;
                    r = index + offspring[node];
                }
                update(treeArr1, l, val);
                if (r < n) {
                    update(treeArr1, r + 1, -val);
                }
                update(treeArr2, l, val * (l - 1));
                if (r < n) {
                    update(treeArr2, r + 1, -r * val);
                }
            }
        }
        int[] res = new int[list.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = list.get(i);
        }
        return res;
    }

    public long lowbit(long index) {
        return index & -index;
    }

    public void update(long[] treeArr, int index, int val) {
        long len = treeArr.length;
        for (; index < len; index += lowbit(index)) {
            treeArr[index] += val;
        }
    }

    public long query(long[] treeArr, int index) {
        long len = treeArr.length;
        long res = 0;
        for (; index > 0; index -= lowbit(index)) {
            res += treeArr[index];
        }
        return res;
    }

    public int traverse(int root, int num) {
        num++;
        ind[root] = num;
        for (int child = firstChild[root]; child != 0; child = nextSibling[child]) {
            num += traverse(child, num);
        }
        offspring[root] = num - ind[root];
        return offspring[root] + 1;
    }


}
