// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-dequeue/problem?isFullScreen=true
// Problem     Java Dequeue
// Difficulty  Medium
// Subdomain   Data Structures
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-22, 09:49 p.m.
// ──────────────────────────────────────────────────

import java.util.*;

public class test {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Deque<Integer> deque = new ArrayDeque<Integer>();
        HashMap<Integer, Integer> freq = new HashMap<Integer, Integer>();

        int n = in.nextInt();
        int m = in.nextInt();
        int maxUnique = 0;

        for (int i = 0; i < n; i++) {
            int num = in.nextInt();

            deque.addLast(num);
            Integer currentCount = freq.get(num);
            freq.put(num, (currentCount == null ? 0 : currentCount) + 1);

            if (deque.size() > m) {
                int removed = deque.removeFirst();
                int count = freq.get(removed) - 1;
                if (count == 0) {
                    freq.remove(removed);
                } else {
                    freq.put(removed, count);
                }
            }

            if (deque.size() == m) {
                if (freq.size() > maxUnique) {
                    maxUnique = freq.size();
                }
            }
        }

        System.out.println(maxUnique);
        in.close();
    }
}


