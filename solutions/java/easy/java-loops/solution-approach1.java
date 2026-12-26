// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-loops/problem?isFullScreen=true
// Problem     Java Loops II
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-26, 07:21 p.m.
// Technique   iterative-geometric-series-summation
// Time        O(q * n)
// Space       O(1)
// Insight     The code maintains a running sum by iteratively adding the next term of the geometric progression, defined as the product of the current power of two and the multiplier b, to the previous sum.
// Interview   Before: "I would use a nested loop to calculate the power of two and the sum for each term." After: "I optimized the inner loop to maintain a running sum, achieving O(q * n) time complexity, which efficiently handles the n terms per query without redundant exponentiation."
// Pitfalls    (1) Using Math.pow returns a double, which may cause precision issues or require explicit casting when adding to an integer sum.  (2) Failing to reset the sum variable to the initial value 'a' for each new query results in incorrect series calculations.  (3) Printing an extra trailing space after the final term of the series may violate strict output formatting requirements.
// ──────────────────────────────────────────────────

import java.util.*;
import java.io.*;

class Solution{
    public static void main(String []argh){
        Scanner in = new Scanner(System.in);
        int t=in.nextInt();
        for(int i=0;i<t;i++){
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();
            int sum = a;
            for (int j = 0; j < n; j++) {
                //sum += (1 << j) * b;
                sum += Math.pow(2, j) * b;
                System.out.print(sum + " ");
            }
    System.out.println();
            
            
        }
        in.close();
    }
}
