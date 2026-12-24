// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-stdin-stdout/problem?isFullScreen=true
// Problem     Java Stdin and Stdout II
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-24, 08:07 a.m.
// Technique   scanner-buffer-clearing
// Time        O(1)
// Space       O(1)
// Insight     The implementation consumes the trailing newline character left in the buffer by nextDouble() using an empty nextLine() call to ensure the subsequent string input is read correctly.
// Interview   Before: "I am getting an empty string when reading the input." After: "The scanner's nextInt and nextDouble methods leave a newline character in the buffer, which causes the nextLine method to return prematurely. Consuming that newline with an extra nextLine call ensures O(1) time complexity for reading the full string."
// Pitfalls    (1) Failing to consume the newline character after nextDouble() causes the subsequent nextLine() to read an empty string instead of the intended input.  (2) Assuming nextLine() behaves like next() when reading strings containing spaces, which leads to incomplete input capture.
// ──────────────────────────────────────────────────

import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int i = scan.nextInt();
        double d =scan.nextDouble();
        scan.nextLine(); /* clears the leftover newline and it stops reading once it encounter\n so we use this */
        String s = scan.nextLine();
        // Write your code here.

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);
    }
}
