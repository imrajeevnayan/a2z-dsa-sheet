-- Platform: InterviewBit
-- Problem: Big Salary
-- URL: https://www.interviewbit.com/problems/big-salary/
-- Language: SQL
-- Difficulty: Medium
-- Topics: Databases, SQL Programming, Description, Discussion, Submissions, Hints, Student Query 8 Minutes Easy Asked in:, Many Tables 21 Minutes Easy Asked in:
-- Runtime: N/A
-- Memory: N/A
-- Synced: 2026-12-03T18:17:21.345Z

SELECT COUNT(*) AS A
FROM WORKERS
WHERE (daily_wage * working_days) = (
    SELECT MAX(daily_wage * working_days)
    FROM WORKERS
);
