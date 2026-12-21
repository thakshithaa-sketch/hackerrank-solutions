-- ──────────────────────────────────────────────────
-- Link        https://www.hackerrank.com/challenges/revising-the-select-query-2/problem?isFullScreen=true
-- Problem     Revising the Select Query II
-- Difficulty  Easy
-- Subdomain   Basic Select
-- Platform    HackerRank
-- Language    db2
-- Status      Accepted
-- Submitted   2026-12-21, 11:41 a.m.
-- Technique   conditional-projection-filtering
-- Time        O(N)
-- Space       O(1)
-- Insight     The query filters the CITY table by applying a conjunctive predicate on the CountryCode and Population columns before projecting the Name attribute.
-- Interview   Before: "How would you retrieve specific city names based on multiple criteria?" After: "I use a SELECT statement with a WHERE clause combining equality and inequality operators. This runs in O(N) time, where N is the number of rows, ensuring we only return names for USA cities with populations exceeding 120,000."
-- Pitfalls    (1) Using an incorrect comparison operator for the population threshold instead of the required greater than 120,000.  (2) Failing to include the CountryCode filter, which would return cities from all countries instead of only the USA.  (3) Selecting the entire row instead of only the NAME field as specified in the problem requirements.
-- ──────────────────────────────────────────────────


/*
    Enter your query here and follow these instructions:
    1. Please append a semicolon ";" at the end of the query and enter your query in a single line to avoid error.
    2. The AS keyword causes errors, so follow this convention: "Select t.Field From table1 t" instead of "select t.Field From table1 AS t"
    3. Type your code immediately after comment. Don't leave any blank line.
*/

select NAME from CITY where COUNTRYCODE='USA' and POPULATION>120000;
