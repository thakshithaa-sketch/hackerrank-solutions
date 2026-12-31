-- ──────────────────────────────────────────────────
-- Link        https://www.hackerrank.com/challenges/weather-observation-station-5/problem?isFullScreen=true
-- Problem     Weather Observation Station 5
-- Difficulty  Easy
-- Subdomain   Basic Select
-- Platform    HackerRank
-- Language    db2
-- Status      Accepted
-- Submitted   2026-12-31, 09:43 a.m.
-- Technique   order-by-length-and-lexicographical
-- Time        O(N log N)
-- Space       O(N)
-- Insight     The query sorts the city names by length and then alphabetically to isolate the extreme values using the FETCH FIRST clause.
-- Interview   Before: "How do I find the shortest and longest strings with tie-breaking rules?" After: "I use ORDER BY with multiple columns to handle length and alphabetical tie-breaking, then limit the result to one row. This approach runs in O(N log N) time due to sorting."
-- Pitfalls    (1) Failing to include the secondary alphabetical sort column causes incorrect tie-breaking when multiple cities share the same minimum or maximum length.  (2) Using DESC for the alphabetical sort in the second query instead of ASC violates the requirement to choose the first city alphabetically for both cases.
-- ──────────────────────────────────────────────────


/*
    Enter your query here and follow these instructions:
    1. Please append a semicolon ";" at the end of the query and enter your query in a single line to avoid error.
    2. The AS keyword causes errors, so follow this convention: "Select t.Field From table1 t" instead of "select t.Field From table1 AS t"
    3. Type your code immediately after comment. Don't leave any blank line.
*/

SELECT CITY , LENGTH(CITY) FROM STATION 
ORDER BY LENGTH(CITY) ASC , CITY ASC
FETCH FIRST 1 ROW ONLY ;

SELECT CITY , LENGTH(CITY) FROM STATION 
ORDER BY LENGTH(CITY) DESC, CITY DESC 
FETCH FIRST 1 ROW ONLY ;













