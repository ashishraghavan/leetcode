package com.leetcode.medium.unionfind_dsu;

//#990
//refer https://share.gemini.google/SgrGfFQMqbDQ for intuitive solution
public class SatisfiabilityOfEqualityEquations {
    public static void main(String[] args) {
        // 1. Contradiction via Transitive Chain (Expected: false)
        String[] equations1 = new String[]{"a==b", "b==c", "a!=c"};
        System.out.println("Test 1 -> " + equationsPossible(equations1) + " (Expected: false)");

        // 2. Satisfiable Transitive Chain (Expected: true)
        String[] equations2 = new String[]{"a==b", "b==c", "a!=d"};
        System.out.println("Test 2 -> " + equationsPossible(equations2) + " (Expected: true)");

        // 3. Self-Inequality Contradiction (Expected: false)
        String[] equations3 = new String[]{"a!=a"};
        System.out.println("Test 3 -> " + equationsPossible(equations3) + " (Expected: false)");

        // 4. Self-Equality Reflexive Case (Expected: true)
        String[] equations4 = new String[]{"a==a"};
        System.out.println("Test 4 -> " + equationsPossible(equations4) + " (Expected: true)");

        // 5. Out-of-Order Inequality Before Equality Chain (Expected: false)
        String[] equations5 = new String[]{"a!=d", "a==b", "b==c", "c==d"};
        System.out.println("Test 5 -> " + equationsPossible(equations5) + " (Expected: false)");

        // 6. Multiple Disjoint Equality Groups With Cross-Group Inequalities (Expected: true)
        String[] equations6 = new String[]{"a==b", "c==d", "a!=c", "b!=d"};
        System.out.println("Test 6 -> " + equationsPossible(equations6) + " (Expected: true)");

        // 7. Cycle of Equalities With an Internal Contradiction (Expected: false)
        String[] equations7 = new String[]{"a==b", "b==c", "c==d", "d==a", "b!=d"};
        System.out.println("Test 7 -> " + equationsPossible(equations7) + " (Expected: false)");

        // 8. Duplicate / Redundant Equations (Expected: true)
        String[] equations8 = new String[]{"a==b", "a==b", "b==a", "a!=c", "a!=c"};
        System.out.println("Test 8 -> " + equationsPossible(equations8) + " (Expected: true)");

        // 9. Only Inequalities Across Distinct Variables (Expected: true)
        String[] equations9 = new String[]{"a!=b", "b!=c", "c!=d", "d!=e"};
        System.out.println("Test 9 -> " + equationsPossible(equations9) + " (Expected: true)");

        // 10. Long Chain Bridging Across Alphabet Boundaries (Expected: false)
        String[] equations10 = new String[]{"a==m", "m==x", "x==z", "a!=z"};
        System.out.println("Test 10 -> " + equationsPossible(equations10) + " (Expected: false)");
    }

    //we are using 2 pass here over equations because we cannot determine the result by evaluating operator ==, != at the same time.
    //ex. given eq = [a==b,a!=b], we first do dsu.union(a,b) -> no need to merge as they are connected & share the same parent
    //next we evaluate the operator !=, we check if dsu.find(a) == dsu.find(b) => we check if a,b are connected directly or indirectly
    //if yes, return false immediately because a==b & a!=b cannot be true at the same time otherwise return true. This can be applied for
    //multiple variables too
    public static boolean equationsPossible(String[] equations) {
        DSU dsu = new DSU(26);
        for (String equation : equations) {
            if (equation.charAt(1) == '=') {
                int firstChar = equation.charAt(0) - 'a';
                int secondChar = equation.charAt(3) - 'a';
                dsu.union(firstChar, secondChar);
            }
        }
        for (String equation : equations) {
            if (equation.charAt(1) == '!') {
                int firstChar = equation.charAt(0) - 'a';
                int secondChar = equation.charAt(3) - 'a';
                if(dsu.find(firstChar) == dsu.find(secondChar)) {
                    return false;
                }
            }
        }
        return true;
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
