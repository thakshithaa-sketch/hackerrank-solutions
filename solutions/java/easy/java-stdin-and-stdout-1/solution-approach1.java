// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-stdin-and-stdout-1/problem?isFullScreen=true
// Problem      Java Stdin and Stdout I
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-22, 09:40 p.m.
// Technique   scanner-input-stream-processing
// Time        O(1)
// Space       O(1)
// Insight     The implementation utilizes the Scanner class to sequentially extract three integer tokens from the standard input stream and prints each on a new line.
// Interview   Before: "How do I read multiple integers from stdin?" After: "You can use the Scanner class to read tokens sequentially. This approach runs in O(1) time and O(1) space, as it processes exactly three integers as required by the problem statement."
// Pitfalls    (1) Failing to close the Scanner object after reading input can lead to resource leaks.  (2) Assuming the input contains fewer than three integers will cause a NoSuchElementException.
// ──────────────────────────────────────────────────

import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
    
        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = scan.nextInt();
        scan.close();

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
