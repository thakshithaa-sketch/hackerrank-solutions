// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-end-of-file/problem?isFullScreen=true
// Problem     Java End-of-file
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-27, 07:28 p.m.
// Technique   scanner-eof-loop
// Time        O(N)
// Space       O(1)
// Insight     The scanner's hasNext method provides a boolean check that terminates the loop precisely when the input stream reaches the end-of-file condition.
// Interview   Before: "I would use a fixed-size array to store the lines." After: "Since the number of lines is unknown, I use a while loop with scanner.hasNext() to process input in O(N) time, where N is the total number of characters, ensuring memory efficiency by processing each line one at a time."
// Pitfalls    (1) Using scanner.next() instead of scanner.nextLine() would incorrectly split lines containing spaces.  (2) Failing to increment the line counter inside the loop results in incorrect line numbering for the output.
// ──────────────────────────────────────────────────

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int lineNumber = 1;

        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            System.out.println(lineNumber + " " + line);
            lineNumber++;
        }

        scanner.close();
    }
}
