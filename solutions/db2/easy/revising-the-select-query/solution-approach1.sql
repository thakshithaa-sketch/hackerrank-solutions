-- ──────────────────────────────────────────────────
-- Link        https://www.hackerrank.com/challenges/revising-the-select-query/problem?isFullScreen=true
-- Problem     Revising the Select Query I
-- Difficulty  Easy
-- Subdomain   Basic Select
-- Platform    HackerRank
-- Language    db2
-- Status      Accepted
-- Submitted   2026-12-21, 11:33 a.m.
-- Technique   select-where-clause-filtering
-- Time        O(N)
-- Space       O(1)
-- Insight     The query retrieves all columns for rows matching the specific country code and population threshold criteria.
-- Interview   Before: "How do I filter rows in SQL?" After: "Use the WHERE clause to apply conditions. This query runs in O(N) time, where N is the number of rows in the table, by checking the CountryCode and Population constraints for every record."
-- Pitfalls    (1) Failing to use single quotes for the string literal 'USA' causes a syntax error.  (2) Using an incorrect comparison operator like >= instead of > violates the requirement for populations strictly larger than 100000.
-- ──────────────────────────────────────────────────


/*
    Enter your query here and follow these instructions:
    1. Please append a semicolon ";" at the end of the query and enter your query in a single line to avoid error.
    2. The AS keyword causes errors, so follow this convention: "Select t.Field From table1 t" instead of "select t.Field From table1 AS t"
    3. Type your code immediately after comment. Don't leave any blank line.
*/

SELECT * FROM CITY WHERE COUNTRYCODE='USA' AND POPULATION>100000;

