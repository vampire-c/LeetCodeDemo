package leetcode.problems;

import java.util.Arrays;

/*
706. 设计哈希映射
不使用任何内建的哈希表库设计一个哈希映射（HashMap）。
实现 MyHashMap 类：
 MyHashMap() 用空映射初始化对象
 void put(int key, int value) 向 HashMap 插入一个键值对 (key, value) 。如果 key 已经存在于映射中，则更新其对应的值 value 。
 int get(int key) 返回特定的 key 所映射的 value ；如果映射中不包含 key 的映射，返回 -1 。
 void remove(key) 如果映射中存在 key 的映射，则移除 key 和它所对应的 value 。
 */
class Solution0706 {
    public static void main(String[] args) {
        new Solution0706();
    }

}

class MyHashMap {

    static class Node {
        int key;
        int value;
        Node next;
        boolean isDeleted;

        Node(int _key, int _value) {
            key = _key;
            value = _value;
        }
    }

    int OFFSET = 1;
    Node[] nodes;

    public MyHashMap() {
        nodes = new Node[10009];
    }

    public void put(int key, int value) {
        int idx = getIndex(key);
        Node node = nodes[idx];
        if (node != null) {
            node.value = value;
            node.isDeleted = false;
        } else {
            node = new Node(key, value);
            nodes[idx] = node;
        }
    }

    public int get(int key) {
        Node node = nodes[getIndex(key)];
        if (node == null) {
            return -1;
        }
        return node.isDeleted ? -1 : node.value;
    }

    public void remove(int key) {
        Node node = nodes[getIndex(key)];
        if (node != null) {
            node.isDeleted = true;
        }
    }

    // 当 map 中没有 key 的时候, getIndex 总是返回一个空位置
    // 当 map 中包含 key 的时候, getIndex 总是返回 key 所在的位置
    private int getIndex(int key) {
        int hash = Integer.hashCode(key);
        hash ^= (hash >> 16);
        int n = nodes.length;
        int idx = hash % n;
        while (nodes[idx] != null && nodes[idx].key != key) {
            hash += OFFSET;
            idx = hash % n;
        }
        return idx;
    }
}


class MyHashMap2 {

    static class Node {
        int key;
        int value;
        Node next;

        Node(int _key, int _value) {
            key = _key;
            value = _value;
        }
    }


    Node[] nodes;

    public MyHashMap2() {
        nodes = new Node[10009];
    }

    public void put(int key, int value) {
        // 根据 key 获取哈希桶的位置
        int idx = getIndex(key);
        // 判断链表中是否已经存在
        Node loc = nodes[idx];
        Node tmp = loc;
        if (loc != null) {
            Node prev = null;
            while (tmp != null) {
                if (tmp.key == key) {
                    tmp.value = value;
                    return;
                }
                prev = tmp;
                tmp = tmp.next;
            }
            tmp = prev;
        }
        Node node = new Node(key, value);

        // 头插法
        // node.next=loc
        // nodes[idx]=node

        // 尾插法
        if (tmp != null) {
            tmp.next = node;
        } else {
            nodes[idx] = node;
        }

    }

    public void remove(int key) {
        int idx = getIndex(key);
        Node loc = nodes[idx];
        if (loc != null) {
            Node prev = null;
            while (loc != null) {
                if (loc.key == key) {
                    if (prev != null) {
                        prev.next = loc.next;
                    } else {
                        nodes[idx] = loc.next;
                    }
                    return;
                }
                prev = loc;
                loc = loc.next;
            }
        }
    }

    public int get(int key) {
        int idx = getIndex(key);
        Node loc = nodes[idx];
        if (loc != null) {
            while (loc != null) {
                if (loc.key == key) {
                    return loc.value;
                }
                loc = loc.next;
            }
        }
        return -1;
    }

    int getIndex(int key) {
        // 因为 nodes 的长度只有 10009，对应的十进制的 10011100011001（总长度为 32 位，其余高位都是 0）
        // 为了让 key 对应的 hash 高位也参与运算，这里对 hashCode 进行右移异或
        // 使得 hashCode 的高位随机性和低位随机性都能体现在低 16 位中
        int hash = Integer.hashCode(key);
        hash ^= (hash >>> 16);
        return hash % nodes.length;
    }
}


class MyHashMap1 {

    int[] map;

    public MyHashMap1() {
        map = new int[1000001];
        Arrays.fill(map, -1);
    }

    public void put(int key, int value) {
        map[key] = value;
    }

    public int get(int key) {
        return map[key];
    }

    public void remove(int key) {
        map[key] = -1;
    }
}
