package leetcode.problems;

/*
705. 设计哈希集合
不使用任何内建的哈希表库设计一个哈希集合（HashSet）。
实现 MyHashSet 类：
 void add(key) 向哈希集合中插入值 key 。
 bool contains(key) 返回哈希集合中是否存在这个值 key 。
 void remove(key) 将给定值 key 从哈希集合中删除。如果哈希集合中没有这个值，什么也不做。
 */
class Solution0705 {
    public static void main(String[] args) {
        new Solution0705();
    }

}

class MyHashSet {

    int[] set;

    public MyHashSet() {
        this.set = new int[40000];
    }

    public void add(int key) {
        int bucketIdx = key / 32;
        int bitIdx = key % 32;
        setVal(bucketIdx, bitIdx, true);
    }

    public void remove(int key) {
        int bucketIdx = key / 32;
        int bitIdx = key % 32;
        setVal(bucketIdx, bitIdx, false);
    }

    public boolean contains(int key) {
        int bucketIdx = key / 32;
        int bitIdx = key % 32;
        return getVal(bucketIdx, bitIdx);
    }

    private void setVal(int bucket, int loc, boolean val) {
        if (val) {
            int u = set[bucket] | (1 << loc);
            set[bucket] = u;
        } else {
            int u = set[bucket] & ~(1 << loc);
            set[bucket] = u;
        }
    }

    private boolean getVal(int bucket, int loc) {
        int u = (set[bucket] >> loc) & 1;
        return u == 1;
    }


}


class MyHashSet1 {

    boolean[] set;

    public MyHashSet1() {
        this.set = new boolean[1000001];
    }

    public void add(int key) {
        set[key] = true;
    }

    public void remove(int key) {
        set[key] = false;
    }

    public boolean contains(int key) {
        return set[key];
    }
}