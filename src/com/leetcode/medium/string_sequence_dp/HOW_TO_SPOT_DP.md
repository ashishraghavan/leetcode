## How to Build the Intuition to Spot DP Here

Whenever you read a new LeetCode problem, run it through this 4-step checklist to see if it screams **2D DP**:

1. **Look for Optimization Keywords:**
   Words like `"Longest"`, `"Shortest"`, `"Maximum"`, `"Minimum"`, or `"Number of ways"` are the #1 signal that you're choosing between multiple paths rather than just simulating one.

2. **"Subsequence" vs. "Substring":**
    * **Substring / Subarray** *(contiguous)* usually points to **Sliding Window** or **Prefix Sum**.
    * **Subsequence** *(can skip elements)* means you have a take-or-skip decision at every step, which almost always points to **DP**.

3. **Count the Moving Parts (1D vs. 2D):**
    * **One array/string** (like *House Robber #198* or *LIS #300*) $\rightarrow$ 1 index `i` $\rightarrow$ **1D DP**.
    * **Two arrays/strings** being compared or aligned (`t1` and `t2`) $\rightarrow$ 2 indices `(r, c)` $\rightarrow$ **2D DP**.

4. **Shrink from the End:**
   Don't try to build the whole subsequence in your head. Just stare at the last character of `t1` and the last character of `t2` and ask:
   > *"What happens if they match? What happens if they don't?"*

   The two transition formulas fall right out of that single question.


## For problem #1143(and other similar problems) why do we use this 2D DP method?

* **Why not Brute Force?**
  A string of length $N$ has $2^N$ possible subsequences. Even if you use recursion to compare characters from the end, every mismatch splits into 2 recursive branches (skip `t1` vs. skip `t2`), exploding to $O(2^{M + N})$ time and causing **Time Limit Exceeded (TLE)**.

* **Why not Greedy / Two Pointers?**
  You can't greedily lock in the first matching character you see. For example, with `t1 = "abac"` and `t2 = "cab"`:
    * Matching `'c'` first gives length **1**.
    * Skipping `'c'` lets you match `"ab"` for length **2**.

  You have to explore both choices.

* **Why 2D DP works:**
  When the recursion branches on mismatches, different paths of skipping characters repeatedly land on the exact same pair of prefixes `(r, c)` *(overlapping subproblems)*. Storing each `(r, c)` answer in a 2D table guarantees you solve every subproblem only once, collapsing the runtime from $O(2^{M + N})$ down to **$O(M \times N)$**.