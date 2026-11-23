package com.leetcode.medium.unionfind_dsu;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

//#547
//refer - https://share.gemini.google/NwHYZiw1g4Pg for solution
//refer - https://share.gemini.google/ruV0cMkYfkin for test cases
public class NumberOfProvinces {
    public static void main(String[] args) {
        //{1,1,0},{1,1,0},{0,0,1}
        //{1,1,1},{1,1,1},{1,1,1}
        //new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}
        int[][] input = new int[][]{
                {1, 0, 0, 1},
                {0, 1, 1, 0},
                {0, 1, 1, 1},
                {1, 0, 1, 1}
        };
        System.out.println(findCircleNum(input));
    }

    //Map<int,int> map = {(1,2),(2,1)}
    //total cities = n = isConnected.length
    //iterate matrix row & column wise
    //                if(!mp.containsKey(i)) {
//                    mp.put(i,j);
//                } else if(mp.containsKey(j) && mp.get(j) == i) {
//                    count += 2;
//                }
    public static int findCircleNumUnoptimized(int[][] isConnected) {
        int n = isConnected.length;
        Map<Integer,Set<Integer>> mp = new HashMap<>();
        int count = 0;
        for(int i=0;i<n;i++) {
            for(int j=0;j<n;j++) {
                if(i==j)continue;
                if(mp.containsKey(i)) {
                    mp.get(i).add(j);
                } else {
                    Set<Integer> citySet = Set.of(j);
                    mp.put(i,citySet);
                }
            }
        }
        //how do I check indirect connections??
        for(Integer key : mp.keySet()) {
            Set<Integer> values = mp.get(key);
            for(Integer value : values) {
                if(mp.containsKey(value) && mp.get(value).contains(key)) {
                    count += 1;
                }
            }
        }
        return count;
    }

    public static int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        DSU dsu = new DSU(n);

        // Only need upper triangle (j > i) since isConnected is symmetric
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (isConnected[i][j] == 1) {
                    dsu.union(i, j);
                }
            }
        }
        return dsu.getComponents();
    }

    private static class DSU {
        private final int[] parent;
        private final int[] size;
        private int components;

        public DSU(int n) {
            this.parent = new int[n];
            this.size = new int[n];
            this.components = n;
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
            components--;
        }

        public int getComponents() {
            return components;
        }
    }
}
