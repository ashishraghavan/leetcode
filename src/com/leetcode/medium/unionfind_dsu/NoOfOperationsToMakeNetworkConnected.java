package com.leetcode.medium.unionfind_dsu;

//#1319
//refer https://share.gemini.google/h1IfrHGM4qv0 for intuitive solution using already solved problems - #547, #684
public class NoOfOperationsToMakeNetworkConnected {
    public static void main(String[] args) {
        //int n = 4;
        //int[][] connections = new int[][]{{0, 1}, {0, 2}, {1, 2}}; | 4
        //int[][] connections = new int[][]{{0,1},{0,2},{0,3},{1,2},{1,3}}; | 6
        //new int[][]{{0, 1}, {1, 2}, {0, 2}, {2, 3}, {4, 5}} | 6
        //new int[][]{{0, 1}, {2, 3}} | 4
        //new int[][]{{0, 1}, {1, 2}, {2, 0}, {3, 4}, {4, 5}, {5, 3}} | 7
        //new int[][]{{0, 1}, {0, 2}, {1, 2}, {3, 4}} | 5
        //new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}} | 5
        //new int[][]{{0, 1}} | 2
        //new int[][]{{0, 1}, {0, 2}, {3, 4}, {2, 3}} | 5
        //new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}} | 6
        int n = 6;
        int[][] connections = new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}};
        System.out.println(makeConnected(n,connections));
    }

    public static int makeConnected(int n, int[][] connections) {
        if(connections.length < n-1)return -1;
        DSU dsu = new DSU(n);
        for (int[] connection : connections) {
            int computerA = connection[0];
            int computerB = connection[1];
            dsu.union(computerA, computerB);
        }
        int redundantEdges = dsu.getRedundantEdges();
        int components = dsu.getComponents();
        //if # of components = x, you would need x-1 cables to connect these x components i.e. if components = 3
        //you need 2 cables to connect 3 components. Therefore, the equality redundantEdges >= components - 1 =>
        //Is # of extra cables >= total disjointed components - 1?
        return  redundantEdges >= components-1 ? components-1:-1;
    }

    private static class DSU {
        private final int[] parent;
        private final int[] size;
        private int redundantEdges;
        private int components;

        public DSU(int n) {
            this.parent = new int[n];
            this.size = new int[n];
            this.redundantEdges = 0;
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
                //if two computers share the same parent, we got a redundant edge => redundantEdges++
                this.redundantEdges++;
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

        public int getRedundantEdges() {
            return this.redundantEdges;
        }

        public int getComponents() {
            return this.components;
        }
    }
}
