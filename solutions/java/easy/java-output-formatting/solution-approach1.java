// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-output-formatting/problem?isFullScreen=true
// Problem     Java Output Formatting
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-24, 08:16 a.m.
// Technique   printf-formatted-string-padding
// Time        O(1)
// Space       O(1)
// Insight     The implementation utilizes Java's printf format specifiers to enforce left-justification with a 15-character width and zero-padded three-digit integer output.
// Interview   Before: "How do I align text and pad numbers in Java?" After: "Use printf with flags like %-15s for left-justified strings and %03d for zero-padded integers. This approach runs in O(1) time per line, ensuring consistent formatting regardless of input length within the specified constraints."
// Pitfalls    (1) Using %15s instead of %-15s results in right-justification, violating the requirement for left-justified strings.  (2) Omitting the zero flag in %3d fails to pad integers with leading zeroes, violating the three-digit requirement.  (3) Failing to include the newline character \n in the format string causes all output to appear on a single line.
// ──────────────────────────────────────────────────

import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            
            
            System.out.println("================================");
            for(int i=0;i<3;i++){
                String s1=sc.next();
                int x=sc.nextInt();
                //Complete this line
                System.out.printf("%-15s%03d\n",s1,x);
            }
            System.out.println("================================");

    }
}



