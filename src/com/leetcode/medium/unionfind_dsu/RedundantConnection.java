package com.leetcode.medium.unionfind_dsu;

import java.util.Arrays;

//#684
//refer - https://share.gemini.google/IM0bcMcHRYVN for problem clarification & pseudocode/solution
//refer - https://share.gemini.google/szvwcyvG4bDt for test case preparation
public class RedundantConnection {
    public static void main(String[] args) {
        int[][][] testCases = new int[][][]{
                {{1, 2}, {1, 3}, {2, 3}},                         // Expected: [2, 3]
                {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}},         // Expected: [1, 4]
                {{1, 2}, {2, 3}, {3, 4}, {4, 5}, {1, 5}},         // Expected: [1, 5]
                {{2, 3}, {1, 3}, {1, 2}, {3, 4}, {4, 5}},         // Expected: [1, 2]
                {{1, 2}, {1, 3}, {1, 4}, {1, 5}, {4, 5}},         // Expected: [4, 5]
                {{4, 5}, {2, 3}, {1, 2}, {3, 4}, {2, 5}},         // Expected: [2, 5]
                {{1, 2}, {3, 4}, {5, 6}, {2, 3}, {4, 5}, {1, 6}}, // Expected: [1, 6]
                {{1, 2}, {2, 3}, {1, 3}, {3, 4}, {4, 5}, {5, 6}}, // Expected: [1, 3]
                {{1, 2}, {2, 3}, {3, 4}, {2, 5}, {5, 6}, {4, 6}}, // Expected: [4, 6]
                {{6, 5}, {5, 4}, {4, 3}, {3, 2}, {2, 1}, {6, 1}}  // Expected: [6, 1]
        };

        int[][] expected = new int[][]{
                {2, 3}, {1, 4}, {1, 5}, {1, 2}, {4, 5},
                {2, 5}, {1, 6}, {1, 3}, {4, 6}, {6, 1}
        };

        for (int i = 0; i < testCases.length; i++) {
            int[] actual = findRedundantConnection(testCases[i]);
            boolean pass = Arrays.equals(actual, expected[i]);
            System.out.println("Test " + (i + 1) + ": " + Arrays.toString(actual)
                    + " | Expected: " + Arrays.toString(expected[i])
                    + " -> " + (pass ? "PASS" : "FAIL"));
        }
    }

    public static int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        DSU dsu = new DSU(n);
        for (int[] edge : edges) {
            int x = edge[0];
            int y = edge[1];
            if(x != y) {
                int[] result = dsu.union(x, y);
                if(result.length!=0)return result;
            }
        }
        return new int[]{};
    }

    static class DSU {
        private final int[] parent;
        private final int[] size;
        private final int[] empty = new int[]{};

        public DSU(int n) {
            int length = n + 1;
            this.parent = new int[length];
            this.size = new int[length];
            for(int i=1;i<length;i++) {
                this.parent[i] = i;
                this.size[i] = 1;
            }
        }

        public int[] union(int a,int b) {
            int rootA = find(a);
            int rootB = find(b);
            if(rootA == rootB) {
                return new int[]{a,b};
            }

            if(size[rootA] < size[rootB]) {
                //attach rootB as parent of rootA
                parent[rootA] = rootB;
                size[rootB] += size[rootA];
            } else {
                parent[rootB] = rootA;
                size[rootA] += size[rootB];
            }
            return empty;
        }

        public int find(int x) {
            if(parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
    }
}
