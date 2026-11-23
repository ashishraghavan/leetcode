package com.leetcode.medium.unionfind_dsu;

import java.util.*;

//#1202
//refer https://share.gemini.google/HC25ufvGRzYw for intuitive solution with good explanation on why this problem comes under Union Find/DSU
public class SmallestStringWithSwaps {
    public static void main(String[] args) {
        // 1. Disjoint components -> Expected: "bacd"
        List<List<Integer>> pairs1 = Arrays.asList(
                Arrays.asList(0, 3), Arrays.asList(1, 2)
        );
        System.out.println("Test 1 -> " + smallestStringWithSwaps("dcab", pairs1) + " (Expected: bacd)");

        // 2. Transitive merge into single component -> Expected: "abcd"
        List<List<Integer>> pairs2 = Arrays.asList(
                Arrays.asList(0, 3), Arrays.asList(1, 2), Arrays.asList(0, 2)
        );
        System.out.println("Test 2 -> " + smallestStringWithSwaps("dcab", pairs2) + " (Expected: abcd)");

        // 3. Linear chain of pairs -> Expected: "abc"
        List<List<Integer>> pairs3 = Arrays.asList(
                Arrays.asList(0, 1), Arrays.asList(1, 2)
        );
        System.out.println("Test 3 -> " + smallestStringWithSwaps("cba", pairs3) + " (Expected: abc)");

        // 4. Empty pairs -> Expected: "cba"
        List<List<Integer>> pairs4 = Arrays.asList();
        System.out.println("Test 4 -> " + smallestStringWithSwaps("cba", pairs4) + " (Expected: cba)");

        // 5. Single character string -> Expected: "z"
        List<List<Integer>> pairs5 = Arrays.asList();
        System.out.println("Test 5 -> " + smallestStringWithSwaps("z", pairs5) + " (Expected: z)");

        // 6. Symmetric pairs -> Expected: "abcdef"
        List<List<Integer>> pairs6 = Arrays.asList(
                Arrays.asList(0, 5), Arrays.asList(1, 4), Arrays.asList(2, 3)
        );
        System.out.println("Test 6 -> " + smallestStringWithSwaps("fedcba", pairs6) + " (Expected: abcdef)");

        // 7. Two separate swap pairs -> Expected: "bdac"
        List<List<Integer>> pairs7 = Arrays.asList(
                Arrays.asList(0, 1), Arrays.asList(2, 3)
        );
        System.out.println("Test 7 -> " + smallestStringWithSwaps("dbca", pairs7) + " (Expected: bdac)");

        // 8. Duplicate and reversed pairs -> Expected: "cdba"
        List<List<Integer>> pairs8 = Arrays.asList(
                Arrays.asList(0, 1), Arrays.asList(0, 1), Arrays.asList(1, 0)
        );
        System.out.println("Test 8 -> " + smallestStringWithSwaps("dcba", pairs8) + " (Expected: cdba)");

        // 9. Even and odd index components -> Expected: "acbd"
        List<List<Integer>> pairs9 = Arrays.asList(
                Arrays.asList(0, 2), Arrays.asList(1, 3)
        );
        System.out.println("Test 9 -> " + smallestStringWithSwaps("bcad", pairs9) + " (Expected: acbd)");

        // 10. Multi-hop merge with isolated middle index -> Expected: "abcdefg"
        List<List<Integer>> pairs10 = Arrays.asList(
                Arrays.asList(0, 6), Arrays.asList(1, 5), Arrays.asList(2, 4), Arrays.asList(4, 6)
        );
        System.out.println("Test 10 -> " + smallestStringWithSwaps("gfedcba", pairs10) + " (Expected: abcdefg)");
    }

    //dcab
    //(0,2),(0,3),(1,2)
    //acdb -> bcda -> bdca
    //(0,3),(0,2),(1,2)
    //bcad -> acbd -> abcd
    public static String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);
        for(List<Integer> pair : pairs) {
            dsu.union(pair.get(0),pair.get(1));
        }
        Map<Integer,PriorityQueue<Character>> groups = new HashMap<>();
        for(int i=0;i<n;i++) {
            int root = dsu.find(i);
            groups.computeIfAbsent(root,k->new PriorityQueue<>()).offer(s.charAt(i));
        }
        StringBuilder sb = new StringBuilder(s.length());
        for(int i=0;i<n;i++) {
            int root = dsu.find(i);
            sb.append(groups.get(root).poll());
        }
        return sb.toString();
    }

    private static class DSU {
        private final int[] parent;
        private final int[] size;

        public DSU(int n) {
            this.parent = new int[n];
            this.size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // Path compression
            }
            return parent[x];
        }

        public void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return; // Already in the same province
            }

            // Union by size
            if (size[rootA] < size[rootB]) {
                parent[rootA] = rootB;
                size[rootB] += size[rootA];
            } else {
                parent[rootB] = rootA;
                size[rootA] += size[rootB];
            }
        }
    }
}
