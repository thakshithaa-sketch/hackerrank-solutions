// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-datatypes/problem?isFullScreen=true
// Problem     Java Datatypes
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-26, 07:25 p.m.
// Technique   exception-based-range-checking
// Time        O(T)
// Space       O(1)
// Insight     The implementation uses a try-catch block to handle inputs exceeding the capacity of a 64-bit long, while checking primitive bounds sequentially for valid long values.
// Interview   Before: "How do you check if a number fits in multiple Java primitives?" After: "I use sequential range checks against the defined min/max constants for each type. Since the input can exceed long capacity, I use a try-catch block to handle overflow, resulting in O(T) time complexity."
// Pitfalls    (1) Failing to use the 'L' suffix for long literals, which causes compilation errors for values outside the int range.  (2) Incorrectly assuming that catching an Exception is sufficient for all overflow cases without considering the Scanner's behavior.  (3) Ordering the primitive checks incorrectly, as the problem requires printing all applicable types in increasing order of size.
// ──────────────────────────────────────────────────

import java.util.*;
import java.io.*;



class Solution{
    public static void main(String []argh)
    {



        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();

        for(int i=0;i<t;i++)
        {

            try {
                long x = sc.nextLong();
                System.out.println(x + " can be fitted in:");
                if (x >= -128 && x <= 127) System.out.println("* byte");
                if (x >= -32768 && x <= 32767) System.out.println("* short");
                if (x >= -2147483648 && x <= 2147483647) System.out.println("* int");
                if (x >= -9223372036854775808L && x <= 9223372036854775807L) System.out.println("* long");
            } 
            
            catch(Exception e)
            {
                System.out.println(sc.next()+" can't be fitted anywhere.");
            }

        }
    }
}



