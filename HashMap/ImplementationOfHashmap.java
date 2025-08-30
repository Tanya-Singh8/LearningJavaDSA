package HashMap;

import java.util.*;

public class ImplementationOfHashmap {
    static class MyHashmap<K, V> {
        public static final int DEFAULT_CAPACITY = 4;
        public static final float DEFAULT_LOAD_FACTOR = 0.75F;

        private class Node {
            K key;
            V value;

            Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n; // number of entries in map

        public int capacity() {
            return buckets.length;
        }

        public float load() {
            return (n * 1.0f) / buckets.length;
        }

        private LinkedList<Node>[] buckets;

        private void initBuckets(int N) {
            buckets = new LinkedList[N];

            for (int i = 0; i < buckets.length; i++) {
                buckets[i] = new LinkedList<>();
            }

        }

        private int HashFunc(K key) {
            int hc = key.hashCode();
            return (Math.abs(hc)) % buckets.length;
        }

        private void rehash() {
            LinkedList<Node>[] oldBuckets = buckets;
            initBuckets(oldBuckets.length * 2);
            n = 0;
            for (var buckets : oldBuckets) {
                for (var node : buckets) {
                    put(node.key, node.value);
                }
            }
        }

        public MyHashmap() {
            initBuckets(DEFAULT_CAPACITY);
        }

        private int searchInBucket(LinkedList<Node> ll, K key) {
            for (int i = 0; i < ll.size(); i++) {
                if (ll.get(i).key == key) {
                    return i;
                }
            }
            return -1;
        }

        public int size() { // return the number of entries in map
            return n;
        }

        public void put(K key, V value) { // insert//update
            int bi = HashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            if (ei == -1) { // key does not exist, we have to entre a new node
                Node node = new Node(key, value);
                currBucket.add(node);
                n++;
            } else { // update case
                Node currNode = currBucket.get(ei);
                currNode.value = value;
            }

            if (n >= buckets.length * DEFAULT_LOAD_FACTOR) {
                rehash();
            }

        }

        public V get(K key) {
            int bi = HashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            if (ei != -1) { // key exists
                Node currNode = currBucket.get(ei);
                return currNode.value;
            }
            // key doesn't exist
            return null;
        }

        public V remove(K key) {
            int bi = HashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            if (ei != -1) { // key exist
                Node currNode = currBucket.get(ei);
                V val = currNode.value;
                currBucket.remove(ei);
                n--;
                return val;
            }
            return null; // key doesn't exist
        }
    }

    public static void main(String[] args) {
        MyHashmap<String, Integer> mp = new MyHashmap<String, Integer>();
        System.out.println("Testing out");
        mp.put("a", 1);
        mp.put("b", 2);
        mp.put("c", 3);
        mp.put("y", 71);
        mp.put("x", 11);
        System.out.println("Testing size:" + mp.size());
        mp.put("c", 30);
        System.out.println("Testing size:" + mp.size());

        // Testing get
        System.out.println(mp.get("a"));
        System.out.println(mp.get("b"));
        System.out.println(mp.get("c"));
        System.out.println(mp.get("y"));
        System.out.println(mp.get("x"));
        System.out.println(mp.get("College")); // null

        // Testing remove
        System.out.println(mp.remove("c"));
        System.out.println(mp.remove("c"));
        System.out.println("Testing size " + mp.size());

        System.out.println("Capacity " + mp.capacity());
        System.out.println("Load " + mp.load());// <0.7
    }
}