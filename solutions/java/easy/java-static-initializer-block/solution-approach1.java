// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-static-initializer-block/problem?isFullScreen=true
// Problem     Java Static Initializer Block
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-27, 07:38 p.m.
// Technique   static-initializer-exception-handling
// Time        O(1)
// Space       O(1)
// Insight     The static initializer block executes during class loading, allowing for conditional validation and exception handling before the main method begins execution.
// Interview   Before: "How do I handle input validation before the main method runs?" After: "Use a static initializer block to perform O(1) validation. If breadth or height is less than or equal to zero, throw an exception to match the required error message format exactly."
// Pitfalls    (1) Failing to handle the exception within the static block results in a NoClassDefFoundError during runtime.  (2) Incorrectly checking for B < 0 or H < 0 instead of the required B <= 0 or H <= 0 condition.  (3) Printing the exception message manually instead of using the standard exception object output format.
// ──────────────────────────────────────────────────


            static Scanner scanner = new Scanner(System.in);
            static int B = scanner.nextInt();
            static int H = scanner.nextInt();
            static boolean flag = true;

            static {
                try {
                    if (B <= 0 || H <= 0) {
                        flag = false;
                        throw new Exception("Breadth and height must be positive");
                    }
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
