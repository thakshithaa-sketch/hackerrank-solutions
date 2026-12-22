// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-if-else/problem?isFullScreen=true
// Problem     Java If-Else
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-22, 09:41 p.m.
// Technique   conditional-branching-logic
// Time        O(1)
// Space       O(1)
// Insight     The implementation evaluates the parity and magnitude of the integer N to determine the output based on the specified conditional ranges.
// Interview   Before: "I would use a series of if-else statements to check the parity and range of N." After: "The solution uses O(1) time and space to classify the integer, correctly handling the even range boundaries at 5, 6, and 20 as specified."
// Pitfalls    (1) Failing to correctly identify the inclusive range boundaries for even numbers between 2 and 5, 6 and 20, and greater than 20.  (2) Incorrectly handling the parity check, as the problem defines odd numbers as Weird regardless of their magnitude.
// ──────────────────────────────────────────────────

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Solution {



    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int N = scanner.nextInt();
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");
        if (N % 2 != 0) {
            System.out.println("Weird");
        } else if (N >= 2 && N <= 5) {
            System.out.println("Not Weird");
        } else if (N >= 6 && N <= 20) {
            System.out.println("Weird");
        } else {
            System.out.println("Not Weird");
        }
        scanner.close();
    }
}
