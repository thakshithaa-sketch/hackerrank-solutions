// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-loops-i/problem?isFullScreen=true
// Problem     Java Loops I
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-26, 07:06 p.m.
// Technique   for-loop-multiplication
// Time        O(1)
// Space       O(1)
// Insight     The implementation iterates through the integer range [1, 10] to compute and print the product of the input N and the current loop index i.
// Interview   Before: "I would use a while loop to print the multiples." After: "A for loop is more idiomatic for a fixed range of 10 iterations, resulting in O(1) time and space complexity regardless of the input N."
// Pitfalls    (1) Using an incorrect loop condition like i <= 10 instead of i < 11, though both work, the latter is explicitly used here.  (2) Failing to format the output string exactly as 'N x i = result' including the required spaces.
// ──────────────────────────────────────────────────

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;



public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(bufferedReader.readLine().trim());
    
        for ( int i =1 ; i<11 ;i++){
            System.out.println(N+" x "+i+" = "+N*i);
        }
        bufferedReader.close();
    }
}
